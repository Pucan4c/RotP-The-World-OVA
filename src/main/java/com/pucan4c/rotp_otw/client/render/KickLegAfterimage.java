package com.pucan4c.rotp_otw.client.render;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;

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
            OTWModel otwModel, MatrixStack matrixStack, IVertexBuilder buffer,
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

        try {
            anim.poseLoopAt(loopProgress, entity, yRotOffsetRad, xRotRad);
            for (ModelRenderer part : hidden) {
                if (part != null) {
                    part.visible = false;
                }
            }
            otwModel.renderToBuffer(matrixStack, buffer, packedLight, packedOverlay,
                    red, green, blue, alpha);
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
