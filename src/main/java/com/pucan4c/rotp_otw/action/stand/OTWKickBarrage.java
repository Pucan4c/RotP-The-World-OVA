package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.ActionTarget;
import com.github.standobyte.jojo.action.stand.StandEntityMeleeBarrage;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandEntityTask;
import com.github.standobyte.jojo.entity.stand.StandPose;
import com.github.standobyte.jojo.entity.stand.StandRelativeOffset;
import com.github.standobyte.jojo.entity.stand.StandStatFormulas;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.world.World;

public class OTWKickBarrage extends StandEntityMeleeBarrage {
    public static final StandPose KICK_BARRAGE = new StandPose("kickBarrage");

    /** Close-range visual loop; the rate of actual hits is calibrated separately. */
    public static final float KICK_ANIM_LOOP_LEN = 4.9F;
    /**
     * The leg needs room, so the stand steps further away from the user than it does for the
     * hand barrage, which keeps it almost right next to them.
     */
    private static final double KICK_STANDOFF_MIN = 2.0D;
    private static final double KICK_STANDOFF = 2.8D;

    public OTWKickBarrage(Builder builder) {
        super(builder);
    }

    /** Hit rate at the current distance; stamina still affects the reference speed. */
    public static double getKickHitsPerSecond(StandEntity stand) {
        double nearSpeed = stand.getAttributeValue(Attributes.ATTACK_SPEED) * stand.getStaminaCondition();
        int nearHandHits = StandStatFormulas.getBarrageHitsPerSecond(nearSpeed);
        // RotP clamps range efficiency to 0.25 at maximum distance.
        int farHandHits = StandStatFormulas.getBarrageHitsPerSecond(nearSpeed * 0.25D);
        return KickBarrageRates.kickHitsPerSecond(farHandHits, nearHandHits, stand.getRangeEfficiency());
    }

    /** No-range rate at the stand's current stamina, for the visual animation clock. */
    public static int getNearKickHitsPerSecond(StandEntity stand) {
        int hits = getNoRangeHandHits(stand);
        return (int) KickBarrageRates.kickHitsPerSecond(hits, hits, 1.0D);
    }

    /** Full-stamina, no-range reference for keeping the visual speed in step with hits. */
    public static int getFullKickHitsPerSecond(StandEntity stand) {
        int handHits = StandStatFormulas.getBarrageHitsPerSecond(stand.getAttributeValue(Attributes.ATTACK_SPEED));
        return (int) KickBarrageRates.kickHitsPerSecond(handHits, handHits, 1.0D);
    }

    private static int getNoRangeHandHits(StandEntity stand) {
        double speed = stand.getAttributeValue(Attributes.ATTACK_SPEED) * stand.getStaminaCondition();
        return StandStatFormulas.getBarrageHitsPerSecond(speed);
    }

    @Override
    public void standTickPerform(World world, StandEntity standEntity, IStandPower userPower, StandEntityTask task) {
        int hitsThisTick = 0;
        double rate = getKickHitsPerSecond(standEntity);
        int hitsPerSecond = (int) rate;
        // The base barrage scheduler uses whole hits per second. Add the fractional
        // remainder probabilistically on the server, so small adjustments are not rounded away.
        double fractionalChance = KickBarrageRates.fractionalHitProbability(rate);
        if (!world.isClientSide() && fractionalChance > 0.0D
                && standEntity.getRandom().nextDouble() < fractionalChance) {
            hitsThisTick++;
        }
        int extraTickSwings = hitsPerSecond / 20;
        for (int i = 0; i < extraTickSwings; i++) {
            hitsThisTick++;
        }
        hitsPerSecond -= extraTickSwings * 20;

        if (standEntity.barrageHandler.popDelayedHit()) {
            hitsThisTick++;
        }
        else if (hitsPerSecond > 0) {
            double ticksInterval = 20D / hitsPerSecond;
            int intTicksInterval = (int) ticksInterval;
            if ((getStandActionTicks(userPower, standEntity) - task.getTick() + standEntity.barrageHandler.getHitsDelayed()) % intTicksInterval == 0) {
                if (!world.isClientSide()) {
                    double delayProb = ticksInterval - intTicksInterval;
                    if (standEntity.getRandom().nextDouble() < delayProb) {
                        standEntity.barrageHandler.delayHit();
                    }
                    else {
                        hitsThisTick++;
                    }
                }
            }
        }
        int barrageHits = hitsThisTick;
        standEntity.setBarrageHitsThisTick(barrageHits);
        if (barrageHits > 0) {
            kick(standEntity, task, world);
            if (world.isClientSide()) {
                clTtickSwingSound(task.getTick(), standEntity);
            }
        }
    }

    private void kick(StandEntity standEntity, StandEntityTask task, World world) {
        if (!world.isClientSide()) {
            ActionTarget target = task.getTarget();
            if (target.getType() == ActionTarget.TargetType.ENTITY) {
                Entity entity = target.getEntity();
                if (entity != null && standEntity.canHarm(entity)) {
                    StandEntityDamageSource dmgSource = standEntity.getDamageSource();
                    StandEntityPunch punch = punchEntity(standEntity, entity, dmgSource);
                    punch.doHit(task);
                    playPunchImpactSound(punch, ActionTarget.TargetType.ENTITY, true, false);
                    return;
                }
            }
        }
        standEntity.punch(task, this, task.getTarget());
    }

    @Override
    public StandRelativeOffset getOffsetFromUser(IStandPower standPower, StandEntity standEntity, StandEntityTask task) {
        // A step further than the reach the stand can punch from, and the stand never ends up
        // past the target, the offset helper clamps it to the distance to the target.
        double minOffset = Math.min(KICK_STANDOFF_MIN, standEntity.getMaxEffectiveRange());
        double maxOffset = Math.min(KICK_STANDOFF, standEntity.getMaxEffectiveRange() + 1.0D);

        return front3dOffset(standPower, standEntity, task.getTarget(), minOffset, maxOffset)
                .orElse(super.getOffsetFromUser(standPower, standEntity, task));
    }
}
