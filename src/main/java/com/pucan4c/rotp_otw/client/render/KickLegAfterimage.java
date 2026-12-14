package com.pucan4c.rotp_otw.client.render;

import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.pose.anim.barrage.AdditionalBarrageSwing;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.OTWEntity;

import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;

/**
 * One afterimage of the right leg during the kick barrage: a translucent copy of the leg at a
 * point of the kick it was left at. The copy stays where it was left and fades out, so the
 * leg that keeps swinging ahead of it reads as a trail.
 *
 * Afterimages are only left while the leg is being thrown out, and every one of them is gone
 * by the time that throw ends (its lifetime is the time that is left of the throw), so nothing
 * trails the leg while it folds back in.
 *
 * It rides on the swing list the barrage of the base mod uses for the fists, so it is updated
 * and drawn by the same code, right after the stand itself.
 */
@SuppressWarnings("deprecation")
public class KickLegAfterimage extends AdditionalBarrageSwing<OTWEntity, StandEntityModel<OTWEntity>> {

    /** How visible an afterimage is at the moment it is left, relative to the leg itself. */
    private static final float AFTERIMAGE_ALPHA = 0.6F;

    /** Every part the clip poses. The pose of all of them is put back after the afterimage is drawn. */
    private static final String[] POSED_PARTS = {
            "body", "upperPart", "head",
            "leftArm", "leftForeArm", "rightArm", "rightForeArm",
            "leftLeg", "leftLowerLeg", "rightLeg", "rightLowerLeg"
    };

    /** Parts that are left out of the afterimage: only the right leg is drawn. */
    private static final String[] HIDDEN_PARTS = { "head", "torso", "leftArm", "rightArm", "leftLeg" };

    private final KickBarrageAnimation anim;
    /** Where in the loop of the clip the leg was when the afterimage was left. */
    private final float loopProgress;

    /**
     * @param loopProgress where in the loop of the clip the afterimage shows the leg
     * @param lifetimeTicks how long the afterimage lasts, in ticks
     */
    public KickLegAfterimage(KickBarrageAnimation anim, float loopProgress, float lifetimeTicks) {
        super(null, 0.0F, Math.max(lifetimeTicks, 0.3F));
        this.anim = anim;
        this.loopProgress = loopProgress;
    }

    /** The afterimage ages in real ticks, the base class slows it down for the fists. */
    @Override
    public void addDelta(float delta) {
        ticks += delta;
    }

    @Override
    public boolean removeSwing() {
        return ticks >= ticksMax;
    }

    @Override
    public void poseAndRender(OTWEntity entity, StandEntityModel<OTWEntity> model, MatrixStack matrixStack,
            IVertexBuilder buffer, float yRotOffsetRad, float xRotRad, int packedLight, int packedOverlay,
            float red, float green, float blue, float alpha) {
        if (!(model instanceof OTWModel)) {
            return;
        }
        float fade = 1.0F - MathHelper.clamp(ticks / ticksMax, 0.0F, 1.0F);
        if (fade <= 0.0F) {
            return;
        }
        OTWModel otwModel = (OTWModel) model;
        ModelRenderer rightLeg = otwModel.part("rightLeg");
        if (rightLeg == null || !rightLeg.visible) {
            // The legs are missing or the stand is in the arms only mode: there is no leg to trail.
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
                    red, green, blue, alpha * AFTERIMAGE_ALPHA * fade);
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
