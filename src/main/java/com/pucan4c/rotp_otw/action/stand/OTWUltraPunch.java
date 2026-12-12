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

    public OTWUltraPunch(Builder builder) {
        super(builder);
    }

    // The windup is fixed (not the usual stat-based formula) so that the timing stays
    // consistent: hold duration + 10 ticks of windup, just after the diova_die shout ends.
    @Override
    public int getStandWindupTicks(IStandPower standPower, StandEntity standEntity) {
        return 10;
    }

    // RotP skips action cooldowns for creative players, which made DIE! feel like it
    // had no cooldown at all. Keep it even in creative so it can't be chain-spammed.
    @Override
    protected int getCooldownAdditional(IStandPower power, int ticksHeld) {
        return this.cooldown;
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        return super.punchEntity(stand, target, dmgSource)
                .armorPiercing((float) stand.getAttackDamage() * 0.01F)
                .addKnockback(14F)
                .knockbackXRot(-2)
                .disableBlocking((float) stand.getProximityRatio(target) - 0.25F)
                // The DIE! punch has its own impact sound (the base class used to force
                // OTW_PUNCH_HEAVY here, which silently overrode the builder setting).
                .impactSound(InitSounds.OTW_ULTRA_PUNCH);
    }

    @Override
    public SoundEvent getPunchSwingSound() {
        return null;
    }
}
