package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.stand.StandEntityLightAttack;
import com.github.standobyte.jojo.action.stand.punch.StandEntityPunch;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.util.mc.damage.StandEntityDamageSource;
import com.pucan4c.rotp_otw.init.InitSounds;

import net.minecraft.entity.Entity;

/**
 * The stand's light punch. It is the regular light attack of the base mod, but the
 * impact sound is forced to the punch sound of this addon: the builder's punchSound
 * alone is enough only while nothing overrides punchEntity, and that is easy to break
 * when the class is edited.
 */
public class OTWLightAttack extends StandEntityLightAttack {

    public OTWLightAttack(Builder builder) {
        super(builder);
    }

    @Override
    public StandEntityPunch punchEntity(StandEntity stand, Entity target, StandEntityDamageSource dmgSource) {
        return super.punchEntity(stand, target, dmgSource)
                .impactSound(InitSounds.OTW_PUNCH);
    }
}
