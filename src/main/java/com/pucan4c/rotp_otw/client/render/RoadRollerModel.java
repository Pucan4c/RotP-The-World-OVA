package com.pucan4c.rotp_otw.client.render;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.FuelTruckEntity;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.model.ModelRenderer;

// Generated from models/Peterbilt379Simple.bbmodel with models/export_truck.py.
// Keep the original class name for the addon's entity and item renderers.
public class RoadRollerModel extends EntityModel<FuelTruckEntity> {
    private static final float SCALE = 0.9F;
    private final ModelRenderer truck;

    public RoadRollerModel() {
        this(-18.0F);
    }

    protected RoadRollerModel(float pivotY) {
        texWidth = 256;
        texHeight = 256;
        truck = new ModelRenderer(this);
        truck.setPos(0.0F, pivotY, 0.0F);

        ModelRenderer chassis = part(truck, 0.0F, 8.0F, 0.0F);
        chassis.texOffs(108, 0).addBox(-7.0F, -2.0F, -47.0F, 14.0F, 6.0F, 48.0F, 0.0F, false);
        chassis.texOffs(108, 0).addBox(-7.0F, -2.0F, 1.0F, 14.0F, 6.0F, 48.0F, 0.0F, false);

        ModelRenderer axle1 = part(chassis, 0.0F, 4.0F, -40.0F);
        axle1.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle1.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle1r45 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r45.xRot = -0.785398F;
        axle1r45.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle1r45.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle1r90 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r90.xRot = -1.570796F;
        axle1r90.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle1r90.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle1r135 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r135.xRot = -2.356194F;
        axle1r135.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle1r135.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);

        ModelRenderer axle2 = part(chassis, 0.0F, 4.0F, -5.0F);
        axle2.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle2.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle2r45 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r45.xRot = -0.785398F;
        axle2r45.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle2r45.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle2r90 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r90.xRot = -1.570796F;
        axle2r90.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle2r90.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle2r135 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r135.xRot = -2.356194F;
        axle2r135.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle2r135.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);

        ModelRenderer axle3 = part(chassis, 0.0F, 4.0F, 25.0F);
        axle3.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle3.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle3r45 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r45.xRot = -0.785398F;
        axle3r45.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle3r45.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle3r90 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r90.xRot = -1.570796F;
        axle3r90.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle3r90.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle3r135 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r135.xRot = -2.356194F;
        axle3r135.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle3r135.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);

        ModelRenderer axle4 = part(chassis, 0.0F, 4.0F, 39.0F);
        axle4.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle4.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle4r45 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r45.xRot = -0.785398F;
        axle4r45.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle4r45.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle4r90 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r90.xRot = -1.570796F;
        axle4r90.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle4r90.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle4r135 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r135.xRot = -2.356194F;
        axle4r135.texOffs(31, 27).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle4r135.texOffs(31, 27).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);

        ModelRenderer tractor = part(truck, 0.0F, 6.0F, -26.0F);
        tractor.texOffs(0, 0).addBox(-7.0F, -11.0F, -22.0F, 14.0F, 11.0F, 16.0F, 0.0F, false);
        tractor.texOffs(108, 21).addBox(-7.0F, -11.0F, -23.5F, 14.0F, 14.0F, 2.0F, 0.07F, false);
        tractor.texOffs(184, 0).addBox(-14.0F, 3.0F, -24.85F, 28.0F, 5.0F, 4.0F, 0.0F, false);
        tractor.texOffs(0, 140).addBox(-12.0F, -20.0F, -6.0F, 24.0F, 21.0F, 16.0F, 0.0F, false);
        tractor.texOffs(108, 99).addBox(-13.0F, -22.0F, -9.0F, 26.0F, 2.0F, 20.0F, 0.0F, false);
        tractor.texOffs(0, 27).addBox(7.0F, -5.0F, -23.0F, 7.0F, 5.0F, 17.0F, 0.0F, false);
        tractor.texOffs(108, 0).addBox(7.0F, 0.5F, -5.5F, 6.0F, 6.0F, 15.0F, 0.0F, false);
        tractor.texOffs(184, 9).addBox(8.5F, -25.0F, 10.0F, 3.0F, 26.0F, 3.0F, 0.0F, false);
        tractor.texOffs(0, 0).addBox(11.9F, -17.5F, -5.0F, 3.0F, 5.0F, 2.0F, 0.0F, false);
        tractor.texOffs(0, 27).addBox(-14.0F, -5.0F, -23.0F, 7.0F, 5.0F, 17.0F, 0.0F, false);
        tractor.texOffs(108, 0).addBox(-13.0F, 0.5F, -5.5F, 6.0F, 6.0F, 15.0F, 0.0F, false);
        tractor.texOffs(184, 9).addBox(-11.5F, -25.0F, 10.0F, 3.0F, 26.0F, 3.0F, 0.0F, false);
        tractor.texOffs(0, 0).addBox(-14.9F, -17.5F, -5.0F, 3.0F, 5.0F, 2.0F, 0.0F, false);

        ModelRenderer trailer = part(truck, 0.0F, 6.0F, 0.0F);

        ModelRenderer tank = part(trailer, 0.0F, -12.0F, 19.0F);
        tank.texOffs(0, 70).addBox(-12.0F, -5.0F, -30.0F, 24.0F, 10.0F, 60.0F, 0.0F, false);

        ModelRenderer tank45 = part(tank, 0.0F, 0.0F, 0.0F);
        tank45.zRot = 0.785398F;
        tank45.texOffs(0, 0).addBox(-12.0F, -5.0F, -30.0F, 24.0F, 10.0F, 60.0F, -0.038F, false);

        ModelRenderer tank90 = part(tank, 0.0F, 0.0F, 0.0F);
        tank90.zRot = 1.570796F;
        tank90.texOffs(0, 0).addBox(-12.0F, -5.0F, -30.0F, 24.0F, 10.0F, 60.0F, -0.076F, false);

        ModelRenderer tank135 = part(tank, 0.0F, 0.0F, 0.0F);
        tank135.zRot = 2.356194F;
        tank135.texOffs(0, 0).addBox(-12.0F, -5.0F, -30.0F, 24.0F, 10.0F, 60.0F, -0.114F, false);
        trailer.texOffs(124, 54).addBox(-3.0F, -24.8F, -3.0F, 6.0F, 1.0F, 44.0F, 0.0F, false);
        trailer.texOffs(0, 49).addBox(-13.0F, 1.0F, 46.5F, 26.0F, 6.0F, 3.0F, 0.0F, false);
    }

    private ModelRenderer part(ModelRenderer parent, float x, float y, float z) {
        ModelRenderer child = new ModelRenderer(this);
        child.setPos(x, y, z);
        parent.addChild(child);
        return child;
    }

    @Override
    public void setupAnim(FuelTruckEntity entity, float limbSwing, float limbSwingAmount,
            float ticks, float yaw, float pitch) {
        truck.yRot = (float) Math.toRadians(yaw);
        truck.xRot = (float) Math.toRadians(pitch);
    }

    @Override
    public void renderToBuffer(MatrixStack stack, IVertexBuilder buffer, int light, int overlay,
            float red, float green, float blue, float alpha) {
        stack.pushPose();
        stack.scale(SCALE, SCALE, SCALE);
        truck.render(stack, buffer, light, overlay, red, green, blue, alpha);
        stack.popPose();
    }
}
