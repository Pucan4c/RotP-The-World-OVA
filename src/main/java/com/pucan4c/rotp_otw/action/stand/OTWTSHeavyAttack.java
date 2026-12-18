package com.pucan4c.rotp_otw.action.stand;

import java.util.function.Supplier;

import com.github.standobyte.jojo.action.ActionTarget;
import com.github.standobyte.jojo.action.stand.StandAction;
import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.action.stand.TheWorldTSHeavyAttack;
import com.github.standobyte.jojo.action.stand.TimeStop;
import com.github.standobyte.jojo.action.stand.TimeStopInstant;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;
import com.pucan4c.rotp_otw.init.InitSounds;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class OTWTSHeavyAttack extends TheWorldTSHeavyAttack {

    public OTWTSHeavyAttack(StandEntityAction.Builder builder, Supplier<TimeStop> timeStop) {
        super(builder, silentBlink(timeStop));
    }

    private static Supplier<TimeStopInstant> silentBlink(Supplier<TimeStop> timeStop) {
        TimeStopInstant silent = new TimeStopInstant(new StandAction.Builder(), timeStop, () -> null, true);
        return () -> silent;
    }

    @Override
    protected void preTaskInit(World world, IStandPower power, StandEntity stand, ActionTarget target) {
        TimeBreakerSoundScope.run(() -> super.preTaskInit(world, power, stand, target));
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        StandEntityPunch punch = super.punchEntity(stand, target, dmgSource);
        if (punch instanceof TheWorldTSHeavyPunch) {
            ((TheWorldTSHeavyPunch) punch).setVoiceLineOnKill(null);
        }
        return punch.impactSound(InitSounds.OTW_ULTRA_PUNCH);
    }
}
