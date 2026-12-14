package com.pucan4c.rotp_otw.action.stand;

import java.util.function.Supplier;

import com.github.standobyte.jojo.action.stand.StandAction;
import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.action.stand.TheWorldTSHeavyAttack;
import com.github.standobyte.jojo.action.stand.TimeStop;
import com.github.standobyte.jojo.action.stand.TimeStopInstant;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;
import com.pucan4c.rotp_otw.init.InitSounds;

import net.minecraft.entity.Entity;

public class OTWTSHeavyAttack extends TheWorldTSHeavyAttack {

    public OTWTSHeavyAttack(StandEntityAction.Builder builder, Supplier<TimeStop> timeStop) {
        super(builder, silentBlink(timeStop));
    }

    /**
     * The base Time Breaker borrows the blink action's sound when repositioning the stand.
     * Use a separate soundless blink configuration with the same base time stop and cost;
     * the registered blink action keeps its own sound and behavior.
     */
    private static Supplier<TimeStopInstant> silentBlink(Supplier<TimeStop> timeStop) {
        TimeStopInstant silent = new TimeStopInstant(new StandAction.Builder(), timeStop, () -> null, true);
        return () -> silent;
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
