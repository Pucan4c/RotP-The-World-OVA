package com.pucan4c.rotp_otw.client.render;

import java.util.Random;

import com.github.standobyte.jojo.client.render.entity.model.stand.HumanoidStandModel;
import com.github.standobyte.jojo.util.general.MathUtil;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector3d;

/** Renders one sampled pose of the right leg without changing the real stand pose. */
final class KickLegAfterimage {
    private KickLegAfterimage() {}

    /** Every part the clip poses. The pose of all of them is put back after the afterimage is drawn. */
    private static final String[] POSED_PARTS = {
            "body", "upperPart", "head",
            "leftArm", "leftForeArm", "rightArm", "rightForeArm",
            "leftLeg", "leftLowerLeg", "rightLeg", "rightLowerLeg"
    };

    /** Parts that are left out of the afterimage: only the right leg is drawn. */
    private static final String[] HIDDEN_PARTS = { "head", "torso", "leftArm", "rightArm", "leftLeg" };

    static void render(KickBarrageAnimation anim, float loopProgress, OTWEntity entity,
            OTWModel otwModel, MatrixStack matrixStack, IVertexBuilder buffer, long segment, int sampleIndex,
            float yRotOffsetRad, float xRotRad, int packedLight, int packedOverlay,
            float red, float green, float blue, float alpha) {
        ModelRenderer rightLeg = otwModel.part("rightLeg");
        if (rightLeg == null || !rightLeg.visible) {
            return;
        }

        ModelRenderer[] posed = new ModelRenderer[POSED_PARTS.length];
        float[] savedAngles = new float[POSED_PARTS.length * 3];
        for (int i = 0; i < POSED_PARTS.length; i++) {
            posed[i] = otwModel.part(POSED_PARTS[i]);
            if (posed[i] != null) {
                savedAngles[i * 3] = posed[i].xRot;
                savedAngles[i * 3 + 1] = posed[i].yRot;
                savedAngles[i * 3 + 2] = posed[i].zRot;
            }
        }
        ModelRenderer[] hidden = new ModelRenderer[HIDDEN_PARTS.length];
        boolean[] wasVisible = new boolean[HIDDEN_PARTS.length];
        for (int i = 0; i < HIDDEN_PARTS.length; i++) {
            hidden[i] = otwModel.part(HIDDEN_PARTS[i]);
            if (hidden[i] != null) {
                wasVisible[i] = hidden[i].visible;
            }
        }

        // The old leg barrage used ArmBarrageSwing's randomized offsets and z rotation.
        // Seed each ghost per kick so it stays in place throughout this extension.
        Random random = new Random(31L * entity.getId() + 131L * segment + 8191L * sampleIndex);
        double maxOffset = Math.max(0.0D, 1.0D - entity.getPrecision() / 40.0D);
        double up = (random.nextDouble() - 0.5D) * maxOffset;
        double side = -random.nextDouble() * maxOffset / 2.0D;
        double front = random.nextDouble() * 0.5D;
        float turn = maxOffset == 0.0D ? 0.0F
                : MathUtil.wrapRadians((float) (Math.PI / 2.0D - MathHelper.atan2(up, side)));
        float segmentPosition = loopProgress * OTWKickBarragePoses.hits();
        float extension = segmentPosition - (float) Math.floor(segmentPosition);
        Vector3d offset = new Vector3d(side, -up, front + extension * 0.5D).xRot(xRotRad);

        try {
            anim.poseLoopAt(loopProgress, entity, yRotOffsetRad, xRotRad);
            rightLeg.zRot += HumanoidStandModel.barrageHitEasing(extension * 0.5F) * turn;
            for (ModelRenderer part : hidden) {
                if (part != null) {
                    part.visible = false;
                }
            }
            matrixStack.pushPose();
            try {
                matrixStack.translate(offset.x, offset.y, -offset.z);
                otwModel.renderToBuffer(matrixStack, buffer, packedLight, packedOverlay,
                        red, green, blue, alpha * 0.75F);
            }
            finally {
                matrixStack.popPose();
            }
        }
        finally {
            for (int i = 0; i < hidden.length; i++) {
                if (hidden[i] != null) {
                    hidden[i].visible = wasVisible[i];
                }
            }
            for (int i = 0; i < posed.length; i++) {
                if (posed[i] != null) {
                    posed[i].xRot = savedAngles[i * 3];
                    posed[i].yRot = savedAngles[i * 3 + 1];
                    posed[i].zRot = savedAngles[i * 3 + 2];
                }
            }
        }
    }
}
