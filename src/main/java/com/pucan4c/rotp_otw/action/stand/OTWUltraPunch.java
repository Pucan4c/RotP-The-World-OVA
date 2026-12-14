package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.stand.StandEntityHeavyAttack;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandPose;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;
import com.pucan4c.rotp_otw.init.InitSounds;

import net.minecraft.entity.Entity;
import net.minecraft.util.SoundEvent;

public class OTWUltraPunch extends StandEntityHeavyAttack {
    public static final StandPose ULTRA_PUNCH = new StandPose("ultra_punch");
    // Scale the normal heavy attack's extra knockback instead of replacing it
    // with a fixed, excessively large value.
    private static final float KNOCKBACK_MULTIPLIER = 1.3F;

    public OTWUltraPunch(Builder builder) {
        super(builder);
    }

    @Override
    public int getStandWindupTicks(IStandPower standPower, StandEntity standEntity) {
        return 10;
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        return super.punchEntity(stand, target, dmgSource)
                .armorPiercing((float) stand.getAttackDamage() * 0.01F)
                .multiplyAddKnockback(KNOCKBACK_MULTIPLIER)
                .knockbackXRot(-2)
                .disableBlocking((float) stand.getProximityRatio(target) - 0.25F)
                .impactSound(InitSounds.OTW_ULTRA_PUNCH);
    }

    @Override
    public SoundEvent getPunchSwingSound() {
        return null;
    }
}
