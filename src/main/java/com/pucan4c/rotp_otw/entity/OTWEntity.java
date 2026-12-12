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
    // Match RotP's 1.2-second finish after the time stop fires.
    private static final int TIME_STOP_PERFORM_TICKS = 14;
    private static final int TIME_STOP_RECOVERY_TICKS = 10;

    public OTWEntity(StandEntityType<OTWEntity> type, World world) {
        super(type, world);
        unsummonOffset = getDefaultOffsetFromUser().copy();
    }

    private StandRelativeOffset offsetDefault = StandRelativeOffset.withYOffset(0, 0.60, -1);
    private StandRelativeOffset offsetDefaultArmsOnly = StandRelativeOffset.withYOffset(0, 0, 0.15);

    public StandRelativeOffset getDefaultOffsetFromUser() {
        return isArmsOnlyMode() ? offsetDefaultArmsOnly : offsetDefault;
    }

    private static boolean isChargingTimeStop(IStandPower power) {
        return power != null && power.getHeldAction() == InitStands.OTW_TIME_STOP.get() && power.getUser() != null;
    }

    @Override
    public void tick() {
        super.tick();
        // TimeStop sets a pose without a stand task. Unlike Gecko, the legacy animator
        // never ends it, so release it here even when the stand is off screen.
        if (level.isClientSide() && getStandPose() == TimeStop.ANIM
                && (tickCount - setPoseTime >= TIME_STOP_PERFORM_TICKS + TIME_STOP_RECOVERY_TICKS
                    || isChargingTimeStop(getUserPower()))) {
            onSetPoseAnimEnded();
        }
    }

    @Override
    public StandPoseData getCurPose(float partialTick) {
        IStandPower power = getUserPower();
        // Some RotP 0.2.2 builds omit WINDUP, so derive it from the current hold.
        if (isChargingTimeStop(power)) {
            int duration = Math.max(1, InitStands.OTW_TIME_STOP.get().getHoldDurationMax(power));
            float progress = (power.getHeldActionTicks() + partialTick) / duration;
            return StandPoseData.start().standPose(TimeStop.ANIM)
                    .actionPhase(Phase.WINDUP)
                    .phaseCompletion(MathHelper.clamp(progress, 0F, 1F)).end();
        }
        if (getStandPose() == TimeStop.ANIM) {
            float elapsed = tickCount - setPoseTime + partialTick;
            float recovery = (elapsed - TIME_STOP_PERFORM_TICKS) / TIME_STOP_RECOVERY_TICKS;
            return StandPoseData.start().standPose(TimeStop.ANIM)
                    .actionPhase(recovery < 0 ? Phase.PERFORM : Phase.RECOVERY)
                    .phaseCompletion(recovery < 0 ? 1F : Math.min(recovery, 1F))
                    .animTime(elapsed).end();
        }
        return super.getCurPose(partialTick);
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
