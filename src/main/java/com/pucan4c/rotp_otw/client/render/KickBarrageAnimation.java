package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.model.stand.HumanoidStandModel;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.BarrageSwingsHolder;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.StandTwoHandedBarrageAnimation;
import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.HandSide;

/**
 * Barrage animation for the kick barrage: the horizontal lean and the alternating
 * leg kicks live in the loop poses, while the afterimages render a single kicking
 * leg instead of an arm.
 */
public class KickBarrageAnimation extends StandTwoHandedBarrageAnimation<OTWEntity> {

    public KickBarrageAnimation(StandEntityModel<OTWEntity> model, IModelPose<OTWEntity> loop, IModelPose<OTWEntity> recovery) {
        super(model, loop, recovery);
    }

    // One kick takes twice as long as a punch of the arm barrage.
    @Override
    protected float getLoopLen() {
        return OTWKickBarrage.KICK_ANIM_LOOP_LEN;
    }

    @Override
    protected void addSwing(OTWEntity entity, BarrageSwingsHolder swings, HandSide side, float f, double maxOffset) {
        swings.addSwing(new StandLegBarrageSwing(this, f, this.getLoopLen(), side, maxOffset));
    }

    @Override
    public void animateSwing(OTWEntity entity, StandEntityModel<OTWEntity> model, float loopCompletion, HandSide side,
            float yRotOffsetRad, float xRotRad, float zRotOffsetRad) {
        super.animateSwing(entity, model, loopCompletion, side, yRotOffsetRad, xRotRad, zRotOffsetRad);
        // Fan the afterimage legs out, the same way the arm barrage spreads its fists.
        if (zRotOffsetRad != 0.0F) {
            HumanoidStandModel<OTWEntity> humanoid = (HumanoidStandModel<OTWEntity>) model;
            ModelRenderer leg = side == HandSide.LEFT ? humanoid.leftLeg : humanoid.rightLeg;
            leg.zRot += HumanoidStandModel.barrageHitEasing(loopCompletion) * zRotOffsetRad;
        }
    }
}
