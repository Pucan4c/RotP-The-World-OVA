package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.model.stand.HumanoidStandModel;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.action.stand.StandEntityAction.Phase;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.BarrageSwingsHolder;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.StandTwoHandedBarrageAnimation;
import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.HandSide;

public class KickBarrageAnimation extends StandTwoHandedBarrageAnimation<OTWEntity> {
    private IModelPose<OTWEntity> windupPose;

    public KickBarrageAnimation(StandEntityModel<OTWEntity> model, IModelPose<OTWEntity> loop, IModelPose<OTWEntity> recovery) {
        super(model, loop, recovery);
    }

    /** The pose played while the stand turns before the first kick. */
    public void setWindupPose(IModelPose<OTWEntity> windupPose) {
        this.windupPose = windupPose;
    }

    @Override
    public void animate(Phase phase, float phaseCompletion, OTWEntity entity, float ticks,
            float yRotOffsetRad, float xRotRad, HandSide side) {
        if (phase == Phase.WINDUP && windupPose != null) {
            windupPose.poseModel(phaseCompletion, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            return;
        }
        super.animate(phase, phaseCompletion, entity, ticks, yRotOffsetRad, xRotRad, side);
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

    @Override
    protected void addSwing(OTWEntity entity, BarrageSwingsHolder swings, HandSide side, float f, double maxOffset) {
        swings.addSwing(new StandLegBarrageSwing(this, f, this.getLoopLen(), HandSide.RIGHT, maxOffset));
    }

    @Override
    public void animateSwing(OTWEntity entity, StandEntityModel<OTWEntity> model, float loopCompletion, HandSide side,
            float yRotOffsetRad, float xRotRad, float zRotOffsetRad) {
        super.animateSwing(entity, model, loopCompletion, HandSide.RIGHT, yRotOffsetRad, xRotRad, zRotOffsetRad);
        if (zRotOffsetRad != 0.0F) {
            HumanoidStandModel<OTWEntity> humanoid = (HumanoidStandModel<OTWEntity>) model;
            ModelRenderer leg = humanoid.rightLeg;
            leg.zRot += HumanoidStandModel.barrageHitEasing(loopCompletion) * zRotOffsetRad;
        }
    }
}
