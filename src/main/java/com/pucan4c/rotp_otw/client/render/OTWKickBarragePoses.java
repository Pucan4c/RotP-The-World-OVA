package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The kick barrage poses, taken from the clip animated in Blockbench.
 *
 * The clip is the same barrage the game plays with the arms, only on the right leg: two
 * poses alternate at the rate of the hits, and the recovery walks them back to the idle
 * stance. The clip also carries the stance the stand ends up in, which is turned around;
 * that turn is spent once, by the model itself, so the poses here do not repeat it.
 */
public class OTWKickBarragePoses {
    /** The leg is thrown out, this is the hit. */
    private static final Object[] KICK = {
            "body", -43F, 0F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "leftArm", -51.63F, 29.18F, -19.87F,
            "leftForeArm", -77.5F, 2.49F, 0.22F,
            "rightArm", 47.5F, 0F, 12.5F,
            "rightForeArm", -57.5F, 0F, 0F,
            "leftLeg", -44.45F, -14.49F, -15.54F,
            "leftLowerLeg", 95F, 0F, 0F,
            "rightLeg", -95F, 0F, 72.5F,
            "rightLowerLeg", 95F, 0F, 0F,
    };

    /** The leg is pulled back in between two hits. */
    private static final Object[] RETRACT = {
            "body", -43F, 0F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "leftArm", -41.63F, 29.18F, -22.37F,
            "leftForeArm", -77.5F, 2.49F, 0.22F,
            "rightArm", 42.5F, 0F, 12.5F,
            "rightForeArm", -67.5F, 0F, 0F,
            "leftLeg", -39.45F, -14.49F, -15.54F,
            "leftLowerLeg", 87.5F, 0F, 0F,
            "rightLeg", -47.5F, 0F, 85F,
            "rightLowerLeg", 22.5F, 0F, 0F,
    };

    private OTWKickBarragePoses() {}

    /** The hit. */
    public static ModelPose<OTWEntity> kick(OTWModel model) {
        return pose(model, KICK);
    }

    /** The leg pulled in before the next hit. */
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
