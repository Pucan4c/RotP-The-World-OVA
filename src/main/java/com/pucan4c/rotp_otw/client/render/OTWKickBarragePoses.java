package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The kick barrage poses, taken from the clip animated in Blockbench.
 *
 * The clip turns the stand a full circle while it kicks, and that turn is stored in the
 * body y angle of every frame. A full circle ends where it started, so the turn is played
 * by the model as one continuous spin and the poses here keep only the lean and the legs -
 * otherwise the same turn would be played twice and the model would jump backwards.
 */
public class OTWKickBarragePoses {
    private static final Object[] WINDUP = {
            "body", 10.34527F, 0F, -2.66399F,
            "upperPart", 0F, -10F, 0F,
            "leftArm", -12.26163F, 9.8242F, -25.06122F,
            "leftForeArm", 12.08836F, 2.80018F, 18.57154F,
            "rightArm", -3.06669F, -8.12721F, 29.62946F,
            "rightForeArm", 34.60001F, -4.57955F, -21.70887F,
            "leftLeg", -12.71513F, -7.15456F, -12.22291F,
            "leftLowerLeg", -12.5F, 0F, 0F,
            "rightLeg", -6.8105F, -11.29238F, 10.64142F,
            "rightLowerLeg", -20F, 0F, 0F,
    };

    private static final Object[] CHAMBER = {
            "body", 0F, 0F, 0F,
            "upperPart", 0F, 0F, 0F,
            "leftArm", -12.26163F, 9.8242F, -25.06122F,
            "leftForeArm", 12.08836F, 2.80018F, 18.57154F,
            "rightArm", -3.06669F, -8.12721F, 29.62946F,
            "rightForeArm", 34.60001F, -4.57955F, -21.70887F,
            "leftLeg", 0F, 0F, 0F,
            "leftLowerLeg", -26.03F, 0F, 0F,
            "rightLeg", 10F, 0F, 20F,
            "rightLowerLeg", -50F, 0F, 0F,
    };

    private static final Object[] KICK = {
            "body", 43.00306F, 0F, 36.20399F,
            "upperPart", 0F, 2.5F, 25F,
            "leftArm", -12.26163F, 9.8242F, -25.06122F,
            "leftForeArm", 12.08836F, 2.80018F, 18.57154F,
            "rightArm", -3.06669F, -8.12721F, 29.62946F,
            "rightForeArm", 34.60001F, -4.57955F, -21.70887F,
            "leftLeg", -15.55245F, -14.49162F, -30.54428F,
            "leftLowerLeg", -27.06F, 0F, 0F,
            "rightLeg", 30F, 0F, 80F,
            "rightLowerLeg", 0F, 0F, 0F,
    };

    private static final Object[] RETRACT = {
            "body", 43.00306F, 0F, 36.20399F,
            "upperPart", 0F, -2.5F, 25F,
            "leftArm", -12.26163F, 9.8242F, -25.06122F,
            "leftForeArm", 12.08836F, 2.80018F, 18.57154F,
            "rightArm", -3.06669F, -8.12721F, 29.62946F,
            "rightForeArm", 34.60001F, -4.57955F, -21.70887F,
            "leftLeg", 44.45F, -14.49F, -15.54F,
            "leftLowerLeg", -95F, 0F, 0F,
            "rightLeg", 47.5F, 0F, 85F,
            "rightLowerLeg", -22.5F, 0F, 0F,
    };

    private OTWKickBarragePoses() {}

    /** Windup, the leg pulls up before the turn. */
    public static ModelPose<OTWEntity> windup(OTWModel model) {
        return pose(model, WINDUP);
    }

    /** Mid turn, the kicking leg is against the body. */
    public static ModelPose<OTWEntity> chamber(OTWModel model) {
        return pose(model, CHAMBER);
    }

    /** The hit, the right leg is thrown out. */
    public static ModelPose<OTWEntity> kick(OTWModel model) {
        return pose(model, KICK);
    }

    /** Between two hits, the leg comes back in. */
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
