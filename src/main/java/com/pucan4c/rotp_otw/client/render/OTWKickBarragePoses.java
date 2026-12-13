package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The kick barrage poses, taken from the clip animated in Blockbench.
 *
 * The clip runs in four steps and the poses follow it in the same order:
 * a full turn on the spot, one kick right after the turn, a short hold, then the looped
 * right leg barrage, and finally the return to the idle stance.
 *
 * The turn itself is stored in the body y angle of every frame; a whole circle ends where
 * it started, so the turn is played by the model as one continuous spin and the poses keep
 * only the lean and the limbs.
 */
public class OTWKickBarragePoses {
    /** Mid turn: the kicking leg is lifted and cocked. */
    private static final Object[] SPIN = {
            "body", 0F, 0F, 0F,
            "upperPart", 0F, 0F, 0F,
            "leftArm", 0F, 0F, -45F,
            "leftForeArm", 0F, 0F, 22.5F,
            "rightArm", 25.28F, 17.5F, -17.5F,
            "rightForeArm", 0F, 0F, -35F,
            "leftLeg", 0F, 0F, 0F,
            "leftLowerLeg", -35.29F, 0F, 0F,
            "rightLeg", 15F, 0F, 60F,
            "rightLowerLeg", -25F, 0F, 0F,
    };

    /** The turn is done, the stand lands into the kick. */
    private static final Object[] SPIN_END = {
            "body", 43.00306F, 0F, 36.20399F,
            "upperPart", 0F, 2.5F, 25F,
            "leftArm", 51.6292F, 34.1849F, -19.8669F,
            "leftForeArm", 84.9953F, 2.4905F, 0.218F,
            "rightArm", -37.5F, 0F, 0F,
            "rightForeArm", 45F, 0F, 0F,
            "leftLeg", -15.55245F, -14.49162F, -30.54428F,
            "leftLowerLeg", -27.06F, 0F, 0F,
            "rightLeg", 30F, 0F, 80F,
            "rightLowerLeg", 0F, 0F, 0F,
    };

    /** The kick after the turn, the right leg is thrown out. */
    private static final Object[] KICK = {
            "body", 43F, 0F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "leftArm", 51.63F, 29.18F, -19.87F,
            "leftForeArm", 77.5F, 2.49F, 0.22F,
            "rightArm", -47.5F, 0F, 12.5F,
            "rightForeArm", 57.5F, 0F, 0F,
            "leftLeg", 44.45F, -14.49F, -15.54F,
            "leftLowerLeg", -95F, 0F, 0F,
            "rightLeg", 95F, 0F, 72.5F,
            "rightLowerLeg", -95F, 0F, 0F,
    };

    /** Between two barrage hits, the leg comes back in. */
    private static final Object[] RETRACT = {
            "body", 43F, 0F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "leftArm", 41.63F, 29.18F, -22.37F,
            "leftForeArm", 77.5F, 2.49F, 0.22F,
            "rightArm", -42.5F, 0F, 12.5F,
            "rightForeArm", 67.5F, 0F, 0F,
            "leftLeg", 39.45F, -14.49F, -15.54F,
            "leftLowerLeg", -87.5F, 0F, 0F,
            "rightLeg", 47.5F, 0F, 85F,
            "rightLowerLeg", -22.5F, 0F, 0F,
    };

    private OTWKickBarragePoses() {}

    /** Start of the turn, the leg is already pulled up. */
    public static ModelPose<OTWEntity> windup(OTWModel model) {
        return pose(model, SPIN);
    }

    /** The turn is over and the stand is planted for the kick. */
    public static ModelPose<OTWEntity> spinEnd(OTWModel model) {
        return pose(model, SPIN_END);
    }

    /** The kick right after the turn. */
    public static ModelPose<OTWEntity> kick(OTWModel model) {
        return pose(model, KICK);
    }

    /** The leg pulled in between two barrage hits. */
    public static ModelPose<OTWEntity> retract(OTWModel model) {
        return pose(model, RETRACT);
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
