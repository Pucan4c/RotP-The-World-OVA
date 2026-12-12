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

    // The kicks land slower than the fists, but the stand throws them from further away.
    private static final int SLOWDOWN = 2;
    public static final float KICK_ANIM_LOOP_LEN = 4F * SLOWDOWN;
    // The arm barrage stands 1.5 blocks away, which puts its fists 4 blocks from the
    // target. The kicks stand 2.5 blocks away and reach 2.5 blocks more: 5 blocks.
    private static final double KICK_STANDOFF = 2.5D;

    public OTWKickBarrage(Builder builder) {
        super(builder);
    }

    @Override
    public void standTickPerform(World world, StandEntity standEntity, IStandPower userPower, StandEntityTask task) {
        int hitsThisTick = 0;
        int hitsPerSecond = StandStatFormulas.getBarrageHitsPerSecond(standEntity.getAttackSpeed()) / SLOWDOWN;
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

    // The core punch throws away a target that is outside of the stand's melee reach, so
    // on the server the already selected target is kicked directly. The client still goes
    // through the regular path to keep the sounds and the swing in sync.
    private void kick(StandEntity standEntity, StandEntityTask task, World world) {
        if (!world.isClientSide()) {
            ActionTarget target = task.getTarget();
            if (target.getType() == ActionTarget.TargetType.ENTITY) {
                Entity entity = target.getEntity();
                if (entity != null && standEntity.canHarm(entity)) {
                    StandEntityDamageSource dmgSource = standEntity.getDamageSource();
                    StandEntityPunch punch = punchEntity(standEntity, entity, dmgSource);
                    // doHit applies the hit itself, the reach check is skipped on purpose.
                    punch.doHit(task);
                    playPunchImpactSound(punch, ActionTarget.TargetType.ENTITY, true, false);
                    return;
                }
            }
        }
        standEntity.punch(task, this, task.getTarget());
    }

    // The stand keeps its distance and kicks from there, so the kick lands 5 blocks away
    // instead of 4 like the arms do. Out of reach targets are still hit (see kick()).
    @Override
    public StandRelativeOffset getOffsetFromUser(IStandPower standPower, StandEntity standEntity, StandEntityTask task) {
        double offset = Math.min(KICK_STANDOFF, standEntity.getMaxEffectiveRange());

        return front3dOffset(standPower, standEntity, task.getTarget(), offset, offset)
                .orElse(super.getOffsetFromUser(standPower, standEntity, task));
    }
}
