package com.pucan4c.rotp_otw.client.render;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.FuelTruckEntity;
import com.pucan4c.rotp_otw.entity.FuelTruckGeometry;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.model.ModelRenderer;

// Generated from models/Peterbilt379Classic.bbmodel with models/export_truck.py.
// Keep the original class name for the addon's entity and item renderers.
public class RoadRollerModel extends EntityModel<FuelTruckEntity> {
    private static final float SCALE = FuelTruckGeometry.MODEL_SCALE;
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
        chassis.texOffs(0, 148).addBox(-7.0F, -2.0F, -55.0F, 14.0F, 6.0F, 56.0F, 0.0F, false);
        chassis.texOffs(0, 148).addBox(-7.0F, -2.0F, 1.0F, 14.0F, 6.0F, 56.0F, 0.0F, false);

        ModelRenderer axle1 = part(chassis, 0.0F, 4.0F, -47.0F);
        axle1.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle1.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle1r45 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r45.xRot = -0.785398F;
        axle1r45.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle1r45.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle1r90 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r90.xRot = -1.570796F;
        axle1r90.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle1r90.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle1r135 = part(axle1, 0.0F, 0.0F, 0.0F);
        axle1r135.xRot = -2.356194F;
        axle1r135.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle1r135.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle1.texOffs(39, 27).addBox(12.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);
        axle1.texOffs(39, 27).addBox(-13.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);

        ModelRenderer axle2 = part(chassis, 0.0F, 4.0F, -7.0F);
        axle2.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle2.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle2r45 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r45.xRot = -0.785398F;
        axle2r45.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle2r45.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle2r90 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r90.xRot = -1.570796F;
        axle2r90.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle2r90.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle2r135 = part(axle2, 0.0F, 0.0F, 0.0F);
        axle2r135.xRot = -2.356194F;
        axle2r135.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle2r135.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle2.texOffs(39, 27).addBox(12.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);
        axle2.texOffs(39, 27).addBox(-13.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);

        ModelRenderer axle3 = part(chassis, 0.0F, 4.0F, 7.0F);
        axle3.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle3.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle3r45 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r45.xRot = -0.785398F;
        axle3r45.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle3r45.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle3r90 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r90.xRot = -1.570796F;
        axle3r90.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle3r90.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle3r135 = part(axle3, 0.0F, 0.0F, 0.0F);
        axle3r135.xRot = -2.356194F;
        axle3r135.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle3r135.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle3.texOffs(39, 27).addBox(12.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);
        axle3.texOffs(39, 27).addBox(-13.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);

        ModelRenderer axle4 = part(chassis, 0.0F, 4.0F, 32.0F);
        axle4.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle4.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle4r45 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r45.xRot = -0.785398F;
        axle4r45.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle4r45.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle4r90 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r90.xRot = -1.570796F;
        axle4r90.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle4r90.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle4r135 = part(axle4, 0.0F, 0.0F, 0.0F);
        axle4r135.xRot = -2.356194F;
        axle4r135.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle4r135.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle4.texOffs(39, 27).addBox(12.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);
        axle4.texOffs(39, 27).addBox(-13.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);

        ModelRenderer axle5 = part(chassis, 0.0F, 4.0F, 46.0F);
        axle5.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);
        axle5.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, 0.0F, false);

        ModelRenderer axle5r45 = part(axle5, 0.0F, 0.0F, 0.0F);
        axle5r45.xRot = -0.785398F;
        axle5r45.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);
        axle5r45.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.039F, false);

        ModelRenderer axle5r90 = part(axle5, 0.0F, 0.0F, 0.0F);
        axle5r90.xRot = -1.570796F;
        axle5r90.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);
        axle5r90.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.078F, false);

        ModelRenderer axle5r135 = part(axle5, 0.0F, 0.0F, 0.0F);
        axle5r135.xRot = -2.356194F;
        axle5r135.texOffs(45, 0).addBox(7.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle5r135.texOffs(45, 0).addBox(-13.0F, -6.0F, -2.5F, 6.0F, 12.0F, 5.0F, -0.117F, false);
        axle5.texOffs(39, 27).addBox(12.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);
        axle5.texOffs(39, 27).addBox(-13.56F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, -0.06F, false);

        ModelRenderer tractor = part(truck, 0.0F, 6.0F, -30.0F);

        ModelRenderer bonnet = part(tractor, 0.0F, -3.0F, -8.0F);
        bonnet.texOffs(0, 0).addBox(-7.0F, -7.0F, -17.0F, 14.0F, 10.0F, 17.0F, 0.0F, false);
        bonnet.texOffs(0, 27).addBox(-5.5F, -8.5F, -17.0F, 11.0F, 2.0F, 17.0F, -0.035F, false);

        ModelRenderer rightShoulder = part(bonnet, 5.68F, -7.15F, -8.5F);
        rightShoulder.zRot = 0.767945F;
        rightShoulder.texOffs(117, 0).addBox(-1.0F, -1.0F, -8.5F, 2.0F, 2.0F, 17.0F, -0.045F, false);

        ModelRenderer leftShoulder = part(bonnet, -5.68F, -7.15F, -8.5F);
        leftShoulder.zRot = -0.767945F;
        leftShoulder.texOffs(117, 0).addBox(-1.0F, -1.0F, -8.5F, 2.0F, 2.0F, 17.0F, -0.045F, false);
        bonnet.texOffs(188, 9).addBox(-7.0F, -9.0F, -18.2F, 14.0F, 15.0F, 2.0F, 0.07F, false);
        bonnet.texOffs(188, 0).addBox(-14.0F, 5.9F, -19.9F, 28.0F, 5.0F, 4.0F, 0.0F, false);

        ModelRenderer cab = part(tractor, 0.0F, 1.0F, 0.0F);
        cab.texOffs(117, 74).addBox(-12.0F, -12.0F, -8.0F, 24.0F, 12.0F, 16.0F, 0.0F, false);
        cab.texOffs(117, 102).addBox(-12.0F, -21.0F, -6.8F, 24.0F, 9.0F, 15.0F, -0.02F, false);

        ModelRenderer windscreen = part(cab, 0.0F, -16.5F, -7.4F);
        windscreen.xRot = -0.174533F;
        windscreen.texOffs(0, 46).addBox(-12.0F, -5.0F, -1.5F, 24.0F, 10.0F, 3.0F, -0.08F, false);
        cab.texOffs(84, 148).addBox(-13.0F, -22.5F, -9.0F, 26.0F, 2.0F, 18.0F, 0.0F, false);
        cab.texOffs(168, 132).addBox(-12.0F, -23.1F, -8.0F, 24.0F, 1.0F, 16.0F, 0.0F, false);

        ModelRenderer visor = part(cab, 0.0F, -21.0F, -9.0F);
        visor.xRot = 0.279253F;
        visor.texOffs(0, 59).addBox(-13.0F, -0.5F, -2.0F, 26.0F, 1.0F, 4.0F, -0.04F, false);
        cab.texOffs(56, 27).addBox(9.0F, -23.9F, -8.0F, 2.0F, 1.0F, 3.0F, -0.09F, false);
        cab.texOffs(56, 27).addBox(4.0F, -23.9F, -8.0F, 2.0F, 1.0F, 3.0F, -0.09F, false);
        cab.texOffs(56, 27).addBox(-1.0F, -23.9F, -8.0F, 2.0F, 1.0F, 3.0F, -0.09F, false);
        cab.texOffs(56, 27).addBox(-6.0F, -23.9F, -8.0F, 2.0F, 1.0F, 3.0F, -0.09F, false);
        cab.texOffs(56, 27).addBox(-11.0F, -23.9F, -8.0F, 2.0F, 1.0F, 3.0F, -0.09F, false);
        cab.texOffs(0, 0).addBox(7.15F, -12.0F, -11.3F, 4.0F, 8.0F, 4.0F, -0.045F, false);
        cab.texOffs(0, 42).addBox(11.4F, -17.2F, -5.5F, 4.0F, 1.0F, 1.0F, 0.0F, false);
        cab.texOffs(138, 0).addBox(14.3F, -19.0F, -6.0F, 2.0F, 5.0F, 2.0F, 0.0F, false);
        cab.texOffs(167, 17).addBox(10.0F, -27.5F, 8.7F, 2.0F, 27.0F, 2.0F, 0.0F, false);
        cab.texOffs(0, 27).addBox(9.5F, -13.3F, 8.2F, 3.0F, 12.0F, 3.0F, 0.04F, false);
        cab.texOffs(0, 0).addBox(-11.15F, -12.0F, -11.3F, 4.0F, 8.0F, 4.0F, -0.045F, false);
        cab.texOffs(0, 42).addBox(-15.4F, -17.2F, -5.5F, 4.0F, 1.0F, 1.0F, 0.0F, false);
        cab.texOffs(138, 0).addBox(-16.3F, -19.0F, -6.0F, 2.0F, 5.0F, 2.0F, 0.0F, false);
        cab.texOffs(167, 17).addBox(-12.0F, -27.5F, 8.7F, 2.0F, 27.0F, 2.0F, 0.0F, false);
        cab.texOffs(0, 27).addBox(-12.5F, -13.3F, 8.2F, 3.0F, 12.0F, 3.0F, 0.04F, false);

        ModelRenderer rightFender = part(tractor, 10.5F, 0.0F, -17.0F);
        rightFender.texOffs(139, 19).addBox(-3.5F, -3.2F, -3.5F, 7.0F, 3.0F, 7.0F, 0.0F, false);

        ModelRenderer rightFore = part(rightFender, 0.0F, -0.6F, -5.0F);
        rightFore.xRot = 0.575959F;
        rightFore.texOffs(117, 48).addBox(-3.5F, -1.5F, -2.5F, 7.0F, 3.0F, 5.0F, -0.05F, false);

        ModelRenderer rightAft = part(rightFender, 0.0F, -0.6F, 5.0F);
        rightAft.xRot = -0.575959F;
        rightAft.texOffs(117, 48).addBox(-3.5F, -1.5F, -2.5F, 7.0F, 3.0F, 5.0F, -0.05F, false);
        rightFender.texOffs(141, 48).addBox(-3.5F, -1.3F, -8.9F, 7.0F, 5.0F, 3.0F, -0.04F, false);
        rightFender.texOffs(0, 12).addBox(-3.5F, -0.5F, -9.4F, 7.0F, 3.0F, 1.0F, -0.08F, false);
        rightFender.texOffs(117, 10).addBox(-1.0F, -2.15F, -8.8F, 3.0F, 1.0F, 2.0F, -0.06F, false);
        rightFender.texOffs(188, 26).addBox(-3.5F, -1.3F, 5.9F, 7.0F, 6.0F, 3.0F, -0.065F, false);
        tractor.texOffs(138, 0).addBox(7.0F, 0.5F, -7.5F, 6.0F, 6.0F, 11.0F, 0.0F, false);
        tractor.texOffs(39, 27).addBox(11.2F, 5.0F, -7.5F, 3.0F, 1.0F, 11.0F, -0.04F, false);
        tractor.texOffs(39, 27).addBox(11.2F, 1.0F, -7.5F, 3.0F, 1.0F, 11.0F, -0.04F, false);
        tractor.texOffs(220, 9).addBox(7.0F, 2.0F, 4.0F, 7.0F, 3.0F, 11.0F, 0.0F, false);

        ModelRenderer rightSideTank1 = part(tractor, 10.5F, 3.5F, 9.5F);
        rightSideTank1.zRot = 0.785398F;
        rightSideTank1.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.035F, false);

        ModelRenderer rightSideTank2 = part(tractor, 10.5F, 3.5F, 9.5F);
        rightSideTank2.zRot = 1.570796F;
        rightSideTank2.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.07F, false);

        ModelRenderer rightSideTank3 = part(tractor, 10.5F, 3.5F, 9.5F);
        rightSideTank3.zRot = 2.356194F;
        rightSideTank3.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.105F, false);

        ModelRenderer leftFender = part(tractor, -10.5F, 0.0F, -17.0F);
        leftFender.texOffs(139, 19).addBox(-3.5F, -3.2F, -3.5F, 7.0F, 3.0F, 7.0F, 0.0F, false);

        ModelRenderer leftFore = part(leftFender, 0.0F, -0.6F, -5.0F);
        leftFore.xRot = 0.575959F;
        leftFore.texOffs(117, 48).addBox(-3.5F, -1.5F, -2.5F, 7.0F, 3.0F, 5.0F, -0.05F, false);

        ModelRenderer leftAft = part(leftFender, 0.0F, -0.6F, 5.0F);
        leftAft.xRot = -0.575959F;
        leftAft.texOffs(117, 48).addBox(-3.5F, -1.5F, -2.5F, 7.0F, 3.0F, 5.0F, -0.05F, false);
        leftFender.texOffs(141, 48).addBox(-3.5F, -1.3F, -8.9F, 7.0F, 5.0F, 3.0F, -0.04F, false);
        leftFender.texOffs(0, 12).addBox(-3.5F, -0.5F, -9.4F, 7.0F, 3.0F, 1.0F, -0.08F, false);
        leftFender.texOffs(117, 10).addBox(-2.0F, -2.15F, -8.8F, 3.0F, 1.0F, 2.0F, -0.06F, false);
        leftFender.texOffs(188, 26).addBox(-3.5F, -1.3F, 5.9F, 7.0F, 6.0F, 3.0F, -0.065F, false);
        tractor.texOffs(138, 0).addBox(-13.0F, 0.5F, -7.5F, 6.0F, 6.0F, 11.0F, 0.0F, false);
        tractor.texOffs(39, 27).addBox(-14.2F, 5.0F, -7.5F, 3.0F, 1.0F, 11.0F, -0.04F, false);
        tractor.texOffs(39, 27).addBox(-14.2F, 1.0F, -7.5F, 3.0F, 1.0F, 11.0F, -0.04F, false);
        tractor.texOffs(220, 9).addBox(-14.0F, 2.0F, 4.0F, 7.0F, 3.0F, 11.0F, 0.0F, false);

        ModelRenderer leftSideTank1 = part(tractor, -10.5F, 3.5F, 9.5F);
        leftSideTank1.zRot = 0.785398F;
        leftSideTank1.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.035F, false);

        ModelRenderer leftSideTank2 = part(tractor, -10.5F, 3.5F, 9.5F);
        leftSideTank2.zRot = 1.570796F;
        leftSideTank2.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.07F, false);

        ModelRenderer leftSideTank3 = part(tractor, -10.5F, 3.5F, 9.5F);
        leftSideTank3.zRot = 2.356194F;
        leftSideTank3.texOffs(220, 9).addBox(-3.5F, -1.5F, -5.5F, 7.0F, 3.0F, 11.0F, -0.105F, false);

        ModelRenderer trailer = part(truck, 0.0F, 6.0F, 0.0F);
        trailer.texOffs(117, 19).addBox(7.0F, 0.2F, 13.5F, 5.0F, 6.0F, 12.0F, 0.0F, false);
        trailer.texOffs(117, 0).addBox(7.0F, 0.5F, 52.5F, 6.0F, 9.0F, 1.0F, 0.0F, false);
        trailer.texOffs(117, 19).addBox(-12.0F, 0.2F, 13.5F, 5.0F, 6.0F, 12.0F, 0.0F, false);
        trailer.texOffs(117, 0).addBox(-13.0F, 0.5F, 52.5F, 6.0F, 9.0F, 1.0F, 0.0F, false);

        ModelRenderer tank = part(trailer, 0.0F, -12.3F, 21.5F);
        tank.texOffs(0, 74).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.205F, false);

        ModelRenderer tank30 = part(tank, 0.0F, 0.0F, 0.0F);
        tank30.zRot = 0.523599F;
        tank30.texOffs(0, 0).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.227F, false);

        ModelRenderer tank60 = part(tank, 0.0F, 0.0F, 0.0F);
        tank60.zRot = 1.047198F;
        tank60.texOffs(0, 0).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.249F, false);

        ModelRenderer tank90 = part(tank, 0.0F, 0.0F, 0.0F);
        tank90.zRot = 1.570796F;
        tank90.texOffs(0, 0).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.271F, false);

        ModelRenderer tank120 = part(tank, 0.0F, 0.0F, 0.0F);
        tank120.zRot = 2.094395F;
        tank120.texOffs(0, 0).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.293F, false);

        ModelRenderer tank150 = part(tank, 0.0F, 0.0F, 0.0F);
        tank150.zRot = 2.617994F;
        tank150.texOffs(0, 0).addBox(-12.5F, -3.5F, -33.5F, 25.0F, 7.0F, 67.0F, -0.315F, false);
        tank.texOffs(117, 37).addBox(-11.0F, -4.5F, -34.45F, 22.0F, 9.0F, 2.0F, 0.0F, false);

        ModelRenderer frontCap45 = part(tank, 0.0F, 0.0F, -33.45F);
        frontCap45.zRot = 0.785398F;
        frontCap45.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.05F, false);

        ModelRenderer frontCap90 = part(tank, 0.0F, 0.0F, -33.45F);
        frontCap90.zRot = 1.570796F;
        frontCap90.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.1F, false);

        ModelRenderer frontCap135 = part(tank, 0.0F, 0.0F, -33.45F);
        frontCap135.zRot = 2.356194F;
        frontCap135.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.15F, false);
        tank.texOffs(117, 37).addBox(-11.0F, -4.5F, 32.45F, 22.0F, 9.0F, 2.0F, 0.0F, false);

        ModelRenderer rearCap45 = part(tank, 0.0F, 0.0F, 33.45F);
        rearCap45.zRot = 0.785398F;
        rearCap45.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.05F, false);

        ModelRenderer rearCap90 = part(tank, 0.0F, 0.0F, 33.45F);
        rearCap90.zRot = 1.570796F;
        rearCap90.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.1F, false);

        ModelRenderer rearCap135 = part(tank, 0.0F, 0.0F, 33.45F);
        rearCap135.zRot = 2.356194F;
        rearCap135.texOffs(0, 74).addBox(-11.0F, -4.5F, -1.0F, 22.0F, 9.0F, 2.0F, -0.15F, false);
        trailer.texOffs(117, 0).addBox(-3.0F, -25.15F, -8.0F, 6.0F, 1.0F, 59.0F, 0.0F, false);
        trailer.texOffs(214, 23).addBox(-3.0F, -26.0F, -3.0F, 6.0F, 1.0F, 6.0F, 0.04F, false);
        trailer.texOffs(214, 23).addBox(-3.0F, -26.0F, 18.5F, 6.0F, 1.0F, 6.0F, 0.04F, false);
        trailer.texOffs(214, 23).addBox(-3.0F, -26.0F, 40.0F, 6.0F, 1.0F, 6.0F, 0.04F, false);
        trailer.texOffs(0, 85).addBox(-13.0F, 1.0F, 54.5F, 26.0F, 6.0F, 3.0F, 0.035F, false);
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
