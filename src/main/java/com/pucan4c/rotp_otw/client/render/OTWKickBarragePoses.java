package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The kick barrage poses, taken from the clip animated in Blockbench.
 *
 * The clip is not a two sided loop: every hit folds the leg in first and then throws it out
 * either higher or lower than the last one, and the arms move differently depending on which
 * of the two it is. The frames are listed here in the order the clip plays them, so the leg
 * keeps alternating and the arms keep changing with it.
 *
 * Values come from the clip like this: the file stores the whole stance mirrored against the
 * game model, so x and y are negated, and the clip also wraps the stance turn to -360
 * degrees, which is brought back into -180..180 so the pose does not spin.
 */
public class OTWKickBarragePoses {
    /** Folded in, before the kick that goes out high. */
    private static final Object[] FOLD_HIGH = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "head", -40.56F, -11.88F, 66.74F,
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
            "upperPart", 0F, -2.5F, 25F,
            "head", -40.56F, -11.88F, 66.74F,
            "leftArm", -41.63F, 29.18F, -22.37F,
            "leftForeArm", -77.5F, 2.49F, 0.22F,
            "rightArm", 42.5F, 0F, 12.5F,
            "rightForeArm", -67.5F, 0F, 0F,
            "leftLeg", -39.45F, -14.49F, -15.54F,
            "leftLowerLeg", 87.5F, 0F, 0F,
            "rightLeg", -47.5F, 0F, 85F,
            "rightLowerLeg", 22.5F, 0F, 0F,
    };

    /** Folded in, before the kick that goes out low. The arms are pulled in a bit more. */
    private static final Object[] FOLD_LOW = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "head", -40.56F, -11.88F, 66.74F,
            "leftArm", -39.13F, 29.18F, -22.37F,
            "leftForeArm", -82.5F, 2.49F, 0.22F,
            "rightArm", 42.5F, 0F, 12.5F,
            "rightForeArm", -60F, 0F, 0F,
            "leftLeg", -44.45F, -14.49F, -15.54F,
            "leftLowerLeg", 95F, 0F, 0F,
            "rightLeg", -95F, 0F, 72.5F,
            "rightLowerLeg", 95F, 0F, 0F,
    };

    /** The kick that goes out lower, the leg folded down at the knee. Same arms as the fold. */
    private static final Object[] KICK_LOW = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "head", -40.56F, -11.88F, 66.74F,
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

    /** The last frame of the clip, which is the idle stance, so nothing snaps at the end. */
    private static final Object[] LANDING = {
            "body", -8F, -5.79F, -1.3F,
            "upperPart", 0F, -7.5F, 0F,
            "head", -2.5F, -2.5F, 0F,
            "leftArm", 12.26F, 9.82F, -25.06F,
            "leftForeArm", -12.09F, 2.8F, 18.57F,
            "rightArm", 3.07F, -8.13F, 29.63F,
            "rightForeArm", -19.6F, -4.58F, -21.71F,
            "leftLeg", 12.72F, -7.15F, -12.22F,
            "leftLowerLeg", 12.5F, 0F, 0F,
            "rightLeg", 6.81F, -11.29F, 10.64F,
            "rightLowerLeg", 20F, 0F, 0F,
    };

    /** The frames of the loop, in the order the clip plays them. */
    private static final Object[][] HITS = { FOLD_HIGH, KICK_HIGH, FOLD_LOW, KICK_LOW };
    /** The frames that walk the stand back to the idle stance, in order. */
    private static final Object[][] CLOSING_POSES = { CLOSING, SETTLING, LANDING };

    private OTWKickBarragePoses() {}

    /** How many frames the loop of the clip has: fold, kick, fold, kick. */
    public static int hits() {
        return HITS.length;
    }

    public static ModelPose<OTWEntity> hit(OTWModel model, int frame) {
        return pose(model, HITS[Math.floorMod(frame, HITS.length)]);
    }

    public static int closingFrames() {
        return CLOSING_POSES.length;
    }

    public static ModelPose<OTWEntity> closing(OTWModel model, int frame) {
        return pose(model, CLOSING_POSES[Math.min(frame, CLOSING_POSES.length - 1)]);
    }

    /** Kept for the first frame, so the barrage starts where the clip starts. */
    public static ModelPose<OTWEntity> kick(OTWModel model) {
        return pose(model, FOLD_HIGH);
    }

    private static ModelPose<OTWEntity> pose(OTWModel model, Object[] angles) {
        RotationAngle[] rotations = new RotationAngle[angles.length / 4];
        for (int i = 0; i < rotations.length; i++) {
            ModelRenderer part = model.part((String) angles[i * 4]);
            rotations[i] = RotationAngle.fromDegrees(part,
                    (Float) angles[i * 4 + 1], (Float) angles[i * 4 + 2], (Float) angles[i * 4 + 3]);
        }
        return new ModelPose<OTWEntity>(rotations);
    }
}
