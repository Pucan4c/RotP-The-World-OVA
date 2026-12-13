package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

/**
 * The kick barrage poses, taken from the clip animated in Blockbench.
 *
 * The clip is the same barrage the game plays with the arms, only on the right leg: two
 * poses alternate at the rate of the hits and the recovery walks them back to the idle
 * stance.
 *
 * Values come from the clip like this: the file stores the whole stance mirrored against
 * the game model, so x and y are negated, and the clip also wraps the stance turn to
 * -360 degrees, which is brought back into -180..180 so the pose does not spin.
 *
 * The angles of the head are not the ones of the clip: the clip turns the head on its own,
 * and this model hangs it on the chest, so the turn the clip gives it is measured against
 * the chest instead of the ground. See OTWModel#hangHeadOnChest().
 */
public class OTWKickBarragePoses {
    /** The leg is thrown out, this is the hit. */
    private static final Object[] KICK = {
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, -2.5F, 25F,
            "head", -38.87019F, -10.00977F, 41.4191F,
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
            "body", -43F, -51.71F, 36.2F,
            "upperPart", 0F, 2.5F, 25F,
            "head", -44.41641F, -9.83158F, 39.53763F,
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
