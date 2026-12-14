package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransition;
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
 *
 * While the leg is being thrown out it leaves afterimages behind it, like the fists of the hand
 * barrage do (see {@link KickLegAfterimage}). None are left while the leg folds back in.
 */
@SuppressWarnings("deprecation")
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
        case PERFORM: {
            // The loop of the barrage runs on the ticks of the game, not on the completion of
            // the whole attack: the attack lasts seconds and a single kick a few ticks, so the
            // progress of the attack would barely move the leg at all.
            loop.poseModel(MathHelper.frac(ticks / OTWKickBarrage.KICK_ANIM_LOOP_LEN),
                    entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        }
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

    /**
     * Poses the model the way the loop has it at a point of the loop. The afterimages use it to
     * draw the leg where it was when they were left.
     *
     * @param loopProgress the position in the loop, only the fractional part counts
     */
    void poseLoopAt(float loopProgress, OTWEntity entity, float yRotOffsetRad, float xRotRad) {
        loop.poseModel(MathHelper.frac(loopProgress), entity, 0.0F, yRotOffsetRad, xRotRad, HandSide.RIGHT);
    }

    /**
     * The loop of the barrage. The clip frames are poses the leg passes through, not stills to
     * hold: playing one frame per tick and jumping to the next made the animation step frame
     * by frame and snap. So each pair of neighbouring frames (the last one wraps back to the
     * first) is a transition, and the loop blends through it for the whole segment.
     *
     * The blend is eased with a smoothstep, which is slow at both ends of a segment: the leg
     * gathers for an instant in the fold, swings fast through the middle where the kick lands,
     * and settles for an instant at full extension before it folds again. The fold between
     * kicks survives, it just stops being a jump cut.
     */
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
            // The segments carry their own easing; blending the whole loop would not line up
            // with the frames the hits land on.
            return this;
        }
    }
}
