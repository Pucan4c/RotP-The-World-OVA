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
import net.minecraft.world.World;

public class OTWKickBarrage extends StandEntityMeleeBarrage {
    public static final StandPose KICK_BARRAGE = new StandPose("kickBarrage");

    /**
     * How many ticks one loop of the clip takes: a high kick and a low kick, each with its fold.
     * The clip was authored for 4; 5 plays it a fifth slower.
     */
    public static final float KICK_ANIM_LOOP_LEN = 5F;
    /**
     * The kicks land less often than the punches of a hand barrage: only one hit in this many
     * of what a hand barrage would land goes through. It used to be 2, now the kicks hit about
     * a fifth less often than before, and the leg swings a fifth slower to match.
     */
    private static final float HIT_RATE_DIVISOR = 2.5F;
    /**
     * The leg needs room, so the stand steps further away from the user than it does for the
     * hand barrage, which keeps it almost right next to them.
     */
    private static final double KICK_STANDOFF_MIN = 2.0D;
    private static final double KICK_STANDOFF = 2.8D;

    public OTWKickBarrage(Builder builder) {
        super(builder);
    }

    /** Uses the same effective attack speed as the hand barrage, at the leg barrage's slower rate. */
    public static int getKickHitsPerSecond(double attackSpeed) {
        return Math.round(StandStatFormulas.getBarrageHitsPerSecond(attackSpeed) / HIT_RATE_DIVISOR);
    }

    @Override
    public void standTickPerform(World world, StandEntity standEntity, IStandPower userPower, StandEntityTask task) {
        int hitsThisTick = 0;
        int hitsPerSecond = getKickHitsPerSecond(standEntity.getAttackSpeed());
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
