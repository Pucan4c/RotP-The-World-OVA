package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.stand.StandEntityHeavyAttack;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandStatFormulas;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.vector.Vector3d;

public class OTWFlipSmash extends OTWSmash {

    /**
     * The somersault is played through the wind up of the attack, so this is what sets how fast
     * the flip is. It was 1.1; 1.4 makes the flip a bit slower (around a fifth), the hit still
     * lands at the end of the flip.
     */
    private static final float FLIP_WINDUP_MULTIPLIER = 1.4F;
    private static final float FLIP_RECOVERY_MULTIPLIER = 0.5F;
    private static final double SLAM_SPEED = 0.7D;

    public OTWFlipSmash(Builder builder) {
        super(builder);
    }

    @Override
    public int getStandWindupTicks(IStandPower standPower, StandEntity standEntity) {
        int windup = StandStatFormulas.getHeavyAttackWindup(
                standEntity.getAttackSpeed(), standEntity.getFinisherMeter());
        return Math.max(1, Math.round(windup * FLIP_WINDUP_MULTIPLIER));
    }

    @Override
    public int getStandRecoveryTicks(IStandPower standPower, StandEntity standEntity) {
        int recovery = super.getStandRecoveryTicks(standPower, standEntity);
        return Math.max(1, Math.round(recovery * FLIP_RECOVERY_MULTIPLIER));
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        StandEntityPunch regularPunch = super.punchEntity(stand, target, dmgSource);
        return new SlamPunch(stand, target, dmgSource).damage(regularPunch.getDamage());
    }

    private static class SlamPunch extends StandEntityPunch {

        SlamPunch(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
            super(stand, target, dmgSource);
        }

        @Override
        protected boolean doAttack(StandEntity stand, Entity target, StandEntityDamageSource dmgSource, float damage) {
            boolean hurt = super.doAttack(stand, target, dmgSource, damage);
            if (hurt && !stand.level.isClientSide() && target instanceof LivingEntity) {
                LivingEntity living = (LivingEntity) target;
                Vector3d motion = living.getDeltaMovement();
                living.setDeltaMovement(motion.x * 0.1D, -SLAM_SPEED, motion.z * 0.1D);
                living.hurtMarked = true;
            }
            return hurt;
        }
    }
}
