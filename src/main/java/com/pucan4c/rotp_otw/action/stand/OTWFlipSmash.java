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

/**
 * The smash finisher: the stand somersaults forward and drives a straight leg into the
 * target from above. The flip needs room in the animation, so the windup is longer than
 * the one of the regular heavy attack. Because the kick comes from above, the target is
 * slammed into the ground instead of being sent flying away from the user.
 */
public class OTWFlipSmash extends OTWSmash {

    // The heavy attack windup is the whole flip now, so it is played at a calmer pace.
    private static final float FLIP_WINDUP_MULTIPLIER = 1.5F;
    // How fast the target is driven into the ground.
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
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        // The same hit as the regular smash, but the target is not pushed away from the user.
        StandEntityPunch regularPunch = super.punchEntity(stand, target, dmgSource);
        return new SlamPunch(stand, target, dmgSource).damage(regularPunch.getDamage());
    }

    // The regular heavy punch is reused for the damage and the finisher value, only the
    // knockback is replaced by a downward slam.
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
                // Almost no sideways motion, the target is driven into the ground instead.
                living.setDeltaMovement(motion.x * 0.1D, -SLAM_SPEED, motion.z * 0.1D);
                living.hurtMarked = true;
            }
            return hurt;
        }
    }
}
