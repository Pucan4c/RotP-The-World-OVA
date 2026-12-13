package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransitionMultiple;
import com.github.standobyte.jojo.client.render.entity.pose.anim.PosedActionAnimation;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.util.HandSide;

/**
 * Plays the frames of the kick barrage clip in the order the clip has them: fold, high kick,
 * fold, low kick, and so on, with the arms moving along with each of those. Every hit lands
 * either higher or lower than the last, which is what keeps the loop from looking repeated.
 *
 * The way out is the tail of the clip, which ends exactly on the idle stance, so nothing
 * jumps when the barrage stops.
 */
public class KickBarrageAnimation extends PosedActionAnimation<OTWEntity> {

    private KickBarrageAnimation(Builder<OTWEntity> builder) {
        super(builder);
    }

    /** The whole animation for the barrage: the loop, then the tail of the clip into the idle. */
    public static KickBarrageAnimation create(ModelPose<OTWEntity>[] frames,
            ModelPose<OTWEntity>[] closing, IModelPose<OTWEntity> idle) {
        Builder<OTWEntity> builder = new Builder<>();
        builder.addPose(StandEntityAction.Phase.PERFORM, new Loop(frames));
        ModelPoseTransitionMultiple.Builder<OTWEntity> tail =
                new ModelPoseTransitionMultiple.Builder<>(closing[0]);
        for (int i = 1; i < closing.length; i++) {
            tail.addPose((float) i / (float) closing.length, closing[i]);
        }
        builder.addPose(StandEntityAction.Phase.RECOVERY, tail.build(idle));
        return new KickBarrageAnimation(builder);
    }

    /** The pose of the frame the loop is on, without blending between frames. */
    public static ModelPose<OTWEntity> frame(ModelPose<OTWEntity>[] frames, float loops) {
        int index = (int) Math.floor(fract(loops) * frames.length);
        return frames[Math.floorMod(index, frames.length)];
    }

    private static float fract(float value) {
        return value - (float) Math.floor(value);
    }

    /**
     * The loop of the barrage. The stand animation calls it with the loop progress, and the
     * frame is picked from that instead of blending two poses: the easing of a transition
     * would smooth away the fold between the kicks.
     */
    private static class Loop implements IModelPose<OTWEntity> {
        private final ModelPose<OTWEntity>[] frames;

        Loop(ModelPose<OTWEntity>[] frames) {
        }

        @Override
        public void poseModel(float loopProgress, OTWEntity entity, float ticks,
                float yRotOffsetRad, float xRotRad, HandSide side) {
            frame(frames, loopProgress).poseModel(1.0F, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
        }
    }
}
