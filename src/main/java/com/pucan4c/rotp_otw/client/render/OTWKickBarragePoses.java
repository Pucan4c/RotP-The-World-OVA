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
 * stance. The head is listed with the turn it has in the clip relative to the chest: in the
 * game model the head is a part of its own, so the model puts that turn on top of the chest
 * to keep it welded to the shoulders.
 *
 * Values come from the clip like this: the file stores the whole stance mirrored against
 * the game model, so x and y are negated, and the clip also wraps the stance turn to
 * -360 degrees, which is brought back into -180..180 so the pose does not spin.
 */
public class OTWKickBarragePoses {
    /** The turn the head has in the clip relative to the chest, the model applies it there. */
    public static final float KICK_HEAD_X = 42.92F, KICK_HEAD_Y = 2.94F, KICK_HEAD_Z = -23.42F;
    public static final float RETRACT_HEAD_X = 40.74F, RETRACT_HEAD_Y = -0.44F, RETRACT_HEAD_Z = -20.4F;

    /** The leg is thrown out, this is the hit. */
    private static final Object[] KICK = {
            "body", -43F, -51.71F, 36.2F,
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
            "body", -43F, -51.71F, 36.2F,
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
