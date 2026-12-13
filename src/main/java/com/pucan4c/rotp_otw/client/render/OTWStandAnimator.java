package com.pucan4c.rotp_otw.client.render;

import java.util.List;
import java.util.Map;

import javax.annotation.Nullable;

import com.github.standobyte.jojo.client.render.entity.animnew.stand.LegacyStandAnimator;
import com.github.standobyte.jojo.client.render.entity.animnew.stand.StandPoseData;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.anim.IActionAnimation;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandPose;

/**
 * The game turns the head of the OVA stand after the player on its own, and the head does not
 * hang off the torso, it sits next to it on the root. So after every frame the model can put
 * the head back on the neck line of the chest, last, on top of everything the poses and the
 * game have done to it. In the idle that is the whole trick that keeps the head attached, and
 * on the way out of an action it is what stops it from sliding off.
 */
public class OTWStandAnimator<T extends StandEntity> extends LegacyStandAnimator<T> {

    public OTWStandAnimator(StandEntityModel<T> model, ModelPose<T> poseReset, IModelPose<T> idlePose,
            IModelPose<T> idleLoop, List<IModelPose<T>> summonPoses, Map<StandPose, IActionAnimation<T>> actionAnim) {
        super(model, poseReset, idlePose, idleLoop, summonPoses, actionAnim);
    }

    @Override
    public <A extends StandEntity> void poseStandPost(@Nullable A standEntity, StandEntityModel<A> standEntityModel) {
        super.poseStandPost(standEntity, standEntityModel);
        if (standEntityModel instanceof OTWModel) {
            ((OTWModel) standEntityModel).weldHeadToNeck();
        }
    }

    @Override
    public <A extends StandEntity> boolean poseStand(@Nullable A standEntity, StandEntityModel<A> standEntityModel,
            StandPoseData poseData, float ticks, float yRotOffsetDeg, float xRotDeg) {
        boolean handled = super.poseStand(standEntity, standEntityModel, poseData, ticks, yRotOffsetDeg, xRotDeg);
        // The idle also turns the head after the player through the game animator, so it has to
        // be welded after the idle has posed the stand, before the frame is drawn.
        if (standEntityModel instanceof OTWModel) {
            ((OTWModel) standEntityModel).weldHeadToNeck();
        }
        return handled;
    }
}
