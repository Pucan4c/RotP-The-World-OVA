package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.BarrageSwingsHolder;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.StandTwoHandedBarrageAnimation;
import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.util.HandSide;

public class KickBarrageAnimation extends StandTwoHandedBarrageAnimation<OTWEntity> {

    public KickBarrageAnimation(StandEntityModel<OTWEntity> model, IModelPose<OTWEntity> loop, IModelPose<OTWEntity> recovery) {
        super(model, loop, recovery);
    }

    @Override
    protected float getLoopLen() {
        return OTWKickBarrage.KICK_ANIM_LOOP_LEN;
    }

    @Override
    protected boolean switchesArms() {
        return false;
    }

    @Override
    protected HandSide getHandSide(StandEntityAction.Phase phase, OTWEntity entity, float ticks) {
        return HandSide.RIGHT;
    }

    /**
     * No afterimage on the kicking leg, for now: the swing ghosts would draw extra copies of
     * the leg over the hit. The leg still moves, the motion comes from the kick and retract
     * poses of the clip.
     */
    @Override
    protected void addSwing(OTWEntity entity, BarrageSwingsHolder swings, HandSide side, float f, double maxOffset) {
    }
}
