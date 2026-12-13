package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransitionMultiple;
import com.github.standobyte.jojo.client.render.entity.pose.anim.IActionAnimation;
import com.pucan4c.rotp_otw.action.stand.OTWKickBarrage;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.util.HandSide;
import net.minecraft.util.math.MathHelper;

/**
 * Plays the frames of the kick barrage clip in the order the clip has them: fold, high kick,
 * fold, low kick, and so on, with the arms moving along with each of those. Every hit lands
 * either higher or lower than the last, which is what keeps the loop from looking repeated.
 *
 * The way out is the tail of the clip, which ends exactly on the idle stance, so nothing
 * jumps when the barrage stops.
 */
public class KickBarrageAnimation implements IActionAnimation<OTWEntity> {

    /** The loop of the clip. */
    private final Loop loop;
    /** The tail of the clip, walking the stand into the idle stance. */
    private final IModelPose<OTWEntity> recovery;

    private KickBarrageAnimation(Loop loop, IModelPose<OTWEntity> recovery) {
        this.loop = loop;
        this.recovery = recovery;
    }

    public static KickBarrageAnimation create(ModelPose<OTWEntity>[] frames,
            ModelPose<OTWEntity>[] closing, IModelPose<OTWEntity> idle) {
        ModelPoseTransitionMultiple.Builder<OTWEntity> tail =
                new ModelPoseTransitionMultiple.Builder<>(closing[0]);
        for (int i = 1; i < closing.length; i++) {
            tail.addPose((float) i / (float) closing.length, closing[i]);
        }
        return new KickBarrageAnimation(new Loop(frames), tail.build(idle));
    }

    @Override
    public void animate(StandEntityAction.Phase phase, float phaseCompletion, OTWEntity entity, float ticks,
            float yRotOffsetRad, float xRotRad, HandSide side) {
        if (phase == null) {
            return;
        }
        switch (phase) {
        case PERFORM:
            // The loop of the barrage runs on the ticks of the game, not on the completion of
            // the whole attack: the attack lasts seconds and a single kick a few ticks, so the
            // progress of the attack would barely move the leg at all.
            loop.poseModel(MathHelper.frac(ticks / OTWKickBarrage.KICK_ANIM_LOOP_LEN),
                    entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        case RECOVERY:
            recovery.poseModel(phaseCompletion, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        default:
            // The action skips its wind up, but if it ever runs, waiting in the first frame of
            // the clip is better than jumping.
            loop.poseModel(0.0F, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        }
    }

    /** The pose of the frame the loop is on. */
    static ModelPose<OTWEntity> frameAt(ModelPose<OTWEntity>[] frames, float loopProgress) {
        int index = (int) Math.floor(loopProgress * frames.length);
        return frames[Math.floorMod(index, frames.length)];
    }

    /**
     * The loop of the barrage, played frame by frame. A transition between two poses would
     * blend the frames, and its easing would smooth away the fold between the kicks.
     */
    private static class Loop implements IModelPose<OTWEntity> {
        private final ModelPose<OTWEntity>[] frames;

        Loop(ModelPose<OTWEntity>[] frames) {
            this.frames = frames;
        }

        @Override
        public void poseModel(float loopProgress, OTWEntity entity, float ticks,
                float yRotOffsetRad, float xRotRad, HandSide side) {
            frameAt(frames, MathHelper.clamp(loopProgress, 0.0F, 0.9999F))
                    .poseModel(1.0F, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
        }

        @Override
        public IModelPose<OTWEntity> setEasing(java.util.function.UnaryOperator<Float> function) {
            // The frames are played one by one, easing between them would blend them together.
            return this;
        }
    }
}
