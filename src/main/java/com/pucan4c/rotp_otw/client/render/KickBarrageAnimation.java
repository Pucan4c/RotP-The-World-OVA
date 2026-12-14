package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransition;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransitionMultiple;
import com.github.standobyte.jojo.client.render.entity.pose.anim.IActionAnimation;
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
 *
 * While the leg is being thrown out it leaves afterimages behind it, like the fists of the hand
 * barrage do (see {@link KickLegAfterimage}). None are left while the leg folds back in.
 */
@SuppressWarnings("deprecation")
public class KickBarrageAnimation implements IActionAnimation<OTWEntity> {

    private final Loop loop;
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
        case PERFORM: {
            float loopPosition = entity == null ? 0.0F
                    : entity.getKickBarrageLoopPosition(ticks - entity.tickCount);
            loop.poseModel(MathHelper.frac(loopPosition),
                    entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        }
        case RECOVERY:
            recovery.poseModel(phaseCompletion, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        default:
            loop.poseModel(0.0F, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        }
    }

    void poseLoopAt(float loopProgress, OTWEntity entity, float yRotOffsetRad, float xRotRad) {
        loop.poseModel(MathHelper.frac(loopProgress), entity, 0.0F, yRotOffsetRad, xRotRad, HandSide.RIGHT);
    }

    private static class Loop implements IModelPose<OTWEntity> {
        private final ModelPoseTransition<OTWEntity>[] transitions;

        @SuppressWarnings("unchecked")
        Loop(ModelPose<OTWEntity>[] frames) {
            this.transitions = new ModelPoseTransition[frames.length];
            for (int i = 0; i < frames.length; i++) {
                ModelPose<OTWEntity> next = frames[(i + 1) % frames.length];
                this.transitions[i] = new ModelPoseTransition<OTWEntity>(frames[i], next)
                        .setEasing(progress -> {
                            float t = MathHelper.clamp(progress.floatValue(), 0.0F, 1.0F);
                            return t * t * (3.0F - 2.0F * t);
                        });
            }
        }

        @Override
        public void poseModel(float loopProgress, OTWEntity entity, float ticks,
                float yRotOffsetRad, float xRotRad, HandSide side) {
            float scaled = MathHelper.clamp(loopProgress, 0.0F, 0.9999F) * transitions.length;
            int index = (int) Math.floor(scaled);
            float segmentProgress = scaled - index;
            transitions[Math.floorMod(index, transitions.length)]
                    .poseModel(segmentProgress, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
        }

        @Override
        public IModelPose<OTWEntity> setEasing(java.util.function.UnaryOperator<Float> function) {
            return this;
        }
    }
}
