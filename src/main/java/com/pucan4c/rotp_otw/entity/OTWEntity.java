package com.pucan4c.rotp_otw.entity;

import com.pucan4c.rotp_otw.init.InitSounds;
import com.pucan4c.rotp_otw.init.InitStands;
import com.github.standobyte.jojo.action.stand.StandEntityAction.Phase;
import com.github.standobyte.jojo.action.stand.TimeStop;
import com.github.standobyte.jojo.capability.entity.PlayerUtilCapProvider;
import com.github.standobyte.jojo.capability.world.TimeStopHandler;
import com.github.standobyte.jojo.client.render.entity.animnew.stand.StandPoseData;
import com.github.standobyte.jojo.entity.itemprojectile.KnifeEntity;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandEntityType;
import com.github.standobyte.jojo.entity.stand.StandRelativeOffset;
import com.github.standobyte.jojo.init.ModSounds;
import com.github.standobyte.jojo.item.KnifeItem;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class OTWEntity extends StandEntity {
    // The key times of the regular The World's timeStop animation: the cast fires at
    // 1.0 s of a 2.2 s clip, so the arms come down over the next 1.2 s (24 ticks) and the
    // last keyframe blends the stand back into its idle pose. The blend itself is kept
    // short (6 ticks instead of the original 20) so the stand reaches its idle pose - and
    // the head starts following the cursor - right after the arms are back down.
    // The animation itself plays at the exact speed of the regular The World: the cast is
    // the whole 1.0 s windup and the arms come back down over the 24 ticks of the original
    // clip. Only the very last blend - the keyframe that takes the stand out of the clip
    // and into the idle pose - is shorter, 6 ticks instead of 20, so the stand does not
    // spend a second gliding into its idle pose.
    private static final int TIME_STOP_PERFORM_TICKS = 24;
    private static final int TIME_STOP_HOLD_TICKS = 0;
    private static final int TIME_STOP_RECOVERY_TICKS = 6;

    public OTWEntity(StandEntityType<OTWEntity> type, World world) {
        super(type, world);
        unsummonOffset = getDefaultOffsetFromUser().copy();
    }

    private StandRelativeOffset offsetDefault = StandRelativeOffset.withYOffset(0, 0.60, -1);
    private StandRelativeOffset offsetDefaultArmsOnly = StandRelativeOffset.withYOffset(0, 0, 0.15);
    private long timeStopAnimStart = -1;

    public StandRelativeOffset getDefaultOffsetFromUser() {
        return isArmsOnlyMode() ? offsetDefaultArmsOnly : offsetDefault;
    }

    private static boolean isChargingTimeStop(IStandPower power) {
        return power != null && power.getHeldAction() == InitStands.OTW_TIME_STOP.get() && power.getUser() != null;
    }

    @Override
    public void tick() {
        super.tick();
        // TimeStop sets the pose without a stand task. Unlike Gecko, the legacy animator
        // never sends the animation end callback, so the pose is released here instead
        // (this also covers the case when the stand was not rendered at all).
        if (level.isClientSide() && getStandPose() == TimeStop.ANIM
                && (isChargingTimeStop(getUserPower()) || timeStopAnimElapsed(0F) >= TIME_STOP_TOTAL)) {
            onSetPoseAnimEnded();
        }
    }

    @Override
    public StandPoseData getCurPose(float partialTick) {
        IStandPower power = getUserPower();
        // Some RotP 0.2.2 builds don't report the windup, so it is derived from the hold.
        if (isChargingTimeStop(power)) {
            timeStopAnimStart = -1;
            int duration = Math.max(1, InitStands.OTW_TIME_STOP.get().getHoldDurationMax(power));
            float progress = (power.getHeldActionTicks() + partialTick) / duration;
            return StandPoseData.start().standPose(TimeStop.ANIM)
                    .actionPhase(Phase.WINDUP)
                    .phaseCompletion(timeStopWindupCompletion(MathHelper.clamp(progress, 0F, 1F))).end();
        }
        // A task (an attack, a summon, another action) always owns the pose. TimeStop
        // itself never becomes a stand task, so a leftover time stop pose would otherwise
        // hide e.g. the light attack animation.
        if (getStandPose() == TimeStop.ANIM && getCurrentTask().isPresent()) {
            onSetPoseAnimEnded();
        }
        if (getStandPose() == TimeStop.ANIM) {
            float elapsed = timeStopAnimElapsed(partialTick);
            if (elapsed >= TIME_STOP_TOTAL) {
                onSetPoseAnimEnded();
            }
            boolean recovering = elapsed >= TIME_STOP_PERFORM_TICKS + TIME_STOP_HOLD_TICKS;
            return StandPoseData.start().standPose(TimeStop.ANIM)
                    .actionPhase(recovering ? Phase.RECOVERY : Phase.PERFORM)
                    // PERFORM plays the tail of the original clip over TIME_STOP_PERFORM_TICKS
                    // instead of the full 24 ticks, the HOLD then keeps the last keyframe so
                    // the stand does not start the wave-down animation all over again.
                    .phaseCompletion(recovering
                            ? Math.min((elapsed - TIME_STOP_PERFORM_TICKS - TIME_STOP_HOLD_TICKS) / TIME_STOP_RECOVERY_TICKS, 1F)
                            : Math.min(elapsed / TIME_STOP_PERFORM_TICKS, 1F))
                    .animTime(elapsed).end();
        }
        timeStopAnimStart = -1;
        return super.getCurPose(partialTick);
    }

    private static final int TIME_STOP_TOTAL = TIME_STOP_PERFORM_TICKS + TIME_STOP_HOLD_TICKS + TIME_STOP_RECOVERY_TICKS;

    // A stand is frozen by its own stopped time, so neither its tickCount nor the render
    // ticks advance while the animation has to play. The world time keeps going, so the
    // arms return on schedule instead of waiting for the time stop to end.
    private float timeStopAnimElapsed(float partialTick) {
        long gameTime = level.getGameTime();
        if (timeStopAnimStart < 0 || gameTime < timeStopAnimStart) {
            timeStopAnimStart = gameTime;
        }
        return (gameTime - timeStopAnimStart) + partialTick;
    }

    // The action replaces the held WINDUP with the cast pose client-side, but the stand is
    // already frozen by that time, so the released hold is still reported for one frame.
    // Keep the fully wound up pose then, otherwise the arms snap back and start over.
    private float timeStopWindupCompletion(float holdCompletion) {
        boolean castStarted = level.isClientSide() && getStandPose() == TimeStop.ANIM
                && !isChargingTimeStop(getUserPower());
        return castStarted ? 1F : holdCompletion;
    }

    private boolean prevTickJumpInput = false;

    @Override
    public void moveStandManually(float strafe, float forward, boolean jumping, boolean sneaking) {
        boolean startJumping = jumping && !prevTickJumpInput;
        prevTickJumpInput = jumping;
        if (startJumping && isManuallyControlled() && canMoveManually()) {
            playSound(InitSounds.OTW_JUMP.get(), getSoundVolume(), 1.0F);
        }
        super.moveStandManually(strafe, forward, jumping, sneaking);
    }

    @Override
    public void onKnivesThrow(World world, PlayerEntity playerUser, ItemStack knivesStack, int knivesThrown) {
        if (world.isClientSide()) {
            return;
        }

        if (knivesThrown > 1 && TimeStopHandler.isTimeStopped(playerUser.level, playerUser.blockPosition())) {
            playerUser.getCapability(PlayerUtilCapProvider.CAPABILITY).ifPresent(cap -> {
                cap.knivesThrewTicks = 80;
            });
        }

        if (!playerUser.isShiftKeyDown() && knivesStack.getCount() > 0) {
            int standKnives = Math.min(knivesStack.getCount(), KnifeItem.MAX_KNIVES_THROW);

            for (int i = 0; i < standKnives; i++) {
                KnifeEntity knifeEntity = new KnifeEntity(world, playerUser);
                knifeEntity.setPos(this.getX(), this.getEyeY() - 0.1, this.getZ());
                knifeEntity.setTimeStopFlightTicks(5);
                knifeEntity.shootFromRotation(playerUser, 1.5F, i == 0 ? 1.0F : 16.0F);
                world.addFreshEntity(knifeEntity);
            }

            world.playSound(null, this.getX(), this.getY(), this.getZ(),
                    standKnives == 1 ? ModSounds.KNIFE_THROW.get() : ModSounds.KNIVES_THROW.get(),
                    SoundCategory.PLAYERS, 0.5F, 0.4F / (random.nextFloat() * 0.4F + 0.8F));

            if (!playerUser.abilities.instabuild) {
                knivesStack.shrink(standKnives);
            }
        }
    }
}
