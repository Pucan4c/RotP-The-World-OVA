package com.pucan4c.rotp_otw.client.render;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.FuelTruckEntity;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.model.ModelRenderer;

// Generated from models/Peterbilt379.bbmodel with models/export_truck.py.
// Keep the original class name for the addon's entity and item renderers.
public class RoadRollerModel extends EntityModel<FuelTruckEntity> {
    private static final float SCALE = 0.7F;
    private final ModelRenderer truck;

    public RoadRollerModel() {
        this(-22.0F);
    }

    protected RoadRollerModel(float pivotY) {
        texWidth = 512;
        texHeight = 512;
        truck = new ModelRenderer(this);
        truck.setPos(0.0F, pivotY, 0.0F);

        ModelRenderer tractor = part(truck, 0.0F, 12.0F, -35.0F);

        ModelRenderer frame = part(tractor, 0.0F, 1.0F, 0.0F);
        frame.texOffs(1, 103).addBox(4.5F, -3.5F, -42.0F, 3.0F, 5.0F, 90.0F, 0.0F, false);
        frame.texOffs(189, 103).addBox(4.5F, 1.0F, -40.5F, 3.0F, 1.0F, 87.0F, 0.045F, false);
        frame.texOffs(1, 103).addBox(-7.5F, -3.5F, -42.0F, 3.0F, 5.0F, 90.0F, 0.0F, false);
        frame.texOffs(189, 103).addBox(-7.5F, 1.0F, -40.5F, 3.0F, 1.0F, 87.0F, 0.045F, false);
        frame.texOffs(189, 401).addBox(-14.5F, -4.0F, -41.5F, 29.0F, 6.0F, 5.0F, -0.06F, false);
        frame.texOffs(275, 283).addBox(-7.5F, -9.5F, -38.5F, 15.0F, 9.0F, 23.0F, -0.082F, false);
        frame.texOffs(243, 350).addBox(-5.0F, -3.5F, -16.0F, 10.0F, 7.0F, 18.0F, -0.05F, false);
        frame.texOffs(275, 317).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 28.0F, 0.0F, false);
        frame.texOffs(395, 413).addBox(-8.0F, -3.5F, 46.5F, 16.0F, 5.0F, 3.0F, 0.07F, false);
        frame.texOffs(365, 278).addBox(-6.5F, -5.0F, 4.0F, 13.0F, 2.0F, 42.0F, -0.055F, false);
        frame.texOffs(99, 400).addBox(-6.5F, -6.0F, 30.0F, 13.0F, 2.0F, 10.0F, 0.0F, false);

        ModelRenderer axle1 = part(frame, 0.0F, 2.0F, -29.0F);
        axle1.texOffs(197, 423).addBox(-13.5F, -1.5F, -1.5F, 27.0F, 3.0F, 3.0F, 0.0F, false);
        axle1.texOffs(1, 400).addBox(-3.5F, -3.0F, -3.0F, 7.0F, 6.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel1 = part(axle1, 13.0F, 0.0F, 0.0F);
        rightWheel1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel1Roll1 = part(rightWheel1, 0.0F, 0.0F, 0.0F);
        rightWheel1Roll1.xRot = -0.785398F;
        rightWheel1Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer rightWheel1Roll2 = part(rightWheel1, 0.0F, 0.0F, 0.0F);
        rightWheel1Roll2.xRot = -1.570796F;
        rightWheel1Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer rightWheel1Roll3 = part(rightWheel1, 0.0F, 0.0F, 0.0F);
        rightWheel1Roll3.xRot = -2.356194F;
        rightWheel1Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel1.texOffs(485, 375).addBox(2.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        rightWheel1.texOffs(167, 424).addBox(2.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer leftWheel1 = part(axle1, -13.0F, 0.0F, 0.0F);
        leftWheel1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer leftWheel1Roll1 = part(leftWheel1, 0.0F, 0.0F, 0.0F);
        leftWheel1Roll1.xRot = -0.785398F;
        leftWheel1Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer leftWheel1Roll2 = part(leftWheel1, 0.0F, 0.0F, 0.0F);
        leftWheel1Roll2.xRot = -1.570796F;
        leftWheel1Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer leftWheel1Roll3 = part(leftWheel1, 0.0F, 0.0F, 0.0F);
        leftWheel1Roll3.xRot = -2.356194F;
        leftWheel1Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel1.texOffs(485, 375).addBox(-3.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        leftWheel1.texOffs(167, 424).addBox(-4.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer axle2 = part(frame, 0.0F, 2.0F, 27.0F);
        axle2.texOffs(197, 423).addBox(-13.5F, -1.5F, -1.5F, 27.0F, 3.0F, 3.0F, 0.0F, false);
        axle2.texOffs(1, 400).addBox(-3.5F, -3.0F, -3.0F, 7.0F, 6.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel2 = part(axle2, 13.0F, 0.0F, 0.0F);
        rightWheel2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        rightWheel2.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel2Roll1 = part(rightWheel2, 0.0F, 0.0F, 0.0F);
        rightWheel2Roll1.xRot = -0.785398F;
        rightWheel2Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        rightWheel2Roll1.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer rightWheel2Roll2 = part(rightWheel2, 0.0F, 0.0F, 0.0F);
        rightWheel2Roll2.xRot = -1.570796F;
        rightWheel2Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        rightWheel2Roll2.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer rightWheel2Roll3 = part(rightWheel2, 0.0F, 0.0F, 0.0F);
        rightWheel2Roll3.xRot = -2.356194F;
        rightWheel2Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel2Roll3.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel2.texOffs(485, 375).addBox(2.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        rightWheel2.texOffs(167, 424).addBox(2.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer leftWheel2 = part(axle2, -13.0F, 0.0F, 0.0F);
        leftWheel2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        leftWheel2.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer leftWheel2Roll1 = part(leftWheel2, 0.0F, 0.0F, 0.0F);
        leftWheel2Roll1.xRot = -0.785398F;
        leftWheel2Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        leftWheel2Roll1.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer leftWheel2Roll2 = part(leftWheel2, 0.0F, 0.0F, 0.0F);
        leftWheel2Roll2.xRot = -1.570796F;
        leftWheel2Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        leftWheel2Roll2.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer leftWheel2Roll3 = part(leftWheel2, 0.0F, 0.0F, 0.0F);
        leftWheel2Roll3.xRot = -2.356194F;
        leftWheel2Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel2Roll3.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel2.texOffs(485, 375).addBox(-3.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        leftWheel2.texOffs(167, 424).addBox(-4.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer axle3 = part(frame, 0.0F, 2.0F, 43.0F);
        axle3.texOffs(197, 423).addBox(-13.5F, -1.5F, -1.5F, 27.0F, 3.0F, 3.0F, 0.0F, false);
        axle3.texOffs(1, 400).addBox(-3.5F, -3.0F, -3.0F, 7.0F, 6.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel3 = part(axle3, 13.0F, 0.0F, 0.0F);
        rightWheel3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        rightWheel3.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel3Roll1 = part(rightWheel3, 0.0F, 0.0F, 0.0F);
        rightWheel3Roll1.xRot = -0.785398F;
        rightWheel3Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        rightWheel3Roll1.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer rightWheel3Roll2 = part(rightWheel3, 0.0F, 0.0F, 0.0F);
        rightWheel3Roll2.xRot = -1.570796F;
        rightWheel3Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        rightWheel3Roll2.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer rightWheel3Roll3 = part(rightWheel3, 0.0F, 0.0F, 0.0F);
        rightWheel3Roll3.xRot = -2.356194F;
        rightWheel3Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel3Roll3.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel3.texOffs(485, 375).addBox(2.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        rightWheel3.texOffs(167, 424).addBox(2.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);
        axle3.texOffs(473, 395).addBox(6.75F, -7.0F, 7.5F, 10.0F, 12.0F, 1.0F, 0.0F, false);
        axle3.texOffs(317, 431).addBox(6.25F, -8.0F, 7.5F, 11.0F, 2.0F, 1.0F, 0.04F, false);

        ModelRenderer leftWheel3 = part(axle3, -13.0F, 0.0F, 0.0F);
        leftWheel3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        leftWheel3.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer leftWheel3Roll1 = part(leftWheel3, 0.0F, 0.0F, 0.0F);
        leftWheel3Roll1.xRot = -0.785398F;
        leftWheel3Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        leftWheel3Roll1.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer leftWheel3Roll2 = part(leftWheel3, 0.0F, 0.0F, 0.0F);
        leftWheel3Roll2.xRot = -1.570796F;
        leftWheel3Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        leftWheel3Roll2.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer leftWheel3Roll3 = part(leftWheel3, 0.0F, 0.0F, 0.0F);
        leftWheel3Roll3.xRot = -2.356194F;
        leftWheel3Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel3Roll3.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel3.texOffs(485, 375).addBox(-3.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        leftWheel3.texOffs(167, 424).addBox(-4.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);
        axle3.texOffs(473, 395).addBox(-16.75F, -7.0F, 7.5F, 10.0F, 12.0F, 1.0F, 0.0F, false);
        axle3.texOffs(317, 431).addBox(-17.25F, -8.0F, 7.5F, 11.0F, 2.0F, 1.0F, 0.04F, false);

        ModelRenderer bonnet = part(tractor, 0.0F, -6.0F, -18.0F);
        bonnet.texOffs(187, 283).addBox(-8.5F, -9.0F, -23.0F, 17.0F, 13.0F, 26.0F, 0.0F, false);
        bonnet.texOffs(339, 324).addBox(-8.5F, -10.0F, -22.0F, 17.0F, 1.0F, 25.0F, 0.0F, false);
        bonnet.texOffs(1, 325).addBox(-0.5F, -10.6F, -22.5F, 1.0F, 1.0F, 25.0F, -0.23F, false);
        bonnet.texOffs(309, 431).addBox(-0.5F, -11.9F, -22.0F, 1.0F, 2.0F, 2.0F, -0.18F, false);
        bonnet.texOffs(503, 428).addBox(-0.5F, -12.3F, -23.2F, 1.0F, 1.0F, 3.0F, -0.17F, false);
        bonnet.texOffs(373, 402).addBox(8.1F, -5.0F, -5.5F, 1.0F, 4.0F, 6.0F, 0.0F, false);
        bonnet.texOffs(155, 424).addBox(8.06F, -7.5F, -20.0F, 1.0F, 2.0F, 4.0F, 0.0F, false);
        bonnet.texOffs(373, 402).addBox(-9.1F, -5.0F, -5.5F, 1.0F, 4.0F, 6.0F, 0.0F, false);
        bonnet.texOffs(155, 424).addBox(-9.06F, -7.5F, -20.0F, 1.0F, 2.0F, 4.0F, 0.0F, false);

        ModelRenderer radiator = part(tractor, 0.0F, -5.0F, -40.0F);
        radiator.texOffs(351, 378).addBox(-9.0F, -11.0F, -2.5F, 18.0F, 19.0F, 3.0F, 0.05F, false);
        radiator.texOffs(439, 378).addBox(-7.5F, -9.5F, -3.05F, 15.0F, 16.0F, 1.0F, 0.0F, false);
        radiator.texOffs(507, 333).addBox(-0.5F, -9.5F, -3.68F, 1.0F, 16.0F, 1.0F, -0.23F, false);
        radiator.texOffs(355, 431).addBox(-2.0F, -10.5F, -3.84F, 4.0F, 2.0F, 1.0F, -0.08F, false);
        radiator.texOffs(259, 412).addBox(-18.0F, 6.0F, -5.0F, 36.0F, 6.0F, 4.0F, 0.0F, false);
        radiator.texOffs(55, 424).addBox(-6.5F, 6.5F, -5.62F, 13.0F, 5.0F, 1.0F, -0.04F, false);
        radiator.texOffs(203, 431).addBox(-17.5F, 11.5F, -4.5F, 35.0F, 1.0F, 3.0F, -0.1F, false);

        ModelRenderer cab = part(tractor, 0.0F, -4.0F, -5.0F);

        ModelRenderer roof = part(cab, 0.0F, -25.0F, 0.0F);
        roof.texOffs(351, 352).addBox(-14.0F, -0.5F, -10.5F, 28.0F, 2.0F, 22.0F, 0.0F, false);
        roof.texOffs(101, 357).addBox(-13.5F, -2.0F, -10.0F, 27.0F, 2.0F, 21.0F, 0.0F, false);

        ModelRenderer visor = part(roof, 0.0F, 1.0F, -10.0F);
        visor.xRot = 0.20944F;
        visor.texOffs(435, 422).addBox(-14.0F, -1.0F, -4.5F, 28.0F, 2.0F, 5.0F, -0.05F, false);
        visor.texOffs(375, 431).addBox(-14.0F, 0.1F, -4.9F, 28.0F, 1.0F, 1.0F, -0.14F, false);
        roof.texOffs(297, 424).addBox(9.5F, -2.75F, -10.0F, 3.0F, 1.0F, 4.0F, -0.08F, false);
        roof.texOffs(313, 424).addBox(10.0F, -3.9F, -10.5F, 2.0F, 2.0F, 3.0F, -0.16F, false);
        roof.texOffs(297, 424).addBox(4.0F, -2.75F, -10.0F, 3.0F, 1.0F, 4.0F, -0.08F, false);
        roof.texOffs(313, 424).addBox(4.5F, -3.9F, -10.5F, 2.0F, 2.0F, 3.0F, -0.16F, false);
        roof.texOffs(297, 424).addBox(-1.5F, -2.75F, -10.0F, 3.0F, 1.0F, 4.0F, -0.08F, false);
        roof.texOffs(313, 424).addBox(-1.0F, -3.9F, -10.5F, 2.0F, 2.0F, 3.0F, -0.16F, false);
        roof.texOffs(297, 424).addBox(-7.0F, -2.75F, -10.0F, 3.0F, 1.0F, 4.0F, -0.08F, false);
        roof.texOffs(313, 424).addBox(-6.5F, -3.9F, -10.5F, 2.0F, 2.0F, 3.0F, -0.16F, false);
        roof.texOffs(297, 424).addBox(-12.5F, -2.75F, -10.0F, 3.0F, 1.0F, 4.0F, -0.08F, false);
        roof.texOffs(313, 424).addBox(-12.0F, -3.9F, -10.5F, 2.0F, 2.0F, 3.0F, -0.16F, false);
        roof.texOffs(191, 431).addBox(9.0F, -3.6F, -1.5F, 2.0F, 2.0F, 3.0F, -0.12F, false);
        roof.texOffs(395, 400).addBox(9.0F, -4.4F, -4.5F, 2.0F, 2.0F, 9.0F, -0.17F, false);
        roof.texOffs(325, 424).addBox(8.5F, -4.9F, -5.0F, 3.0F, 3.0F, 2.0F, -0.08F, false);
        roof.texOffs(367, 431).addBox(9.0F, -4.4F, -5.5F, 2.0F, 2.0F, 1.0F, -0.19F, false);
        roof.texOffs(191, 431).addBox(-11.0F, -3.6F, -1.5F, 2.0F, 2.0F, 3.0F, -0.12F, false);
        roof.texOffs(395, 400).addBox(-11.0F, -4.4F, -4.5F, 2.0F, 2.0F, 9.0F, -0.17F, false);
        roof.texOffs(325, 424).addBox(-11.5F, -4.9F, -5.0F, 3.0F, 3.0F, 2.0F, -0.08F, false);
        roof.texOffs(367, 431).addBox(-11.0F, -4.4F, -5.5F, 2.0F, 2.0F, 1.0F, -0.19F, false);
        cab.texOffs(1, 288).addBox(-13.0F, -13.0F, -10.5F, 26.0F, 14.0F, 21.0F, 0.0F, false);
        cab.texOffs(97, 324).addBox(-13.0F, -24.0F, -9.5F, 26.0F, 11.0F, 20.0F, 0.0F, false);
        cab.texOffs(1, 357).addBox(-13.5F, -0.2F, -11.0F, 27.0F, 2.0F, 22.0F, 0.0F, false);
        cab.texOffs(45, 399).addBox(-12.5F, -24.0F, -10.26F, 25.0F, 11.0F, 1.0F, -0.042F, false);
        cab.texOffs(29, 400).addBox(-0.5F, -23.5F, -11.0F, 1.0F, 10.0F, 1.0F, -0.12F, false);
        cab.texOffs(93, 414).addBox(-8.0F, -22.0F, 10.05F, 16.0F, 7.0F, 1.0F, 0.0F, false);
        cab.texOffs(347, 402).addBox(0.5F, -23.0F, -10.66F, 11.0F, 9.0F, 1.0F, -0.02F, false);
        cab.texOffs(453, 352).addBox(12.6F, -23.5F, -7.25F, 1.0F, 10.0F, 14.0F, 0.0F, false);
        cab.texOffs(389, 402).addBox(13.04F, -23.0F, -4.2F, 1.0F, 9.0F, 1.0F, -0.22F, false);
        cab.texOffs(477, 257).addBox(12.6F, -13.25F, -7.25F, 1.0F, 13.0F, 14.0F, -0.04F, false);
        cab.texOffs(503, 428).addBox(13.4F, -11.5F, 2.8F, 1.0F, 1.0F, 3.0F, -0.1F, false);
        cab.texOffs(317, 379).addBox(13.02F, -14.0F, -7.25F, 1.0F, 1.0F, 14.0F, -0.2F, false);

        ModelRenderer rightMirror = part(cab, 13.0F, -17.0F, -6.0F);
        rightMirror.texOffs(455, 431).addBox(0.0F, 2.0F, -0.5F, 6.0F, 1.0F, 1.0F, -0.15F, false);
        rightMirror.texOffs(455, 431).addBox(0.0F, -4.5F, -0.5F, 6.0F, 1.0F, 1.0F, -0.15F, false);
        rightMirror.texOffs(147, 400).addBox(4.1F, -4.8F, -1.0F, 3.0F, 8.0F, 2.0F, -0.08F, false);
        rightMirror.texOffs(129, 414).addBox(4.1F, -4.3F, 0.45F, 3.0F, 7.0F, 1.0F, -0.2F, false);
        cab.texOffs(295, 379).addBox(8.9F, -13.0F, -14.2F, 5.0F, 11.0F, 5.0F, -0.03F, false);
        cab.texOffs(171, 414).addBox(8.4F, -13.8F, -14.7F, 6.0F, 2.0F, 6.0F, -0.18F, false);
        cab.texOffs(365, 414).addBox(7.9F, -11.0F, -13.7F, 5.0F, 3.0F, 4.0F, -0.06F, false);
        cab.texOffs(111, 424).addBox(8.9F, -4.5F, -14.2F, 5.0F, 1.0F, 5.0F, 0.075F, false);
        cab.texOffs(111, 424).addBox(8.9F, -10.5F, -14.2F, 5.0F, 1.0F, 5.0F, 0.075F, false);
        cab.texOffs(347, 402).addBox(-11.5F, -23.0F, -10.66F, 11.0F, 9.0F, 1.0F, -0.02F, false);
        cab.texOffs(453, 352).addBox(-13.6F, -23.5F, -7.25F, 1.0F, 10.0F, 14.0F, 0.0F, false);
        cab.texOffs(389, 402).addBox(-14.04F, -23.0F, -4.2F, 1.0F, 9.0F, 1.0F, -0.22F, false);
        cab.texOffs(477, 257).addBox(-13.6F, -13.25F, -7.25F, 1.0F, 13.0F, 14.0F, -0.04F, false);
        cab.texOffs(503, 428).addBox(-14.4F, -11.5F, 2.8F, 1.0F, 1.0F, 3.0F, -0.1F, false);
        cab.texOffs(317, 379).addBox(-14.02F, -14.0F, -7.25F, 1.0F, 1.0F, 14.0F, -0.2F, false);

        ModelRenderer leftMirror = part(cab, -13.0F, -17.0F, -6.0F);
        leftMirror.texOffs(455, 431).addBox(-6.0F, 2.0F, -0.5F, 6.0F, 1.0F, 1.0F, -0.15F, false);
        leftMirror.texOffs(455, 431).addBox(-6.0F, -4.5F, -0.5F, 6.0F, 1.0F, 1.0F, -0.15F, false);
        leftMirror.texOffs(147, 400).addBox(-7.1F, -4.8F, -1.0F, 3.0F, 8.0F, 2.0F, -0.08F, false);
        leftMirror.texOffs(129, 414).addBox(-7.1F, -4.3F, 0.45F, 3.0F, 7.0F, 1.0F, -0.2F, false);
        cab.texOffs(295, 379).addBox(-13.9F, -13.0F, -14.2F, 5.0F, 11.0F, 5.0F, -0.03F, false);
        cab.texOffs(171, 414).addBox(-14.4F, -13.8F, -14.7F, 6.0F, 2.0F, 6.0F, -0.18F, false);
        cab.texOffs(365, 414).addBox(-12.9F, -11.0F, -13.7F, 5.0F, 3.0F, 4.0F, -0.06F, false);
        cab.texOffs(111, 424).addBox(-13.9F, -4.5F, -14.2F, 5.0F, 1.0F, 5.0F, 0.075F, false);
        cab.texOffs(111, 424).addBox(-13.9F, -10.5F, -14.2F, 5.0F, 1.0F, 5.0F, 0.075F, false);

        ModelRenderer rightWing = part(tractor, 13.0F, -4.0F, -29.0F);
        rightWing.texOffs(45, 383).addBox(-4.5F, -3.5F, -5.5F, 9.0F, 3.0F, 11.0F, 0.0F, false);
        rightWing.texOffs(439, 397).addBox(-4.5F, -1.5F, 7.5F, 9.0F, 7.0F, 5.0F, 0.0F, false);
        rightWing.texOffs(159, 399).addBox(-4.5F, -1.5F, -12.5F, 9.0F, 7.0F, 5.0F, 0.0F, false);

        ModelRenderer rightFrontSlope = part(rightWing, 0.0F, -0.9F, -7.25F);
        rightFrontSlope.xRot = 0.593412F;
        rightFrontSlope.texOffs(61, 413).addBox(-4.5F, -1.5F, -3.0F, 9.0F, 3.0F, 6.0F, -0.045F, false);

        ModelRenderer rightRearSlope = part(rightWing, 0.0F, -0.9F, 7.25F);
        rightRearSlope.xRot = -0.593412F;
        rightRearSlope.texOffs(61, 413).addBox(-4.5F, -1.5F, -3.0F, 9.0F, 3.0F, 6.0F, -0.045F, false);
        rightWing.texOffs(133, 424).addBox(-4.0F, 0.0F, -13.4F, 8.0F, 4.0F, 2.0F, 0.0F, false);
        rightWing.texOffs(281, 431).addBox(-1.0F, -2.0F, -12.5F, 4.0F, 2.0F, 2.0F, -0.1F, false);
        rightWing.texOffs(343, 431).addBox(-2.0F, 7.0F, -16.55F, 4.0F, 2.0F, 1.0F, -0.1F, false);
        rightWing.texOffs(503, 422).addBox(4.03F, -2.5F, -3.5F, 1.0F, 1.0F, 3.0F, -0.1F, false);

        ModelRenderer leftWing = part(tractor, -13.0F, -4.0F, -29.0F);
        leftWing.texOffs(45, 383).addBox(-4.5F, -3.5F, -5.5F, 9.0F, 3.0F, 11.0F, 0.0F, false);
        leftWing.texOffs(439, 397).addBox(-4.5F, -1.5F, 7.5F, 9.0F, 7.0F, 5.0F, 0.0F, false);
        leftWing.texOffs(159, 399).addBox(-4.5F, -1.5F, -12.5F, 9.0F, 7.0F, 5.0F, 0.0F, false);

        ModelRenderer leftFrontSlope = part(leftWing, 0.0F, -0.9F, -7.25F);
        leftFrontSlope.xRot = 0.593412F;
        leftFrontSlope.texOffs(61, 413).addBox(-4.5F, -1.5F, -3.0F, 9.0F, 3.0F, 6.0F, -0.045F, false);

        ModelRenderer leftRearSlope = part(leftWing, 0.0F, -0.9F, 7.25F);
        leftRearSlope.xRot = -0.593412F;
        leftRearSlope.texOffs(61, 413).addBox(-4.5F, -1.5F, -3.0F, 9.0F, 3.0F, 6.0F, -0.045F, false);
        leftWing.texOffs(133, 424).addBox(-4.0F, 0.0F, -13.4F, 8.0F, 4.0F, 2.0F, 0.0F, false);
        leftWing.texOffs(281, 431).addBox(-3.0F, -2.0F, -12.5F, 4.0F, 2.0F, 2.0F, -0.1F, false);
        leftWing.texOffs(343, 431).addBox(-2.0F, 7.0F, -16.55F, 4.0F, 2.0F, 1.0F, -0.1F, false);
        leftWing.texOffs(503, 422).addBox(-5.03F, -2.5F, -3.5F, 1.0F, 1.0F, 3.0F, -0.1F, false);

        ModelRenderer rightEquipment = part(tractor, 13.0F, -2.0F, 5.0F);
        rightEquipment.texOffs(85, 424).addBox(-6.5F, 1.5F, 1.5F, 9.0F, 3.0F, 3.0F, 0.05F, false);
        rightEquipment.texOffs(493, 1).addBox(0.0F, -34.5F, 1.5F, 3.0F, 37.0F, 3.0F, 0.0F, false);
        rightEquipment.texOffs(485, 286).addBox(-0.5F, -20.0F, 1.0F, 4.0F, 19.0F, 4.0F, 0.0F, false);
        rightEquipment.texOffs(179, 424).addBox(-0.5F, -1.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        rightEquipment.texOffs(179, 424).addBox(-0.5F, -10.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        rightEquipment.texOffs(179, 424).addBox(-0.5F, -20.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        rightEquipment.texOffs(415, 423).addBox(0.0F, -35.0F, 1.5F, 3.0F, 3.0F, 3.0F, 0.04F, false);
        rightEquipment.texOffs(279, 424).addBox(-3.5F, -21.0F, 0.0F, 5.0F, 2.0F, 3.0F, 0.0F, false);
        rightEquipment.texOffs(395, 378).addBox(-5.0F, 0.0F, -20.5F, 8.0F, 7.0F, 13.0F, 0.0F, false);
        rightEquipment.texOffs(1, 383).addBox(-2.5F, 5.5F, -21.0F, 7.0F, 1.0F, 14.0F, 0.04F, false);
        rightEquipment.texOffs(1, 383).addBox(-2.5F, 0.5F, -21.0F, 7.0F, 1.0F, 14.0F, 0.04F, false);
        rightEquipment.texOffs(159, 382).addBox(-6.0F, 1.0F, -7.5F, 6.0F, 6.0F, 9.0F, 0.0F, false);
        rightEquipment.texOffs(425, 324).addBox(-5.5F, 0.5F, -5.5F, 9.0F, 7.0F, 19.0F, 0.0F, false);
        rightEquipment.texOffs(191, 324).addBox(-4.0F, -0.5F, -5.5F, 6.0F, 9.0F, 19.0F, -0.05F, false);
        rightEquipment.texOffs(147, 413).addBox(-5.5F, 0.5F, -3.0F, 9.0F, 7.0F, 2.0F, 0.12F, false);
        rightEquipment.texOffs(419, 400).addBox(-4.0F, -0.5F, -3.0F, 6.0F, 9.0F, 2.0F, 0.09F, false);
        rightEquipment.texOffs(147, 413).addBox(-5.5F, 0.5F, 9.0F, 9.0F, 7.0F, 2.0F, 0.12F, false);
        rightEquipment.texOffs(419, 400).addBox(-4.0F, -0.5F, 9.0F, 6.0F, 9.0F, 2.0F, 0.09F, false);
        rightEquipment.texOffs(295, 431).addBox(-1.5F, -1.2F, 5.5F, 3.0F, 1.0F, 3.0F, 0.0F, false);

        ModelRenderer leftEquipment = part(tractor, -13.0F, -2.0F, 5.0F);
        leftEquipment.texOffs(85, 424).addBox(-2.5F, 1.5F, 1.5F, 9.0F, 3.0F, 3.0F, 0.05F, false);
        leftEquipment.texOffs(493, 1).addBox(-3.0F, -34.5F, 1.5F, 3.0F, 37.0F, 3.0F, 0.0F, false);
        leftEquipment.texOffs(485, 286).addBox(-3.5F, -20.0F, 1.0F, 4.0F, 19.0F, 4.0F, 0.0F, false);
        leftEquipment.texOffs(179, 424).addBox(-3.5F, -1.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        leftEquipment.texOffs(179, 424).addBox(-3.5F, -10.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        leftEquipment.texOffs(179, 424).addBox(-3.5F, -20.5F, 1.0F, 4.0F, 1.0F, 4.0F, 0.09F, false);
        leftEquipment.texOffs(415, 423).addBox(-3.0F, -35.0F, 1.5F, 3.0F, 3.0F, 3.0F, 0.04F, false);
        leftEquipment.texOffs(279, 424).addBox(-1.5F, -21.0F, 0.0F, 5.0F, 2.0F, 3.0F, 0.0F, false);
        leftEquipment.texOffs(395, 378).addBox(-3.0F, 0.0F, -20.5F, 8.0F, 7.0F, 13.0F, 0.0F, false);
        leftEquipment.texOffs(1, 383).addBox(-4.5F, 5.5F, -21.0F, 7.0F, 1.0F, 14.0F, 0.04F, false);
        leftEquipment.texOffs(1, 383).addBox(-4.5F, 0.5F, -21.0F, 7.0F, 1.0F, 14.0F, 0.04F, false);
        leftEquipment.texOffs(159, 382).addBox(0.0F, 1.0F, -7.5F, 6.0F, 6.0F, 9.0F, 0.0F, false);
        leftEquipment.texOffs(425, 324).addBox(-3.5F, 0.5F, -5.5F, 9.0F, 7.0F, 19.0F, 0.0F, false);
        leftEquipment.texOffs(191, 324).addBox(-2.0F, -0.5F, -5.5F, 6.0F, 9.0F, 19.0F, -0.05F, false);
        leftEquipment.texOffs(147, 413).addBox(-3.5F, 0.5F, -3.0F, 9.0F, 7.0F, 2.0F, 0.12F, false);
        leftEquipment.texOffs(419, 400).addBox(-2.0F, -0.5F, -3.0F, 6.0F, 9.0F, 2.0F, 0.09F, false);
        leftEquipment.texOffs(147, 413).addBox(-3.5F, 0.5F, 9.0F, 9.0F, 7.0F, 2.0F, 0.12F, false);
        leftEquipment.texOffs(419, 400).addBox(-2.0F, -0.5F, 9.0F, 6.0F, 9.0F, 2.0F, 0.09F, false);
        leftEquipment.texOffs(295, 431).addBox(-1.5F, -1.2F, 5.5F, 3.0F, 1.0F, 3.0F, 0.0F, false);

        ModelRenderer trailer = part(truck, 0.0F, 7.0F, 0.0F);

        ModelRenderer trailerFrame = part(trailer, 0.0F, 2.0F, 43.0F);
        trailerFrame.texOffs(371, 103).addBox(4.5F, -2.5F, -24.0F, 3.0F, 5.0F, 56.0F, 0.068F, false);
        trailerFrame.texOffs(365, 227).addBox(4.5F, 2.0F, -12.5F, 3.0F, 4.0F, 45.0F, 0.0F, false);
        trailerFrame.texOffs(371, 166).addBox(12.0F, -3.0F, -25.5F, 3.0F, 2.0F, 57.0F, 0.0F, false);
        trailerFrame.texOffs(497, 395).addBox(7.0F, -2.0F, -23.5F, 3.0F, 8.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(341, 414).addBox(6.0F, 5.7F, -25.0F, 5.0F, 1.0F, 6.0F, 0.0F, false);
        trailerFrame.texOffs(301, 352).addBox(7.5F, -0.5F, -20.5F, 7.0F, 8.0F, 17.0F, 0.0F, false);
        trailerFrame.texOffs(249, 377).addBox(14.3F, 1.0F, -23.0F, 2.0F, 2.0F, 20.0F, 0.0F, false);
        trailerFrame.texOffs(371, 103).addBox(-7.5F, -2.5F, -24.0F, 3.0F, 5.0F, 56.0F, 0.068F, false);
        trailerFrame.texOffs(365, 227).addBox(-7.5F, 2.0F, -12.5F, 3.0F, 4.0F, 45.0F, 0.0F, false);
        trailerFrame.texOffs(371, 166).addBox(-15.0F, -3.0F, -25.5F, 3.0F, 2.0F, 57.0F, 0.0F, false);
        trailerFrame.texOffs(497, 395).addBox(-10.0F, -2.0F, -23.5F, 3.0F, 8.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(341, 414).addBox(-11.0F, 5.7F, -25.0F, 5.0F, 1.0F, 6.0F, 0.0F, false);
        trailerFrame.texOffs(301, 352).addBox(-14.5F, -0.5F, -20.5F, 7.0F, 8.0F, 17.0F, 0.0F, false);
        trailerFrame.texOffs(249, 377).addBox(-16.3F, 1.0F, -23.0F, 2.0F, 2.0F, 20.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, -56.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, -33.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, -22.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, -3.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, 21.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(1, 424).addBox(-11.5F, -4.5F, 28.5F, 23.0F, 3.0F, 3.0F, 0.0F, false);
        trailerFrame.texOffs(295, 397).addBox(-8.0F, -1.0F, -17.5F, 16.0F, 4.0F, 9.0F, 0.0F, false);

        ModelRenderer axle4 = part(trailerFrame, 0.0F, 6.0F, 4.0F);
        axle4.texOffs(197, 423).addBox(-13.5F, -1.5F, -1.5F, 27.0F, 3.0F, 3.0F, 0.0F, false);
        axle4.texOffs(1, 400).addBox(-3.5F, -3.0F, -3.0F, 7.0F, 6.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel4 = part(axle4, 13.0F, 0.0F, 0.0F);
        rightWheel4.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        rightWheel4.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel4Roll1 = part(rightWheel4, 0.0F, 0.0F, 0.0F);
        rightWheel4Roll1.xRot = -0.785398F;
        rightWheel4Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        rightWheel4Roll1.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer rightWheel4Roll2 = part(rightWheel4, 0.0F, 0.0F, 0.0F);
        rightWheel4Roll2.xRot = -1.570796F;
        rightWheel4Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        rightWheel4Roll2.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer rightWheel4Roll3 = part(rightWheel4, 0.0F, 0.0F, 0.0F);
        rightWheel4Roll3.xRot = -2.356194F;
        rightWheel4Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel4Roll3.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel4.texOffs(485, 375).addBox(2.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        rightWheel4.texOffs(167, 424).addBox(2.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer leftWheel4 = part(axle4, -13.0F, 0.0F, 0.0F);
        leftWheel4.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        leftWheel4.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer leftWheel4Roll1 = part(leftWheel4, 0.0F, 0.0F, 0.0F);
        leftWheel4Roll1.xRot = -0.785398F;
        leftWheel4Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        leftWheel4Roll1.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer leftWheel4Roll2 = part(leftWheel4, 0.0F, 0.0F, 0.0F);
        leftWheel4Roll2.xRot = -1.570796F;
        leftWheel4Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        leftWheel4Roll2.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer leftWheel4Roll3 = part(leftWheel4, 0.0F, 0.0F, 0.0F);
        leftWheel4Roll3.xRot = -2.356194F;
        leftWheel4Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel4Roll3.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel4.texOffs(485, 375).addBox(-3.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        leftWheel4.texOffs(167, 424).addBox(-4.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);

        ModelRenderer axle5 = part(trailerFrame, 0.0F, 6.0F, 20.0F);
        axle5.texOffs(197, 423).addBox(-13.5F, -1.5F, -1.5F, 27.0F, 3.0F, 3.0F, 0.0F, false);
        axle5.texOffs(1, 400).addBox(-3.5F, -3.0F, -3.0F, 7.0F, 6.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel5 = part(axle5, 13.0F, 0.0F, 0.0F);
        rightWheel5.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        rightWheel5.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer rightWheel5Roll1 = part(rightWheel5, 0.0F, 0.0F, 0.0F);
        rightWheel5Roll1.xRot = -0.785398F;
        rightWheel5Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        rightWheel5Roll1.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer rightWheel5Roll2 = part(rightWheel5, 0.0F, 0.0F, 0.0F);
        rightWheel5Roll2.xRot = -1.570796F;
        rightWheel5Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        rightWheel5Roll2.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer rightWheel5Roll3 = part(rightWheel5, 0.0F, 0.0F, 0.0F);
        rightWheel5Roll3.xRot = -2.356194F;
        rightWheel5Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel5Roll3.texOffs(485, 333).addBox(-6.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        rightWheel5.texOffs(485, 375).addBox(2.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        rightWheel5.texOffs(167, 424).addBox(2.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);
        axle5.texOffs(473, 395).addBox(6.75F, -7.0F, 7.5F, 10.0F, 12.0F, 1.0F, 0.0F, false);
        axle5.texOffs(317, 431).addBox(6.25F, -8.0F, 7.5F, 11.0F, 2.0F, 1.0F, 0.04F, false);

        ModelRenderer leftWheel5 = part(axle5, -13.0F, 0.0F, 0.0F);
        leftWheel5.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, 0.0F, false);
        leftWheel5.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, 0.0F, false);

        ModelRenderer leftWheel5Roll1 = part(leftWheel5, 0.0F, 0.0F, 0.0F);
        leftWheel5Roll1.xRot = -0.785398F;
        leftWheel5Roll1.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.034F, false);
        leftWheel5Roll1.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.034F, false);

        ModelRenderer leftWheel5Roll2 = part(leftWheel5, 0.0F, 0.0F, 0.0F);
        leftWheel5Roll2.xRot = -1.570796F;
        leftWheel5Roll2.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.068F, false);
        leftWheel5Roll2.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.068F, false);

        ModelRenderer leftWheel5Roll3 = part(leftWheel5, 0.0F, 0.0F, 0.0F);
        leftWheel5Roll3.xRot = -2.356194F;
        leftWheel5Roll3.texOffs(485, 311).addBox(-3.0F, -7.0F, -3.0F, 6.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel5Roll3.texOffs(485, 333).addBox(3.25F, -7.0F, -3.0F, 3.0F, 14.0F, 6.0F, -0.102F, false);
        leftWheel5.texOffs(485, 375).addBox(-3.4F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.045F, false);
        leftWheel5.texOffs(167, 424).addBox(-4.5F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, -0.08F, false);
        axle5.texOffs(473, 395).addBox(-16.75F, -7.0F, 7.5F, 10.0F, 12.0F, 1.0F, 0.0F, false);
        axle5.texOffs(317, 431).addBox(-17.25F, -8.0F, 7.5F, 11.0F, 2.0F, 1.0F, 0.04F, false);

        ModelRenderer cistern = part(trailer, 0.0F, -15.0F, 29.0F);

        ModelRenderer facet0 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet0.texOffs(247, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, 0.0F, false);

        ModelRenderer facet1 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet1.zRot = 0.523599F;
        facet1.texOffs(1, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, -0.027F, false);

        ModelRenderer facet2 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet2.zRot = 1.047198F;
        facet2.texOffs(1, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, -0.054F, false);

        ModelRenderer facet3 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet3.zRot = 1.570796F;
        facet3.texOffs(1, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, -0.081F, false);

        ModelRenderer facet4 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet4.zRot = 2.094395F;
        facet4.texOffs(1, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, -0.108F, false);

        ModelRenderer facet5 = part(cistern, 0.0F, 0.0F, 0.0F);
        facet5.zRot = 2.617994F;
        facet5.texOffs(1, 1).addBox(-15.0F, -4.0F, -46.0F, 30.0F, 8.0F, 92.0F, -0.135F, false);
        cistern.texOffs(477, 227).addBox(-7.0F, -13.0F, -47.0F, 14.0F, 26.0F, 2.0F, 0.0F, false);
        cistern.texOffs(199, 377).addBox(-11.0F, -10.0F, -47.0F, 22.0F, 20.0F, 2.0F, -0.06F, false);
        cistern.texOffs(101, 382).addBox(-13.0F, -7.0F, -47.0F, 26.0F, 14.0F, 2.0F, -0.12F, false);
        cistern.texOffs(197, 414).addBox(-13.0F, -3.0F, -47.4F, 26.0F, 6.0F, 1.0F, 0.0F, false);
        cistern.texOffs(477, 227).addBox(-7.0F, -13.0F, 45.0F, 14.0F, 26.0F, 2.0F, 0.0F, false);
        cistern.texOffs(199, 377).addBox(-11.0F, -10.0F, 45.0F, 22.0F, 20.0F, 2.0F, -0.06F, false);
        cistern.texOffs(101, 382).addBox(-13.0F, -7.0F, 45.0F, 26.0F, 14.0F, 2.0F, -0.12F, false);
        cistern.texOffs(197, 414).addBox(-13.0F, -3.0F, 46.4F, 26.0F, 6.0F, 1.0F, 0.0F, false);

        ModelRenderer catwalk = part(trailer, 0.0F, -30.0F, 29.0F);
        catwalk.texOffs(1, 200).addBox(-3.5F, -0.5F, -42.5F, 7.0F, 1.0F, 85.0F, 0.0F, false);
        catwalk.texOffs(189, 193).addBox(3.5F, -1.6F, -43.0F, 1.0F, 2.0F, 86.0F, -0.06F, false);
        catwalk.texOffs(189, 193).addBox(-4.5F, -1.6F, -43.0F, 1.0F, 2.0F, 86.0F, -0.06F, false);
        catwalk.texOffs(29, 413).addBox(-3.5F, -1.2F, -38.0F, 7.0F, 1.0F, 8.0F, 0.04F, false);
        catwalk.texOffs(1, 414).addBox(-3.0F, -2.1F, -37.5F, 6.0F, 1.0F, 7.0F, 0.0F, false);
        catwalk.texOffs(455, 431).addBox(-3.0F, -2.8F, -34.5F, 6.0F, 1.0F, 1.0F, -0.1F, false);
        catwalk.texOffs(29, 413).addBox(-3.5F, -1.2F, -16.0F, 7.0F, 1.0F, 8.0F, 0.04F, false);
        catwalk.texOffs(1, 414).addBox(-3.0F, -2.1F, -15.5F, 6.0F, 1.0F, 7.0F, 0.0F, false);
        catwalk.texOffs(455, 431).addBox(-3.0F, -2.8F, -12.5F, 6.0F, 1.0F, 1.0F, -0.1F, false);
        catwalk.texOffs(29, 413).addBox(-3.5F, -1.2F, 8.0F, 7.0F, 1.0F, 8.0F, 0.04F, false);
        catwalk.texOffs(1, 414).addBox(-3.0F, -2.1F, 8.5F, 6.0F, 1.0F, 7.0F, 0.0F, false);
        catwalk.texOffs(455, 431).addBox(-3.0F, -2.8F, 11.5F, 6.0F, 1.0F, 1.0F, -0.1F, false);
        catwalk.texOffs(29, 413).addBox(-3.5F, -1.2F, 30.0F, 7.0F, 1.0F, 8.0F, 0.04F, false);
        catwalk.texOffs(1, 414).addBox(-3.0F, -2.1F, 30.5F, 6.0F, 1.0F, 7.0F, 0.0F, false);
        catwalk.texOffs(455, 431).addBox(-3.0F, -2.8F, 33.5F, 6.0F, 1.0F, 1.0F, -0.1F, false);

        ModelRenderer tail = part(trailer, 0.0F, 3.0F, 75.0F);
        tail.texOffs(437, 411).addBox(-16.0F, -1.5F, -3.0F, 32.0F, 5.0F, 4.0F, 0.0F, false);
        tail.texOffs(341, 423).addBox(-16.5F, 5.5F, -0.5F, 33.0F, 3.0F, 3.0F, 0.0F, false);
        tail.texOffs(55, 424).addBox(-6.5F, -1.5F, 0.7F, 13.0F, 5.0F, 1.0F, -0.04F, false);
        tail.texOffs(35, 400).addBox(7.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, -0.06F, false);
        tail.texOffs(259, 424).addBox(7.0F, -1.0F, 0.6F, 8.0F, 4.0F, 1.0F, 0.0F, false);
        tail.texOffs(507, 1).addBox(3.5F, -34.0F, 2.5F, 1.0F, 32.0F, 1.0F, 0.0F, false);
        tail.texOffs(179, 431).addBox(3.5F, -4.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(179, 431).addBox(3.5F, -18.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(179, 431).addBox(3.5F, -32.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(35, 400).addBox(-9.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, -0.06F, false);
        tail.texOffs(259, 424).addBox(-15.0F, -1.0F, 0.6F, 8.0F, 4.0F, 1.0F, 0.0F, false);
        tail.texOffs(507, 1).addBox(-4.5F, -34.0F, 2.5F, 1.0F, 32.0F, 1.0F, 0.0F, false);
        tail.texOffs(179, 431).addBox(-4.5F, -4.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(179, 431).addBox(-4.5F, -18.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(179, 431).addBox(-4.5F, -32.5F, -0.75F, 1.0F, 1.0F, 4.0F, -0.07F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -5.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -9.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -13.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -17.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -21.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -25.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -29.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);
        tail.texOffs(435, 431).addBox(-4.0F, -33.5F, 2.5F, 8.0F, 1.0F, 1.0F, -0.03F, false);

        ModelRenderer rightPlacard = part(trailer, 15.0F, -15.0F, 60.0F);
        rightPlacard.xRot = -0.785398F;
        rightPlacard.texOffs(485, 355).addBox(-0.32F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.08F, false);

        ModelRenderer leftPlacard = part(trailer, -15.0F, -15.0F, 60.0F);
        leftPlacard.xRot = -0.785398F;
        leftPlacard.texOffs(485, 355).addBox(-0.68F, -4.5F, -4.5F, 1.0F, 9.0F, 9.0F, -0.08F, false);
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
