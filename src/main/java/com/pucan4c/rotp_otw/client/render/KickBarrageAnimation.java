package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransition;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransitionMultiple;
import com.github.standobyte.jojo.client.render.entity.pose.anim.IActionAnimation;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.BarrageSwingsHolder;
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

    /**
     * Where on a throw of the leg the afterimages are left, as a share of the time the throw
     * takes. An afterimage shows the leg as it was at that point, so these are spread along the
     * way the leg swings from the fold out to full extension.
     */
    private static final float[] AFTERIMAGE_MARKS = { 0.1F, 0.25F, 0.4F, 0.55F };
    /**
     * A single frame never leaves afterimages for more than this much of the loop (in
     * segments), so a lag spike does not dump a pile of them at once.
     */
    private static final float MAX_SEGMENTS_PER_UPDATE = 1.0F;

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
            float loopPos = ticks / OTWKickBarrage.KICK_ANIM_LOOP_LEN;
            loop.poseModel(MathHelper.frac(loopPos), entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            leaveLegAfterimages(entity, loopPos);
            break;
        }
        case RECOVERY:
            restartAfterimageClock(entity);
            recovery.poseModel(phaseCompletion, entity, ticks, yRotOffsetRad, xRotRad, HandSide.RIGHT);
            break;
        default:
            // The action skips its wind up, but if it ever runs, waiting in the first frame of
            // the clip is better than jumping.
            restartAfterimageClock(entity);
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
     * Leaves the afterimages the leg passed since the last frame. The loop is counted in
     * segments (fold to kick, kick to fold, and so on), and only the segments the leg is
     * thrown out on leave anything: when the leg folds back in there are no afterimages.
     * What was left is measured in the time of the game, not in frames, so the number of
     * afterimages does not depend on how fast the game renders.
     */
    private void leaveLegAfterimages(OTWEntity entity, float loopPos) {
        BarrageSwingsHolder<OTWEntity, StandEntityModel<OTWEntity>> swings = swingsOf(entity);
        if (swings == null) {
            return;
        }
        int segments = loop.segments();
        float segmentPos = loopPos * segments;
        float last = swings.getLoopCount();
        swings.setLoopCount(segmentPos);
        if (last < 0.0F || segmentPos <= last || segmentPos - last > MAX_SEGMENTS_PER_UPDATE) {
            // The first frame of a barrage, a frame seen twice, or a jump in time.
            return;
        }
        float segmentTicks = OTWKickBarrage.KICK_ANIM_LOOP_LEN / segments;
        int lastSegment = (int) Math.floor(segmentPos);
        for (int segment = (int) Math.floor(last); segment <= lastSegment; segment++) {
            if (!loop.isThrow(segment)) {
                continue;
            }
            for (float mark : AFTERIMAGE_MARKS) {
                float at = segment + mark;
                if (at > last && at <= segmentPos) {
                    // It lasts as long as the throw has left, so it is gone when the leg starts to fold.
                    swings.addSwing(new KickLegAfterimage(this, at / segments, (1.0F - mark) * segmentTicks));
                }
            }
        }
    }

    /** Forgets where the last frame was, so the next barrage starts counting afterimages from scratch. */
    private static void restartAfterimageClock(OTWEntity entity) {
        BarrageSwingsHolder<OTWEntity, StandEntityModel<OTWEntity>> swings = swingsOf(entity);
        if (swings != null) {
            swings.resetSwingTime();
        }
    }

    @SuppressWarnings("unchecked")
    private static BarrageSwingsHolder<OTWEntity, StandEntityModel<OTWEntity>> swingsOf(OTWEntity entity) {
        if (entity == null || !entity.level.isClientSide()) {
            return null;
        }
        return (BarrageSwingsHolder<OTWEntity, StandEntityModel<OTWEntity>>) entity.getBarrageSwingsHolder();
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

        /** How many segments (neighbouring frames of the clip) the loop is made of. */
        int segments() {
            return transitions.length;
        }

        /**
         * Whether the leg is thrown out on this segment, as opposed to folding back in. A segment
         * leads from one frame of the clip to the next, and the leg is thrown out when the frame
         * it leads to is one of the kicks.
         */
        boolean isThrow(int segment) {
            return OTWKickBarragePoses.isHitFrame(segment + 1);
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
