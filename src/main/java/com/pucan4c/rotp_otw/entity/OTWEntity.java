package com.pucan4c.rotp_otw.entity;

import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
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

import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class OTWEntity extends StandEntity {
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
    private final KickBarrageClock kickBarrageClock = new KickBarrageClock();

    public StandRelativeOffset getDefaultOffsetFromUser() {
        return isArmsOnlyMode() ? offsetDefaultArmsOnly : offsetDefault;
    }

    private static boolean isChargingTimeStop(IStandPower power) {
        return power != null && power.getHeldAction() == InitStands.OTW_TIME_STOP.get() && power.getUser() != null;
    }

    @Override
    public void tick() {
        super.tick();
        if (level.isClientSide()) {
            boolean kicking = getStandPose() == OTWKickBarrage.KICK_BARRAGE
                    && getCurrentTaskPhase().map(phase -> phase == Phase.PERFORM).orElse(false);
            int currentHits = OTWKickBarrage.getKickHitsPerSecond(getAttackSpeed());
            int fullHits = OTWKickBarrage.getKickHitsPerSecond(getAttributeValue(Attributes.ATTACK_SPEED));
            kickBarrageClock.tick(kicking, currentHits, fullHits, OTWKickBarrage.KICK_ANIM_LOOP_LEN);
        }
        if (level.isClientSide() && getStandPose() == TimeStop.ANIM
                && (isChargingTimeStop(getUserPower()) || timeStopAnimElapsed(0F) >= TIME_STOP_TOTAL)) {
            onSetPoseAnimEnded();
        }
    }

    public boolean isKickBarrageMoving() {
        return kickBarrageClock.isMoving();
    }

    /** One shared, interpolated phase for the kicking pose and its afterimages. */
    public float getKickBarrageLoopPosition(float partialTick) {
        return kickBarrageClock.position(partialTick);
    }

    @Override
    public StandPoseData getCurPose(float partialTick) {
        IStandPower power = getUserPower();
        if (isChargingTimeStop(power)) {
            timeStopAnimStart = -1;
            int duration = Math.max(1, InitStands.OTW_TIME_STOP.get().getHoldDurationMax(power));
            float progress = (power.getHeldActionTicks() + partialTick) / duration;
            return StandPoseData.start().standPose(TimeStop.ANIM)
                    .actionPhase(Phase.WINDUP)
                    .phaseCompletion(timeStopWindupCompletion(MathHelper.clamp(progress, 0F, 1F))).end();
        }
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
                    .phaseCompletion(recovering
                            ? Math.min((elapsed - TIME_STOP_PERFORM_TICKS - TIME_STOP_HOLD_TICKS) / TIME_STOP_RECOVERY_TICKS, 1F)
                            : Math.min(elapsed / TIME_STOP_PERFORM_TICKS, 1F))
                    .animTime(elapsed).end();
        }
        timeStopAnimStart = -1;
        return super.getCurPose(partialTick);
    }

    private static final int TIME_STOP_TOTAL = TIME_STOP_PERFORM_TICKS + TIME_STOP_HOLD_TICKS + TIME_STOP_RECOVERY_TICKS;

    private float timeStopAnimElapsed(float partialTick) {
        long gameTime = level.getGameTime();
        if (timeStopAnimStart < 0 || gameTime < timeStopAnimStart) {
            timeStopAnimStart = gameTime;
        }
        return (gameTime - timeStopAnimStart) + partialTick;
    }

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
