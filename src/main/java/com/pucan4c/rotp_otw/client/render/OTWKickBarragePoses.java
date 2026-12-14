package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The poses of the kick barrage, taken from the clip animated in Blockbench.
 *
 * The clip is not a two sided loop: the leg folds in, is thrown out high, folds in again and is
 * thrown out low, and the arms are held differently for the high and the low hit. The frames
 * are listed here in the order the clip plays them, so the leg keeps alternating and the arms
 * keep changing with it.
 *
 * The clip is taken into the game model mirrored: x and y are negated, and the four hundred
 * degrees of body turn the clip wraps around are brought back into -180..180 so the stance does
 * not spin around an extra turn.
 */
public class OTWKickBarragePoses {

    /** Folded in, the arms pulled back, right before the high kick. */
    private static final Object[] FOLD_HIGH = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "head", -25F, -12.5F, 50F,
            "leftArm", -51.63F, 29.18F, -19.87F,
            "leftForeArm", -77.5F, 2.49F, 0.22F,
            "rightArm", 47.5F, 0F, 12.5F,
            "rightForeArm", -57.5F, 0F, 0F,
            "leftLeg", -44.45F, -14.49F, -15.54F,
            "leftLowerLeg", 95F, 0F, 0F,
            "rightLeg", -95F, 0F, 72.5F,
            "rightLowerLeg", 95F, 0F, 0F,
    };

    /** The kick that goes out high, the leg almost straight. */
    private static final Object[] KICK_HIGH = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "head", -25F, -12.5F, 50F,
            "leftArm", -41.63F, 29.18F, -22.37F,
            "leftForeArm", -77.5F, 2.49F, 0.22F,
            "rightArm", 42.5F, 0F, 12.5F,
            "rightForeArm", -67.5F, 0F, 0F,
            "leftLeg", -39.45F, -14.49F, -15.54F,
            "leftLowerLeg", 87.5F, 0F, 0F,
            "rightLeg", -47.5F, 0F, 85F,
            "rightLowerLeg", 22.5F, 0F, 0F,
    };

    /** Folded in, the arms pulled in a little further, right before the low kick. */
    private static final Object[] FOLD_LOW = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "head", -25F, -12.5F, 50F,
            "leftArm", -44.13F, 31.68F, -22.37F,
            "leftForeArm", -82.5F, 2.49F, 0.22F,
            "rightArm", 47.5F, 0F, 12.5F,
            "rightForeArm", -57.5F, 0F, 0F,
            "leftLeg", -41.95F, -14.49F, -15.54F,
            "leftLowerLeg", 92.5F, 0F, 0F,
            "rightLeg", -95F, 0F, 72.5F,
            "rightLowerLeg", 95F, 0F, 0F,
    };

    /** The kick that goes out low, the leg folded down at the knee. */
    private static final Object[] KICK_LOW = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "head", -25F, -12.5F, 50F,
            "leftArm", -39.13F, 29.18F, -22.37F,
            "leftForeArm", -82.5F, 2.49F, 0.22F,
            "rightArm", 42.5F, 0F, 12.5F,
            "rightForeArm", -60F, 0F, 0F,
            "leftLeg", -39.45F, -14.49F, -15.54F,
            "leftLowerLeg", 87.5F, 0F, 0F,
            "rightLeg", -47.5F, 0F, 67.5F,
            "rightLowerLeg", 22.5F, 0F, 0F,
    };

    /** The clip turning back towards the idle stance, the last kick still on the leg. */
    private static final Object[] CLOSING = {
            "body", -31.33F, -32.54F, 23.7F,
            "upperPart", 0F, -0.83F, 16.67F,
            "head", -20.5F, -17.92F, 33.34F,
            "leftArm", -23.67F, 22.73F, -23.26F,
            "leftForeArm", -59.03F, 2.59F, 6.34F,
            "rightArm", 29.35F, -2.71F, 18.21F,
            "rightForeArm", -51.53F, -1.53F, -7.24F,
            "leftLeg", -23.73F, -12.05F, -14.43F,
            "leftLowerLeg", 65.84F, 0F, 0F,
            "rightLeg", -61.06F, -3.76F, 51.88F,
            "rightLowerLeg", 70F, 0F, 0F,
    };

    /** Almost down, the arms already opening. */
    private static final Object[] SETTLING = {
            "body", -19.67F, -13.38F, 11.2F,
            "upperPart", 0F, -4.17F, 8.34F,
            "head", -6.75F, -15.63F, 23.01F,
            "leftArm", -5.7F, 16.28F, -24.16F,
            "leftForeArm", -35.56F, 2.7F, 12.46F,
            "rightArm", 16.21F, -5.42F, 23.92F,
            "rightForeArm", -43.07F, -3.05F, -14.47F,
            "leftLeg", -5.51F, -9.6F, -13.33F,
            "leftLowerLeg", 39.17F, 0F, 0F,
            "rightLeg", -27.12F, -7.53F, 31.26F,
            "rightLowerLeg", 45F, 0F, 0F,
    };

    /** The last frame of the clip, close to the idle stance, so the way out is smooth. */
    private static final Object[] LANDING = {
            "body", -8F, 5.79F, -1.3F,
            "upperPart", 0F, -7.5F, 0F,
            "head", -2.5F, -2.5F, 0F,
            "leftArm", 12.2616F, 9.8242F, -25.0612F,
            "leftForeArm", -12.0884F, 2.8002F, 18.5715F,
            "rightArm", 3.0667F, -8.1272F, 29.6295F,
            "rightForeArm", -19.6F, -4.5796F, -21.7089F,
            "leftLeg", 12.7151F, -7.1546F, -12.2229F,
            "leftLowerLeg", 12.5F, 0F, 0F,
            "rightLeg", 6.8105F, -11.2924F, 10.6414F,
            "rightLowerLeg", 20F, 0F, 0F,
    };

    /** The frames of the loop, in the order the clip plays them. */
    private static final Object[][] HITS = { FOLD_HIGH, KICK_HIGH, FOLD_LOW, KICK_LOW };
    /** The frames that walk the stand back into the idle stance, in order. */
    private static final Object[][] CLOSING_POSES = { CLOSING, SETTLING, LANDING };

    private OTWKickBarragePoses() {}

    /** How many frames the loop of the clip has: fold, high kick, fold, low kick. */
    public static int hits() {
        return HITS.length;
    }

    public static ModelPose<OTWEntity> hit(OTWModel model, int frame) {
        return pose(model, HITS[Math.floorMod(frame, HITS.length)]);
    }

    /** Index of the frames the leg is thrown out on, which are the ones that land the hits. */
    public static boolean isHitFrame(int frame) {
        return KickAfterimageTiming.isHitFrame(frame, HITS.length);
    }

    public static int closingFrames() {
        return CLOSING_POSES.length;
    }

    public static ModelPose<OTWEntity> closing(OTWModel model, int frame) {
        return pose(model, CLOSING_POSES[Math.min(frame, CLOSING_POSES.length - 1)]);
    }

    private static ModelPose<OTWEntity> pose(OTWModel model, Object[] angles) {
        RotationAngle[] rotations = new RotationAngle[angles.length / 4];
        for (int i = 0; i < rotations.length; i++) {
            ModelRenderer part = model.part((String) angles[i * 4]);
            rotations[i] = RotationAngle.fromDegrees(part,
                    (Float) angles[i * 4 + 1], (Float) angles[i * 4 + 2], (Float) angles[i * 4 + 3]);
        }
        // The clip's head angles are root relative, like the head group in the project, so
        // they are used as they are. The model only seats the head pivot on the neck point
        // at the end of every frame (OTWModel.seatHeadOnNeck); it does not add the body turn.
        return new ModelPose<OTWEntity>(rotations);
    }
}
