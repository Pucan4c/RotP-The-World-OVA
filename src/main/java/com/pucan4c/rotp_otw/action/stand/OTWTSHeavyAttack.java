package com.pucan4c.rotp_otw.action.stand;

import java.util.function.Supplier;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.action.stand.TheWorldTSHeavyAttack;
import com.github.standobyte.jojo.action.stand.TimeStopInstant;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;
import com.pucan4c.rotp_otw.init.InitSounds;

import net.minecraft.entity.Entity;

/**
 * "Time Breaker" - a short time stop blink followed by a heavy punch,
 * identical to The World's Time Breaker but using the OVA voice lines and sounds.
 */
public class OTWTSHeavyAttack extends TheWorldTSHeavyAttack {

    public OTWTSHeavyAttack(StandEntityAction.Builder builder, Supplier<TimeStopInstant> timeStopBlink) {
        super(builder, timeStopBlink);
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        StandEntityPunch punch = super.punchEntity(stand, target, dmgSource);
        if (punch instanceof TheWorldTSHeavyPunch) {
            ((TheWorldTSHeavyPunch) punch).setVoiceLineOnKill(null);
        }
        return punch.impactSound(InitSounds.OTW_PUNCH_HEAVY);
    }
}
