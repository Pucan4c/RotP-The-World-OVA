package com.pucan4c.rotp_otw.action.stand;

import com.github.standobyte.jojo.action.stand.StandEntityHeavyAttack;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandStatFormulas;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;

/**
 * The smash finisher: the stand somersaults forward and drives a straight leg into the
 * target from above. The flip needs room in the animation, so the windup is longer than
 * the one of the regular heavy attack - the punch itself is unchanged.
 */
public class OTWFlipSmash extends OTWSmash {

    // The heavy attack windup is the whole flip now, so it is played at a calmer pace.
    private static final float FLIP_WINDUP_MULTIPLIER = 1.5F;

    public OTWFlipSmash(Builder builder) {
        super(builder);
    }

    @Override
    public int getStandWindupTicks(IStandPower standPower, StandEntity standEntity) {
        int windup = StandStatFormulas.getHeavyAttackWindup(
                standEntity.getAttackSpeed(), standEntity.getFinisherMeter());
        return Math.max(1, Math.round(windup * FLIP_WINDUP_MULTIPLIER));
    }
}
