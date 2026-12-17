package com.pucan4c.rotp_otw.client.render;

import com.pucan4c.rotp_otw.action.stand.*;
import com.pucan4c.rotp_otw.entity.OTWEntity;
import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.action.stand.TheWorldTSHeavyAttack;
import com.github.standobyte.jojo.action.stand.TimeStop;
import com.github.standobyte.jojo.client.render.entity.pose.IModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransition;
import com.github.standobyte.jojo.client.render.entity.model.stand.HumanoidStandModel;
import com.github.standobyte.jojo.client.render.MeshModelBox;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPose;
import com.github.standobyte.jojo.client.render.entity.pose.ModelPoseTransitionMultiple;
import com.github.standobyte.jojo.client.render.entity.pose.RotationAngle;
import com.github.standobyte.jojo.client.render.entity.pose.anim.PosedActionAnimation;
import com.github.standobyte.jojo.util.general.MathUtil;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.entity.stand.StandPose;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.power.impl.stand.StandInstance.StandPart;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.Direction;
import net.minecraft.util.HandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector3f;

public class OTWModel extends HumanoidStandModel<OTWEntity> {
    private KickBarrageAnimation kickBarrageAnim;
    private final ModelRenderer headpiece;
    private final CableSegment[] leftCable = new CableSegment[16];
    private final CableSegment[] rightCable = new CableSegment[16];
    private final ModelRenderer slopeNew;
    private final ModelRenderer faceRightNew;
    private final ModelRenderer faceLeftNew;
    private final ModelRenderer heartSmallHead;
    private final ModelRenderer smallHeartCube4;
    private final ModelRenderer smallHeartCube5;
    private final ModelRenderer smallHeartCube6;
    private final ModelRenderer heartLargeAbdomen;
    private final ModelRenderer largeHeartCube1;
    private final ModelRenderer largeHeartCube2;
    private final ModelRenderer largeHeartCube3;
    private final ModelRenderer heartSmallAbdomen;
    private final ModelRenderer smallHeartCube1;
    private final ModelRenderer smallHeartCube2;
    private final ModelRenderer smallHeartCube3;
    private final ModelRenderer heartLeftArm;
    private final ModelRenderer heartCube4;
    private final ModelRenderer heartCube5;
    private final ModelRenderer heartCube6;
    private final ModelRenderer heartRightArm;
    private final ModelRenderer heartCube1;
    private final ModelRenderer heartCube2;
    private final ModelRenderer heartCube3;
    private final ModelRenderer heartRightLeg;
    private final ModelRenderer heartCube10;
    private final ModelRenderer heartCube11;
    private final ModelRenderer heartCube12;
    private final ModelRenderer heartLeftLeg;
    private final ModelRenderer heartCube7;
    private final ModelRenderer heartCube8;
    private final ModelRenderer heartCube9;
    private final ModelRenderer beltRight;
    private final ModelRenderer beltLeft;
    private final ModelRenderer strapLeft;
    private final ModelRenderer strapRight;

    public OTWModel() {
        super();

        addHumanoidBaseBoxes(null);
        texWidth = 128;
        texHeight = 128;

        head = new ModelRenderer(this);
        head.setPos(0.0F, 0.0F, 0.0F);
        head.texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F, false);

        headpiece = new ModelRenderer(this);
        headpiece.setPos(0.0F, -2.0F, -5.3F);
        head.addChild(headpiece);

        slopeNew = new ModelRenderer(this);
        slopeNew.setPos(0.0F, -6.4F, 1.3F);
        headpiece.addChild(slopeNew);

        new MeshModelBox.Builder(true, this)
            .startFace(Direction.EAST)
                .withVertex(    4.2,       3,     8.4,      30,  22)
                .withVertex(    4.2,    -4.4,     8.4,      30,  28)
                .withVertex(    4.2,       0,       0,      38,  22)
                .withVertex(    4.2,    -6.4,       0,      38,  28)
            .createFace()
            .startFace(Direction.WEST)
                .withVertex(   -4.2,       3,     8.4,      54,  22)
                .withVertex(   -4.2,       0,       0,      46,  22)
                .withVertex(   -4.2,    -4.4,     8.4,      54,  28)
                .withVertex(   -4.2,    -6.4,       0,      46,  28)
            .createFace()
            .startFaceCalcNormal()
                .withVertex(    4.2,       3,     8.4,      38,  14)
                .withVertex(    4.2,       0,       0,      38,  22)
                .withVertex(   -4.2,       3,     8.4,      46,  14)
                .withVertex(   -4.2,       0,       0,      46,  22)
            .createFace()
            .startFaceCalcNormal()
                .withVertex(    4.2,    -4.4,     8.4,      46,  22)
                .withVertex(   -4.2,    -4.4,     8.4,      54,  22)
                .withVertex(    4.2,    -6.4,       0,      46,  14)
                .withVertex(   -4.2,    -6.4,       0,      54,  14)
            .createFace()
            .startFace(Direction.SOUTH)
                .withVertex(    4.2,       3,     8.4,      62,  22)
                .withVertex(   -4.2,       3,     8.4,      54,  22)
                .withVertex(    4.2,    -4.4,     8.4,      62,  28)
                .withVertex(   -4.2,    -4.4,     8.4,      54,  28)
            .createFace()
        .buildCube().addCube(slopeNew);

        faceRightNew = new ModelRenderer(this);
        faceRightNew.setPos(-4.2F, -6.4F, 1.3F);
        headpiece.addChild(faceRightNew);

        new MeshModelBox.Builder(true, this)
            .startFaceCalcNormal()
                .withVertex(      0,     0,       0,   70,  21)
                .withVertex(-4.2005,  -0.5,   -1.31,   74,  21)
                .withVertex(-4.2005,     0,  0.0266,   74,  22)
            .createFace()
            .startFaceCalcNormal()
                .withVertex(      0,   -6.4,        0,  74,  22)
                .withVertex(-4.2005,   -6.4,   0.0266,  78,  21)
                .withVertex(-4.2005,  -6.75,    -1.31,  78,  22)
            .createFace()
            .startFace(new Vector3f(-0.5f, 0, -0.86602540378f))
                .withVertex(      0,      0,      0,      70,  22)
                .withVertex(      0,   -6.4,      0,      70,  28)
                .withVertex(-4.2005,   -0.5,  -1.31,      74,  22)
                .withVertex(-4.2005,  -6.75,  -1.31,      74,  28)
            .createFace()
            .startFaceCalcNormal()
                .withVertex(-4.6173,       0,  0.0266,      75,  22)
                .withVertex(-4.2005,    -0.5,   -1.31,      74,  22)
                .withVertex(-4.2005,   -6.75,   -1.31,      74,  28)
                .withVertex(-4.6173,    -6.4,  0.0266,      75,  28)
            .createFace()
        .buildCube().addCube(faceRightNew);

        faceLeftNew = new ModelRenderer(this);
        faceLeftNew.setPos(4.2F, -6.4F, 1.3F);
        headpiece.addChild(faceLeftNew);

        new MeshModelBox.Builder(true, this)
            .startFaceCalcNormal()
                .withVertex( 4.2005,       0,  0.0266,     85,  22)
                .withVertex( 4.2005,    -0.5,   -1.31,     85,  21)
                .withVertex(      0,       0,       0,     81,  21)
            .createFace()
            .startFaceCalcNormal()
                .withVertex( 4.2005,   -6.75,   -1.31,     89,  22)
                .withVertex( 4.2005,    -6.4,  0.0266,     89,  21)
                .withVertex(      0,    -6.4,       0,     85,  22)
            .createFace()
            .startFace(new Vector3f(0.5f, 0, -0.86602540378f))
                .withVertex( 4.2005,    -0.5,   -1.31,     85,  22)
                .withVertex( 4.2005,   -6.75,   -1.31,     85,  28)
                .withVertex(      0,       0,       0,     81,  22)
                .withVertex(      0,    -6.4,       0,     81,  28)
            .createFace()
            .startFaceCalcNormal()
                .withVertex( 4.6173,       0,  0.0266,     85,  22)
                .withVertex( 4.6173,    -6.4,  0.0266,     85,  28)
                .withVertex( 4.2005,   -6.75,   -1.31,     86,  28)
                .withVertex( 4.2005,    -0.5,   -1.31,     86,  22)
            .createFace()
        .buildCube().addCube(faceLeftNew);

        heartSmallHead = new ModelRenderer(this);
        heartSmallHead.setPos(0.0F, 0.55F, -4.0F);
        head.addChild(heartSmallHead);

        smallHeartCube4 = new ModelRenderer(this);
        smallHeartCube4.setPos(0.0F, 0.0F, 0.0F);
        heartSmallHead.addChild(smallHeartCube4);
        setRotationAngle(smallHeartCube4, 0.0F, 0.0F, -0.7854F);
        smallHeartCube4.texOffs(4, 4).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, -0.2F, false);

        smallHeartCube5 = new ModelRenderer(this);
        smallHeartCube5.setPos(0.3F, -0.3F, 0.0F);
        heartSmallHead.addChild(smallHeartCube5);
        setRotationAngle(smallHeartCube5, 0.0F, 0.0F, -0.7854F);
        smallHeartCube5.texOffs(4, 6).addBox(0.175F, -1.0F, -0.5F, 0.925F, 1.0F, 1.0F, -0.2F, false);

        smallHeartCube6 = new ModelRenderer(this);
        smallHeartCube6.setPos(-0.3F, -0.3F, 0.0F);
        heartSmallHead.addChild(smallHeartCube6);
        setRotationAngle(smallHeartCube6, 0.0F, 0.0F, -0.7854F);
        smallHeartCube6.texOffs(0, 6).addBox(0.0F, -1.1F, -0.5F, 1.0F, 0.925F, 1.0F, -0.2F, false);

        body = new ModelRenderer(this);
        body.setPos(0.0F, 0.0F, 0.0F);

        upperPart = new ModelRenderer(this);
        upperPart.setPos(0.0F, 12.0F, 0.0F);
        body.addChild(upperPart);

        torso = new ModelRenderer(this);
        torso.setPos(0.0F, -12.0F, 0.0F);
        upperPart.addChild(torso);
        torso.texOffs(0, 64).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.0F, false);
        torso.texOffs(0, 48).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.1F, false);
        torso.texOffs(20, 64).addBox(-3.5F, 1.1F, -2.0F, 7.0F, 3.0F, 1.0F, 0.4F, false);
        torso.texOffs(24, 73).addBox(-2.5F, 4.0F, -2.3F, 5.0F, 6.0F, 1.0F, 0.0F, false);
        torso.texOffs(9, 80).addBox(0.6F, 1.0F, 2.0F, 2.0F, 5.0F, 2.0F, 0.1F, true);
        torso.texOffs(0, 80).addBox(-2.6F, 1.0F, 2.0F, 2.0F, 5.0F, 2.0F, 0.1F, false);

        for (int i = 0; i < leftCable.length; i++) {
            leftCable[i] = new CableSegment(this);
            torso.addChild(leftCable[i]);
            rightCable[i] = new CableSegment(this);
            torso.addChild(rightCable[i]);
        }

        beltRight = new ModelRenderer(this);
        beltRight.setPos(-2.0F, 10.35F, 0.0F);
        torso.addChild(beltRight);
        setRotationAngle(beltRight, 0.0F, 0.0F, 0.1309F);
        beltRight.texOffs(64, 74).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, 0.13F, false);

        beltLeft = new ModelRenderer(this);
        beltLeft.setPos(2.0F, 10.35F, 0.0F);
        torso.addChild(beltLeft);
        setRotationAngle(beltLeft, 0.0F, 0.0F, -0.1309F);
        beltLeft.texOffs(80, 74).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, 0.13F, false);

        strapLeft = new ModelRenderer(this);
        strapLeft.setPos(2.65F, 10.0F, 0.0F);
        torso.addChild(strapLeft);
        setRotationAngle(strapLeft, 0.0F, 0.0F, 0.0611F);
        strapLeft.texOffs(50, 65).addBox(-1.35F, -10.1F, -2.5F, 2.0F, 10.0F, 5.0F, 0.0F, true);

        strapRight = new ModelRenderer(this);
        strapRight.setPos(-2.3F, 10.0F, 0.0F);
        torso.addChild(strapRight);
        setRotationAngle(strapRight, 0.0F, 0.0F, -0.0611F);
        strapRight.texOffs(36, 65).addBox(-1.0F, -10.1F, -2.5F, 2.0F, 10.0F, 5.0F, 0.0F, false);

        heartLargeAbdomen = new ModelRenderer(this);
        heartLargeAbdomen.setPos(0.0F, 11.5F, -2.0F);
        torso.addChild(heartLargeAbdomen);

        largeHeartCube1 = new ModelRenderer(this);
        largeHeartCube1.setPos(0.0F, 2.0F, 0.25F);
        heartLargeAbdomen.addChild(largeHeartCube1);
        setRotationAngle(largeHeartCube1, 0.0F, 0.0F, 0.7854F);
        largeHeartCube1.texOffs(28, 81).addBox(-1.0F, -2.0F, -0.5F, 1.0F, 0.5F, 0.0F, 0.25F, false);

        largeHeartCube2 = new ModelRenderer(this);
        largeHeartCube2.setPos(0.0F, 2.0F, 0.25F);
        heartLargeAbdomen.addChild(largeHeartCube2);
        setRotationAngle(largeHeartCube2, 0.0F, 0.0F, -0.7854F);
        largeHeartCube2.texOffs(25, 81).addBox(0.0F, -2.0F, -0.5F, 1.0F, 0.5F, 0.0F, 0.25F, false);

        largeHeartCube3 = new ModelRenderer(this);
        largeHeartCube3.setPos(0.0F, 2.0F, 0.25F);
        heartLargeAbdomen.addChild(largeHeartCube3);
        setRotationAngle(largeHeartCube3, 0.0F, 0.0F, -0.7854F);
        largeHeartCube3.texOffs(22, 81).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 0.0F, 0.25F, false);

        heartSmallAbdomen = new ModelRenderer(this);
        heartSmallAbdomen.setPos(0.0F, 11.3F, -2.05F);
        torso.addChild(heartSmallAbdomen);

        smallHeartCube1 = new ModelRenderer(this);
        smallHeartCube1.setPos(0.0F, 0.0F, 0.0F);
        heartSmallAbdomen.addChild(smallHeartCube1);
        setRotationAngle(smallHeartCube1, 0.0F, 0.0F, -0.7854F);
        smallHeartCube1.texOffs(17, 82).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, -0.2F, false);

        smallHeartCube2 = new ModelRenderer(this);
        smallHeartCube2.setPos(0.3F, -0.3F, 0.0F);
        heartSmallAbdomen.addChild(smallHeartCube2);
        setRotationAngle(smallHeartCube2, 0.0F, 0.0F, -0.7854F);
        smallHeartCube2.texOffs(17, 80).addBox(0.175F, -1.0F, -0.5F, 0.825F, 1.0F, 1.0F, -0.2F, false);

        smallHeartCube3 = new ModelRenderer(this);
        smallHeartCube3.setPos(-0.3F, -0.3F, 0.0F);
        heartSmallAbdomen.addChild(smallHeartCube3);
        setRotationAngle(smallHeartCube3, 0.0F, 0.0F, -0.7854F);
        smallHeartCube3.texOffs(17, 85).addBox(0.0F, -1.0F, -0.5F, 1.0F, 0.825F, 1.0F, -0.2F, false);

        leftArm = convertLimb(new ModelRenderer(this));
        leftArm.setPos(6.0F, -10.0F, 0.0F);
        upperPart.addChild(leftArm);
        leftArm.texOffs(32, 108).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.0F, false);
        leftArm.texOffs(53,  95).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 6.0F, 4.0F, 0.1F, true);
        leftArm.texOffs(48, 110).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 3.0F, 4.0F, 0.25F, true);
        leftArm.texOffs(48, 105).addBox(-2.0F, 3.0F, -2.0F, 4.0F, 1.0F, 4.0F, 0.075F, true);

        heartLeftArm = new ModelRenderer(this);
        heartLeftArm.setPos(0.0F, 3.8F, 1.8F);
        leftArm.addChild(heartLeftArm);

        heartCube4 = new ModelRenderer(this);
        heartCube4.setPos(0.0F, 0.0F, 0.0F);
        heartLeftArm.addChild(heartCube4);
        setRotationAngle(heartCube4, 0.0F, 0.0F, -0.7854F);
        heartCube4.texOffs(48, 119).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, -0.05F, false);

        heartCube5 = new ModelRenderer(this);
        heartCube5.setPos(0.5F, -0.5F, 0.0F);
        heartLeftArm.addChild(heartCube5);
        setRotationAngle(heartCube5, 0.0F, 0.0F, -0.7854F);
        heartCube5.texOffs(44, 120).addBox(0.19F, -1.0F, -0.5F, 0.81F, 1.0F, 1.0F, -0.05F, false);

        heartCube6 = new ModelRenderer(this);
        heartCube6.setPos(-0.5F, -0.5F, 0.0F);
        heartLeftArm.addChild(heartCube6);
        setRotationAngle(heartCube6, 0.0F, 0.0F, -0.7854F);
        heartCube6.texOffs(48, 121).addBox(0.0F, -1.0F, -0.5F, 1.0F, 0.81F, 1.0F, -0.05F, false);

        leftArmJoint = new ModelRenderer(this);
        leftArmJoint.setPos(0.0F, 4.0F, 0.0F);
        leftArm.addChild(leftArmJoint);
        leftArmJoint.texOffs(32, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, -0.1F, true);

        leftForeArm = new ModelRenderer(this);
        leftForeArm.setPos(0.0F, 4.0F, 0.0F);
        leftArm.addChild(leftForeArm);
        leftForeArm.texOffs(32, 118).addBox(-2.0F,  0.0F, -2.0F, 4.0F, 6.0F, 4.0F, -0.001F, true);
        leftForeArm.texOffs(48, 105).addBox(-2.0F,  3.1F, -2.0F, 4.0F, 1.0F, 4.0F,  0.075F, true);
        leftForeArm.texOffs(48, 119).addBox(-2.0F, -0.4F, -2.0F, 4.0F, 4.0F, 4.0F,   0.15F, true);
        leftForeArm.texOffs(32,  96).addBox( 0.9F,  2.7F, -1.5F, 2.0F, 3.0F, 3.0F,   -0.6F, true);
        leftForeArm.texOffs(42,  97).addBox( 1.5F,  5.1F, -2.0F, 1.0F, 1.0F, 4.0F,   -0.2F, true);

        rightArm = convertLimb(new ModelRenderer(this));
        rightArm.setPos(-6.0F, -10.0F, 0.0F);
        upperPart.addChild(rightArm);
        rightArm.texOffs(0,  108).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 6.0F,  4.0F,   0.0F, false);
        rightArm.texOffs(18,  87).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 6.0F,  4.0F,   0.1F, false);
        rightArm.texOffs(16, 110).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 3.0F,  4.0F,  0.25F, false);
        rightArm.texOffs(16, 105).addBox(-2.0F,  3.0F, -2.0F, 4.0F, 1.0F,  4.0F, 0.075F, false);

        heartRightArm = new ModelRenderer(this);
        heartRightArm.setPos(0.0F, 3.8F, 1.8F);
        rightArm.addChild(heartRightArm);

        heartCube1 = new ModelRenderer(this);
        heartCube1.setPos(0.0F, 0.0F, 0.0F);
        heartRightArm.addChild(heartCube1);
        setRotationAngle(heartCube1, 0.0F, 0.0F, -0.7854F);
        heartCube1.texOffs(16, 119).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, -0.05F, false);

        heartCube2 = new ModelRenderer(this);
        heartCube2.setPos(0.5F, -0.5F, 0.0F);
        heartRightArm.addChild(heartCube2);
        setRotationAngle(heartCube2, 0.0F, 0.0F, -0.7854F);
        heartCube2.texOffs(12, 120).addBox(0.19F, -1.0F, -0.5F, 0.81F, 1.0F, 1.0F, -0.05F, false);

        heartCube3 = new ModelRenderer(this);
        heartCube3.setPos(-0.5F, -0.5F, 0.0F);
        heartRightArm.addChild(heartCube3);
        setRotationAngle(heartCube3, 0.0F, 0.0F, -0.7854F);
        heartCube3.texOffs(16, 121).addBox(0.0F, -1.0F, -0.5F, 1.0F, 0.81F, 1.0F, -0.05F, false);

        rightArmJoint = new ModelRenderer(this);
        rightArmJoint.setPos(0.0F, 4.0F, 0.0F);
        rightArm.addChild(rightArmJoint);
        rightArmJoint.texOffs(0, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, -0.1F, false);

        rightForeArm = new ModelRenderer(this);
        rightForeArm.setPos(0.0F, 4.0F, 0.0F);
        rightArm.addChild(rightForeArm);
        rightForeArm.texOffs(0,  118).addBox(-2.0F,  0.0F, -2.0F, 4.0F, 6.0F, 4.0F, -0.001F, false);
        rightForeArm.texOffs(16, 105).addBox(-2.0F,  3.1F, -2.0F, 4.0F, 1.0F, 4.0F,  0.075F, false);
        rightForeArm.texOffs(16, 119).addBox(-2.0F, -0.4F, -2.0F, 4.0F, 4.0F, 4.0F,   0.15F, false);
        rightForeArm.texOffs(0,   96).addBox(-2.9F,  2.7F, -1.5F, 2.0F, 3.0F, 3.0F,   -0.6F, false);
        rightForeArm.texOffs(10,  97).addBox(-2.5F,  5.1F, -2.0F, 1.0F, 1.0F, 4.0F,   -0.2F, false);

        leftLeg = convertLimb(new ModelRenderer(this));
        leftLeg.setPos(1.9F, 12.0F, 0.0F);
        body.addChild(leftLeg);
        leftLeg.texOffs(96,  108).addBox(-2.0F,   0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.0F, false);
        leftLeg.texOffs(112,  99).addBox(-2.0F,   0.0F, -2.0F, 4.0F, 5.0F, 4.0F, 0.2F, false);
        leftLeg.texOffs(112, 108).addBox( 1.8F, -1.75F, -1.5F, 1.0F, 3.0F, 3.0F, 0.0F, true);

        heartRightLeg = new ModelRenderer(this);
        heartRightLeg.setPos(0.0F, 6.0F, -1.8F);
        leftLeg.addChild(heartRightLeg);

        heartCube10 = new ModelRenderer(this);
        heartCube10.setPos(0.0F, 0.05F, 0.0F);
        heartRightLeg.addChild(heartCube10);
        setRotationAngle(heartCube10, 0.0F, 0.0F, -0.7854F);
        heartCube10.texOffs(96, 120).addBox(0.0F, -1.05F, -0.5F, 1.0F, 1.0F, 1.0F, -0.05F, false);

        heartCube11 = new ModelRenderer(this);
        heartCube11.setPos(0.5F, -0.45F, 0.0F);
        heartRightLeg.addChild(heartCube11);
        setRotationAngle(heartCube11, 0.0F, 0.0F, -0.7854F);
        heartCube11.texOffs(92, 120).addBox(0.19F, -1.05F, -0.5F, 0.81F, 1.0F, 1.0F, -0.05F, false);

        heartCube12 = new ModelRenderer(this);
        heartCube12.setPos(-0.5F, -0.45F, 0.0F);
        heartRightLeg.addChild(heartCube12);
        setRotationAngle(heartCube12, 0.0F, 0.0F, -0.7854F);
        heartCube12.texOffs(92, 118).addBox(0.0F, -1.05F, -0.5F, 1.0F, 0.81F, 1.0F, -0.05F, false);

        leftLegJoint = new ModelRenderer(this);
        leftLegJoint.setPos(0.0F, 6.0F, 0.0F);
        leftLeg.addChild(leftLegJoint);
        leftLegJoint.texOffs(96, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, -0.1F, true);

        leftLowerLeg = new ModelRenderer(this);
        leftLowerLeg.setPos(0.0F, 6.0F, 0.0F);
        leftLeg.addChild(leftLowerLeg);
        leftLowerLeg.texOffs(96,  118).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, -0.001F, false);
        leftLowerLeg.texOffs(112, 118).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F,    0.2F, false);

        rightLeg = convertLimb(new ModelRenderer(this));
        rightLeg.setPos(-1.9F, 12.0F, 0.0F);
        body.addChild(rightLeg);
        rightLeg.texOffs(64, 108).addBox(-2.0F,   0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.0F, false);
        rightLeg.texOffs(80,  99).addBox(-2.0F,   0.0F, -2.0F, 4.0F, 5.0F, 4.0F, 0.2F, false);
        rightLeg.texOffs(80, 108).addBox(-2.8F, -1.25F, -1.5F, 1.0F, 3.0F, 3.0F, 0.0F, false);

        heartLeftLeg = new ModelRenderer(this);
        heartLeftLeg.setPos(0.0F, 6.0F, -1.8F);
        rightLeg.addChild(heartLeftLeg);

        heartCube7 = new ModelRenderer(this);
        heartCube7.setPos(0.0F, 0.05F, 0.0F);
        heartLeftLeg.addChild(heartCube7);
        setRotationAngle(heartCube7, 0.0F, 0.0F, -0.7854F);
        heartCube7.texOffs(64, 120).addBox(0.0F, -1.05F, -0.5F, 1.0F, 1.0F, 1.0F, -0.05F, false);

        heartCube8 = new ModelRenderer(this);
        heartCube8.setPos(0.5F, -0.45F, 0.0F);
        heartLeftLeg.addChild(heartCube8);
        setRotationAngle(heartCube8, 0.0F, 0.0F, -0.7854F);
        heartCube8.texOffs(60, 120).addBox(0.19F, -1.05F, -0.5F, 0.81F, 1.0F, 1.0F, -0.05F, false);

        heartCube9 = new ModelRenderer(this);
        heartCube9.setPos(-0.5F, -0.45F, 0.0F);
        heartLeftLeg.addChild(heartCube9);
        setRotationAngle(heartCube9, 0.0F, 0.0F, -0.7854F);
        heartCube9.texOffs(60, 118).addBox(0.0F, -1.05F, -0.5F, 1.0F, 0.81F, 1.0F, -0.05F, false);

        rightLegJoint = new ModelRenderer(this);
        rightLegJoint.setPos(0.0F, 6.0F, 0.0F);
        rightLeg.addChild(rightLegJoint);
        rightLegJoint.texOffs(64, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, -0.1F, false);

        rightLowerLeg = new ModelRenderer(this);
        rightLowerLeg.setPos(0.0F, 6.0F, 0.0F);
        rightLeg.addChild(rightLowerLeg);
        rightLowerLeg.texOffs(64, 118).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, -0.001F, false);
        rightLowerLeg.texOffs(80, 118).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F,    0.2F, false);
    }

    @Override
    protected RotationAngle[][] initSummonPoseRotations() {
        return new RotationAngle[][] {
        new RotationAngle[] {
                    RotationAngle.fromDegrees(head,                10F,      0.0F,       0.0F),
                    RotationAngle.fromDegrees(body,              -7.5F,      0.0F,       0.0F),
                    RotationAngle.fromDegrees(upperPart,          0.0F,      0.0F,       0.0F),
                    RotationAngle.fromDegrees(leftArm,      -95.32024F, 60.25015F, -77.70242F),
                    RotationAngle.fromDegrees(leftForeArm,  -29.51816F,  4.75113F,  11.57518F),
                    RotationAngle.fromDegrees(rightArm,     -76.44906F, -62.3513F,  68.35546F),
                    RotationAngle.fromDegrees(rightForeArm, -44.31282F, -8.80348F,  -8.90928F),
                    RotationAngle.fromDegrees(leftLeg,             15F,      0.0F,      -7.5F),
                    RotationAngle.fromDegrees(leftLowerLeg,       7.5F,      0.0F,       0.0F),
                    RotationAngle.fromDegrees(rightLeg,          12.5F,      0.0F,        10F),
                    RotationAngle.fromDegrees(rightLowerLeg, 12.38671F, -1.59356F,   0.39358F)
            },
            new RotationAngle[] {
                    RotationAngle.fromDegrees(head,                15F,       0.0F,      0.0F),
                    RotationAngle.fromDegrees(body,               0.0F,       0.0F,      0.0F),
                    RotationAngle.fromDegrees(upperPart,          0.0F,       0.0F,      0.0F),
                    RotationAngle.fromDegrees(leftArm,            0.0F,       0.0F,      -20F),
                    RotationAngle.fromDegrees(leftForeArm,  -14.46169F,  30.24394F,  7.03197F),
                    RotationAngle.fromDegrees(rightArm,           0.0F,       0.0F,       20F),
                    RotationAngle.fromDegrees(rightForeArm, -16.47027F, -24.09293F, -10.6183F),
                    RotationAngle.fromDegrees(leftLeg,            0.0F,       0.0F,       -5F),
                    RotationAngle.fromDegrees(leftLowerLeg,        15F,       0.0F,      0.0F),
                    RotationAngle.fromDegrees(rightLeg,           0.0F,       0.0F,        5F),
                    RotationAngle.fromDegrees(rightLowerLeg,     12.5F,       0.0F,      0.0F)
            },
            new RotationAngle[] {
                    RotationAngle.fromDegrees(head,            -27.5F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(body,                5F,       -20F,       0.0F),
                    RotationAngle.fromDegrees(upperPart,         -10F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(heartLargeAbdomen, -20F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(leftArm,     -43.97549F, -65.19239F,   0.91047F),
                    RotationAngle.fromDegrees(leftForeArm,       -25F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(rightArm,    -44.46244F,  59.75363F,  -7.27583F),
                    RotationAngle.fromDegrees(rightForeArm,      -35F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(leftLeg,      -5.67422F, -21.63647F, -11.85891F),
                    RotationAngle.fromDegrees(leftLowerLeg,     37.5F,       0.0F,       0.0F),
                    RotationAngle.fromDegrees(rightLeg,     -2.57561F,  14.76769F,   9.33832F),
                    RotationAngle.fromDegrees(rightLowerLeg,      40F,       0.0F,       0.0F)
            }
        };
    }

    private static float[] rotationMatrix(float xRot, float yRot, float zRot) {
        float cx = MathHelper.cos(xRot), sx = MathHelper.sin(xRot);
        float cy = MathHelper.cos(yRot), sy = MathHelper.sin(yRot);
        float cz = MathHelper.cos(zRot), sz = MathHelper.sin(zRot);
        return new float[] {
                cy * cz, cz * sx * sy - cx * sz, cx * cz * sy + sx * sz,
                cy * sz, cx * cz + sx * sy * sz, cx * sy * sz - cz * sx,
                -sy,     cy * sx,                cx * cy
        };
    }

    private static float[] multiply(float[] a, float[] b) {
        float[] result = new float[9];
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                float sum = 0.0F;
                for (int i = 0; i < 3; i++) {
                    sum += a[row + i * 3] * b[i + column * 3];
                }
                result[row + column * 3] = sum;
            }
        }
        return result;
    }

    private ModelPose<OTWEntity> withHeadFollowingCursor(ModelPose<OTWEntity> pose, float headXOffsetDeg) {
        pose.setAdditionalAnim((rotationAmount, entity, ticks, yRotOffsetRad, xRotRad) -> {
            if (rotationAmount <= 0.0F) {
                return;
            }
            head.yRot = MathUtil.rotLerpRad(rotationAmount, head.yRot, yRotOffsetRad);
            head.xRot = MathUtil.rotLerpRad(rotationAmount, head.xRot,
                    xRotRad + headXOffsetDeg * MathUtil.DEG_TO_RAD);
        });
        return pose;
    }

    private static final float UPPER_PART_Y = 12.0F;
    private static final float BLOCK_DROP_ROOT_Y = 4.0F;

    @Override
    public void setVisibility(OTWEntity entity, VisibilityMode mode, boolean obstructsView, boolean standFirstPersonRender) {
        super.setVisibility(entity, mode, obstructsView, standFirstPersonRender);
        Minecraft mc = Minecraft.getInstance();
        if (entity == null || entity.getStandPose() != OTWKickBarrage.KICK_BARRAGE) {
            return;
        }
        boolean armsOnly = entity.isArmsOnlyMode();
        boolean userFirstPerson = mc.player != null && entity.getUser() == mc.player
                && mc.getCameraEntity() == mc.player && mc.options.getCameraType().isFirstPerson();
        if (!armsOnly && !(userFirstPerson && obstructsView)) {
            return;
        }
        IStandPower power = entity.getUserPower();
        boolean hasLegs = power == null
                || power.getStandInstance().map(stand -> stand.hasPart(StandPart.LEGS)).orElse(true);
        boolean hasArms = power == null
                || power.getStandInstance().map(stand -> stand.hasPart(StandPart.ARMS)).orElse(true);
        boolean outline = mode.isInverted && !armsOnly;
        if (armsOnly) {
            head.visible = false;
            torso.visible = false;
        }
        getArm(HandSide.LEFT).visible = outline && hasArms;
        getArm(HandSide.RIGHT).visible = outline && hasArms;
        getLeg(HandSide.LEFT).visible = !mode.isInverted && !armsOnly && hasLegs;
        getLeg(HandSide.RIGHT).visible = !mode.isInverted && hasLegs;
    }

    @Override
    public void setupAnim(OTWEntity entity, float walkAnimPos, float walkAnimSpeed, float ticks,
            float yRotationOffset, float xRotation) {
        head.x = 0.0F;
        head.y = 0.0F;
        head.z = 0.0F;
        super.setupAnim(entity, walkAnimPos, walkAnimSpeed, ticks, yRotationOffset, xRotation);

        if (entity != null && root != null && entity.getStandPose() == StandPose.HEAVY_ATTACK_FINISHER) {
            applyFinisherFlip();
            if (entity.getCurrentTaskPhase().orElse(null) == StandEntityAction.Phase.RECOVERY) {
                seatHeadOnNeck();
            }
            else {
                weldHeadToChest();
            }
        }

        if (entity != null && entity.getStandPose() == StandPose.BLOCK && root != null) {
            root.y += BLOCK_DROP_ROOT_Y;
        }

        if (entity != null && entity.getStandPose() == OTWKickBarrage.KICK_BARRAGE) {
            applyKickBarrageStance(entity);
        }

        if (entity == null || entity.getStandPose() != StandPose.HEAVY_ATTACK_FINISHER) {
            seatHeadOnNeck();
        }
        updateCable(leftCable, 1.0F);
        updateCable(rightCable, -1.0F);
    }

    private static float[] transform(float[] matrix, float x, float y, float z) {
        return new float[] {
                matrix[0] * x + matrix[1] * y + matrix[2] * z,
                matrix[3] * x + matrix[4] * y + matrix[5] * z,
                matrix[6] * x + matrix[7] * y + matrix[8] * z
        };
    }

    private static final class CableSegment extends ModelRenderer {
        private final ModelRenderer mesh;
        private float length = 1.0F;

        private CableSegment(OTWModel model) {
            super(model);
            mesh = new ModelRenderer(model);
            MeshModelBox.Builder builder = new MeshModelBox.Builder(false, model);
            for (int i = 0; i < 8; i++) {
                double a = -Math.PI * 2.0D * i / 8.0D;
                double b = -Math.PI * 2.0D * (i + 1) / 8.0D;
                double middle = (a + b) * 0.5D;
                builder.startFace(new Vector3f((float) Math.cos(middle), 0.0F, (float) Math.sin(middle)))
                        .withVertex(Math.cos(a), -0.5D, Math.sin(a), 112.25D, 32.25D)
                        .withVertex(Math.cos(b), -0.5D, Math.sin(b), 119.75D, 32.25D)
                        .withVertex(Math.cos(a),  0.5D, Math.sin(a), 112.25D, 39.75D)
                        .withVertex(Math.cos(b),  0.5D, Math.sin(b), 119.75D, 39.75D)
                        .createFace();
                builder.startFace(new Vector3f(0.0F, -1.0F, 0.0F))
                        .withVertex(0.0D, -0.5D, 0.0D, 116.0D, 36.0D)
                        .withVertex(Math.cos(b), -0.5D, Math.sin(b), 116.0D, 36.0D)
                        .withVertex(Math.cos(a), -0.5D, Math.sin(a), 116.0D, 36.0D)
                        .createFace();
                builder.startFace(new Vector3f(0.0F, 1.0F, 0.0F))
                        .withVertex(0.0D, 0.5D, 0.0D, 116.0D, 36.0D)
                        .withVertex(Math.cos(a), 0.5D, Math.sin(a), 116.0D, 36.0D)
                        .withVertex(Math.cos(b), 0.5D, Math.sin(b), 116.0D, 36.0D)
                        .createFace();
            }
            builder.buildCube().addCube(mesh);
        }

        @Override
        public void render(MatrixStack matrixStack, IVertexBuilder buffer, int light, int overlay,
                float red, float green, float blue, float alpha) {
            if (!visible) {
                return;
            }
            matrixStack.pushPose();
            translateAndRotate(matrixStack);
            matrixStack.scale(0.55F, length, 0.55F);
            mesh.render(matrixStack, buffer, light, overlay, red, green, blue, alpha);
            matrixStack.popPose();
        }
    }

    private static float[] toLocal(ModelRenderer part, float[] point) {
        float[] rotation = rotationMatrix(part.xRot, part.yRot, part.zRot);
        float x = point[0] - part.x;
        float y = point[1] - part.y;
        float z = point[2] - part.z;
        return new float[] {
                rotation[0] * x + rotation[3] * y + rotation[6] * z,
                rotation[1] * x + rotation[4] * y + rotation[7] * z,
                rotation[2] * x + rotation[5] * y + rotation[8] * z
        };
    }

    private float[] headPointInTorso(float x, float y, float z) {
        float[] point = transform(rotationMatrix(head.xRot, head.yRot, head.zRot), x, y, z);
        point[0] += head.x;
        point[1] += head.y;
        point[2] += head.z;
        return toLocal(torso, toLocal(upperPart, toLocal(body, point)));
    }

    private void updateCable(CableSegment[] segments, float side) {
        float[] start = {side * 1.6F, 1.2F, 3.5F};
        float[] startControl = {side * 1.6F, -1.4F, 3.5F};
        float[] headBend = headPointInTorso(side * 4.8F, -1.4F, 3.8F);
        float[] headSide = headPointInTorso(side * 4.8F, -1.4F, 1.4F);
        float[] torsoBend = {side * 4.8F, -1.4F, 3.8F};
        float[] bend = new float[3];
        float[] rearControl = new float[3];
        float[] sideControl = new float[3];
        for (int axis = 0; axis < 3; axis++) {
            bend[axis] = torsoBend[axis] * 0.6F + headBend[axis] * 0.4F;
            float tangent = (headSide[axis] - headBend[axis]) * 0.4F
                    + (axis == 2 ? -2.4F * 0.6F : 0.0F);
            rearControl[axis] = bend[axis] - tangent;
            sideControl[axis] = bend[axis] + tangent;
        }
        float[] lowerControl = headPointInTorso(side * 4.2F, -0.8F, -1.3F);
        float[] end = headPointInTorso(side * 3.55F, -3.5F, -2.2F);
        float[] previous = start;
        for (int i = 0; i < segments.length; i++) {
            float position = (i + 1.0F) / segments.length;
            float t = position <= 0.5F ? position * 2.0F : (position - 0.5F) * 2.0F;
            float inverse = 1.0F - t;
            float[] first = position <= 0.5F ? start : bend;
            float[] firstControl = position <= 0.5F ? startControl : sideControl;
            float[] secondControl = position <= 0.5F ? rearControl : lowerControl;
            float[] last = position <= 0.5F ? bend : end;
            float[] next = new float[3];
            for (int axis = 0; axis < 3; axis++) {
                next[axis] = inverse * inverse * inverse * first[axis]
                        + 3.0F * inverse * inverse * t * firstControl[axis]
                        + 3.0F * inverse * t * t * secondControl[axis] + t * t * t * last[axis];
            }
            float dx = next[0] - previous[0];
            float dy = next[1] - previous[1];
            float dz = next[2] - previous[2];
            CableSegment segment = segments[i];
            segment.length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz) + 0.2F;
            segment.setPos((previous[0] + next[0]) * 0.5F,
                    (previous[1] + next[1]) * 0.5F, (previous[2] + next[2]) * 0.5F);
            segment.xRot = (float) Math.atan2(dz, Math.sqrt(dx * dx + dy * dy));
            segment.yRot = 0.0F;
            segment.zRot = (float) Math.atan2(-dx, dy);
            previous = next;
        }
    }

    private static void setRotationFromMatrix(ModelRenderer part, float[] matrix) {
        part.xRot = (float) Math.atan2(matrix[7], matrix[8]);
        part.yRot = (float) Math.atan2(-matrix[6],
                Math.sqrt(matrix[7] * matrix[7] + matrix[8] * matrix[8]));
        part.zRot = (float) Math.atan2(matrix[3], matrix[0]);
    }

    private void weldHeadToChest() {
        float[] bodyMatrix = rotationMatrix(body.xRot, body.yRot, body.zRot);
        float[] upperMatrix = rotationMatrix(upperPart.xRot, upperPart.yRot, upperPart.zRot);
        float[] headMatrix = multiply(bodyMatrix,
                multiply(upperMatrix, rotationMatrix(head.xRot, head.yRot, head.zRot)));
        setRotationFromMatrix(head, headMatrix);

        float[] neck = neckPoint(bodyMatrix, upperMatrix);
        head.x = neck[0];
        head.y = neck[1];
        head.z = neck[2];
    }

    private float[] neckPoint(float[] bodyMatrix, float[] upperMatrix) {
        float[] neckOffset = transform(upperMatrix, 0.0F, -UPPER_PART_Y, 0.0F);
        neckOffset[1] += UPPER_PART_Y;
        return transform(bodyMatrix, neckOffset[0], neckOffset[1], neckOffset[2]);
    }

    private void seatHeadOnNeck() {
        float[] neck = neckPoint(rotationMatrix(body.xRot, body.yRot, body.zRot),
                rotationMatrix(upperPart.xRot, upperPart.yRot, upperPart.zRot));
        head.x = neck[0];
        head.y = neck[1];
        head.z = neck[2];
    }

    private static final float KICK_BARRAGE_LIFT = 3.0F;

    private void applyKickBarrageStance(OTWEntity entity) {
        if (root == null) {
            return;
        }
        root.y -= KICK_BARRAGE_LIFT;
    }

    private static final float FINISHER_JUMP_HEIGHT = 6.0F;

    private void applyFinisherFlip() {
        if (root == null) {
            return;
        }
        float chestY = torso.y + UPPER_PART_Y;
        root.y += chestY * (1.0F - MathHelper.cos(body.xRot));
        root.y -= FINISHER_JUMP_HEIGHT * Math.abs(MathHelper.sin(body.xRot));
    }

    private static RotationAngle[] concat(RotationAngle[] first, RotationAngle[] second) {
        RotationAngle[] result = new RotationAngle[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    @Override
    protected void initActionPoses() {

        ModelPose<OTWEntity> timeStopPose025 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 22.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -22.86391F, -8.09319F, -35.00787F),
                RotationAngle.fromDegrees(rightArm, -14.65807F, 8.17874F, 48.15518F),
                RotationAngle.fromDegrees(leftForeArm, -59.67536F, 0.17945F, 23.44785F),
                RotationAngle.fromDegrees(rightForeArm, -54.85241F, 3.74423F, -34.28456F),
                RotationAngle.fromDegrees(leftLeg, -27.5F, -12.5F, 0.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 57.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -25.85102F, 12.12977F, 7.25526F),
                RotationAngle.fromDegrees(rightLowerLeg, 47.5F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose833 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 27.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 15.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -79.06668F, 61.06259F, -55.38694F),
                RotationAngle.fromDegrees(rightArm, -37.41832F, -52.70226F, 10.24444F),
                RotationAngle.fromDegrees(leftForeArm, -66.90671F, 18.80554F, -13.26862F),
                RotationAngle.fromDegrees(rightForeArm, -76.13519F, -27.27909F, 33.82676F),
                RotationAngle.fromDegrees(leftLeg, -104.81015F, -3.12091F, -6.91253F),
                RotationAngle.fromDegrees(leftLowerLeg, 112.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -102.97557F, 10.26802F, 2.3981F),
                RotationAngle.fromDegrees(rightLowerLeg, 92.5F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose090 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 24.4991F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 11.9991F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -110.27016F, -4.52553F, -100.38094F),
                RotationAngle.fromDegrees(rightArm, -110.3689F, 5.43728F, 100.28258F),
                RotationAngle.fromDegrees(leftForeArm, -64.54235F, 15.78735F, -8.40317F),
                RotationAngle.fromDegrees(rightForeArm, -73.44456F, -23.87705F, 27.97909F),
                RotationAngle.fromDegrees(leftLeg, -78.85893F, -5.93319F, -10.35169F),
                RotationAngle.fromDegrees(leftLowerLeg, 86.4922F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -78.26729F, 10.03421F, 6.45318F),
                RotationAngle.fromDegrees(rightLowerLeg, 79.4961F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose100 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 20.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 7.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -68.39511F, -25.76581F, -95.09812F),
                RotationAngle.fromDegrees(rightArm, -75.89507F, 29.73466F, 97.35383F),
                RotationAngle.fromDegrees(leftForeArm, -60.99759F, 11.26233F, -1.10864F),
                RotationAngle.fromDegrees(rightForeArm, -69.41062F, -18.77654F, 19.21197F),
                RotationAngle.fromDegrees(leftLeg, -39.95155F, -10.1495F, -15.50784F),
                RotationAngle.fromDegrees(leftLowerLeg, 47.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -41.22339F, 9.68368F, 12.53277F),
                RotationAngle.fromDegrees(rightLowerLeg, 60.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose115 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, -6.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -5.58254F, -57.62624F, -87.1739F),
                RotationAngle.fromDegrees(rightArm, -24.18432F, 66.18072F, 92.96071F),
                RotationAngle.fromDegrees(leftForeArm, -55.68044F, 4.4748F, 9.83316F),
                RotationAngle.fromDegrees(rightForeArm, -63.35972F, -11.12577F, 6.0613F),
                RotationAngle.fromDegrees(leftLeg, -7.54171F, -13.66168F, -19.80292F),
                RotationAngle.fromDegrees(leftLowerLeg, 45.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -10.0431F, 9.39168F, 17.59706F),
                RotationAngle.fromDegrees(rightLowerLeg, 58.125F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose167 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, -7.40918F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, 67.12067F, -66.93845F, -92.28613F),
                RotationAngle.fromDegrees(rightArm, 2.73318F, 59.51486F, 29.73007F),
                RotationAngle.fromDegrees(leftForeArm, -37.36464F, -18.90597F, 47.52399F),
                RotationAngle.fromDegrees(rightForeArm, -42.51639F, 15.22858F, -39.2384F),
                RotationAngle.fromDegrees(leftLeg, -7.54171F, -13.66168F, -19.80292F),
                RotationAngle.fromDegrees(leftLowerLeg, 34.86738F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -10.49844F, 9.39168F, 17.59706F),
                RotationAngle.fromDegrees(rightLowerLeg, 49.34086F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose198 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, -5.26366F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, 21.71295F, -55.73771F, -80.49089F),
                RotationAngle.fromDegrees(rightArm, 5.33513F, 55.88462F, 62.12354F),
                RotationAngle.fromDegrees(leftForeArm, -63.7129F, -7.75471F, 53.33921F),
                RotationAngle.fromDegrees(rightForeArm, -61.14847F, 2.14401F, -46.6754F),
                RotationAngle.fromDegrees(leftLeg, -17.54171F, -13.66168F, -19.80292F),
                RotationAngle.fromDegrees(leftLowerLeg, 19.61911F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -12.00967F, 3.03176F, 15.45835F),
                RotationAngle.fromDegrees(rightLowerLeg, 32.11911F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeStopPose220 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, -10.34527F, 14.76689F, -2.66399F),
                RotationAngle.fromDegrees(leftArm, 12.26163F, 9.8242F, -25.06122F),
                RotationAngle.fromDegrees(rightArm, 3.06669F, -8.12721F, 29.62946F),
                RotationAngle.fromDegrees(leftForeArm, -12.08836F, 2.80018F, 18.57154F),
                RotationAngle.fromDegrees(rightForeArm, -34.60001F, -4.57955F, -21.70887F),
                RotationAngle.fromDegrees(leftLeg, 20.21513F, -12.15456F, -12.22291F),
                RotationAngle.fromDegrees(leftLowerLeg, 7.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 6.8105F, -11.29238F, 10.64142F),
                RotationAngle.fromDegrees(rightLowerLeg, 20.0F, 0.0F, 0.0F)
        });
        withHeadFollowingCursor(timeStopPose115, -15.0F);
        withHeadFollowingCursor(timeStopPose167, 0.0F);
        withHeadFollowingCursor(timeStopPose198, 0.0F);
        withHeadFollowingCursor(timeStopPose220, 0.0F);

        actionAnim.put(TimeStop.ANIM, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(idlePose)
                        .addPose(0.15F, timeStopPose025)
                        .addPose(0.62F, timeStopPose833)
                        .addPose(0.88F, timeStopPose090)
                        .build(timeStopPose100))
                .addPose(StandEntityAction.Phase.PERFORM, new ModelPoseTransitionMultiple.Builder<>(timeStopPose100)
                        .addPose(0.13F, timeStopPose115)
                        .addPose(0.55F, timeStopPose167)
                        .addPose(0.82F, timeStopPose198)
                        .build(timeStopPose220))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransition<>(timeStopPose220, idlePose))
                .build(idlePose));

        ModelPose<OTWEntity> flipCrouch = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 30.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 15.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -50.0F, 0.0F, -25.0F),
                RotationAngle.fromDegrees(leftForeArm, -60.0F, 0.0F, 10.0F),
                RotationAngle.fromDegrees(rightArm, -50.0F, 0.0F, 25.0F),
                RotationAngle.fromDegrees(rightForeArm, -60.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLeg, -60.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 80.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -55.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 85.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> flipAirborne = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 170.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 20.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -85.0F, 0.0F, -20.0F),
                RotationAngle.fromDegrees(leftForeArm, -30.0F, 0.0F, 10.0F),
                RotationAngle.fromDegrees(rightArm, -85.0F, 0.0F, 20.0F),
                RotationAngle.fromDegrees(rightForeArm, -30.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLeg, -70.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 100.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -70.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 100.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> flipWindUp = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 330.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 10.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -30.0F, 0.0F, -35.0F),
                RotationAngle.fromDegrees(leftForeArm, -55.0F, 0.0F, 15.0F),
                RotationAngle.fromDegrees(rightArm, -30.0F, 0.0F, 35.0F),
                RotationAngle.fromDegrees(rightForeArm, -55.0F, 0.0F, -15.0F),
                RotationAngle.fromDegrees(leftLeg, 10.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 25.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -50.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 35.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> flipAxeKick = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 360.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -20.0F, 0.0F, -45.0F),
                RotationAngle.fromDegrees(leftForeArm, -40.0F, 0.0F, 20.0F),
                RotationAngle.fromDegrees(rightArm, -20.0F, 0.0F, 45.0F),
                RotationAngle.fromDegrees(rightForeArm, -40.0F, 0.0F, -20.0F),
                RotationAngle.fromDegrees(leftLeg, 8.0F, 0.0F, -6.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 30.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -55.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 0.0F, 0.0F, 0.0F)
        });
        actionAnim.put(StandPose.HEAVY_ATTACK_FINISHER, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(idlePose)
                        .addPose(0.25F, flipCrouch)
                        .addPose(0.6F, flipAirborne)
                        .build(flipWindUp))
                .addPose(StandEntityAction.Phase.PERFORM, new ModelPoseTransition<>(flipWindUp, flipAxeKick)
                        .setEasing(pr -> pr * pr * pr))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransition<>(flipAxeKick, idlePose))
                .build(idlePose));

        actionAnim.put(StandPose.RANGED_ATTACK, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.BUTTON_HOLD, new ModelPose<>(new RotationAngle[] {
                        RotationAngle.fromDegrees(body, 0.0F, -27.5F, 0.0F),
                        RotationAngle.fromDegrees(leftArm, 0.0F, 0.0F, 0.0F),
                        RotationAngle.fromDegrees(leftForeArm, 0.0F, 0.0F, 0.0F),
                        RotationAngle.fromDegrees(rightArm, -62.5F, 0.0F, 90F),
                        RotationAngle.fromDegrees(rightForeArm, 0.0F, 0.0F, 0.0F)
                }))
                .build(idlePose));

        ModelPose<OTWEntity> timeBreakerWindup = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 40.0F, 45.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -25.0F, -35.0F, -65.0F),
                RotationAngle.fromDegrees(leftForeArm, -50.0F, 0.0F, -17.5F),
                RotationAngle.fromDegrees(rightArm, 0.0F, 85.0F, 90.0F),
                RotationAngle.fromDegrees(rightForeArm, -33.08962F, -17.25678F, -105.93979F),
                RotationAngle.fromDegrees(leftLeg, -90.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 80.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 0.0F, 0.0F, 10.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 0.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeBreakerWindupEnd = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 22.5F, 0.0F),
                RotationAngle.fromDegrees(body, 40.0F, 60.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, -10.0F, -35.0F, -65.0F),
                RotationAngle.fromDegrees(leftForeArm, -40.0F, -5.0F, -17.5F),
                RotationAngle.fromDegrees(rightArm, 105.0F, 67.5F, 180.0F),
                RotationAngle.fromDegrees(rightForeArm, -50.46893F, -48.36432F, -73.67927F),
                RotationAngle.fromDegrees(leftLeg, -90.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 80.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 10.0F, 0.0F, 10.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 0.0F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> timeBreakerImpact = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(body, 30.0F, -30.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, 5.0F, -25.0F, -45.0F),
                RotationAngle.fromDegrees(leftForeArm, -60.0F, 20.0F, 30.0F),
                RotationAngle.fromDegrees(rightArm, -49.30797F, 34.88292F, 81.83304F),
                RotationAngle.fromDegrees(rightForeArm, -37.8852F, -9.03372F, -12.73232F),
                RotationAngle.fromDegrees(leftLeg, -120.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 120.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 0.0F, 0.0F, 10.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 45.0F, 0.0F, 0.0F)
        });
        withHeadFollowingCursor(timeBreakerImpact, 0.0F);
        actionAnim.put(OTWUltraPunch.ULTRA_PUNCH, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.BUTTON_HOLD, new ModelPoseTransition<>(idlePose, timeBreakerWindup))
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransition<>(timeBreakerWindup, timeBreakerWindupEnd)
                        .setEasing(pr -> pr * pr))
                .addPose(StandEntityAction.Phase.PERFORM, new ModelPoseTransition<>(timeBreakerWindupEnd, timeBreakerImpact)
                        .setEasing(pr -> 1.0F - (1.0F - pr) * (1.0F - pr)))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransitionMultiple.Builder<>(timeBreakerImpact)
                        .addPose(0.65F, timeBreakerImpact)
                        .build(idlePose))
                .build(idlePose));

        super.initActionPoses();

        ModelPose<OTWEntity> tsPunchPose1 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0F),
                RotationAngle.fromDegrees(body, 40F, 45F, 0F),
                RotationAngle.fromDegrees(upperPart, 0F, 0F, 0F),
                RotationAngle.fromDegrees(leftArm, -25F, -35F, -65F),
                RotationAngle.fromDegrees(leftForeArm, -50F, 0F, -17.5F),
                RotationAngle.fromDegrees(rightArm, 0F, 85F, 90F),
                RotationAngle.fromDegrees(rightForeArm, -33.0896F, -17.2568F, -105.9398F),
                RotationAngle.fromDegrees(leftLeg, -90F, 0F, -10F),
                RotationAngle.fromDegrees(leftLowerLeg, 80F, 0F, 0F),
                RotationAngle.fromDegrees(rightLeg, 0F, 0F, 10F),
                RotationAngle.fromDegrees(rightLowerLeg, 0F, 0F, 0F)
        });
        ModelPose<OTWEntity> tsPunchPose2 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 22.5F, 0.0F),
                RotationAngle.fromDegrees(body, 40F, 60F, 0F),
                RotationAngle.fromDegrees(leftArm, -10F, -35F, -65F),
                RotationAngle.fromDegrees(leftForeArm, -40F, -5F, -17.5F),
                RotationAngle.fromDegrees(rightArm, 105F, 67.5F, 180F),
                RotationAngle.fromDegrees(rightForeArm, -50.4689F, -48.3643F, -73.6793F),
                RotationAngle.fromDegrees(rightLeg, 10F, 0F, 10F)
        });
        ModelPose<OTWEntity> tsPunchPose3 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 0.0F, 0.0F, 0F),
                RotationAngle.fromDegrees(body, 30F, -30F, 0F),
                RotationAngle.fromDegrees(leftArm, 5F, -25F, -45F),
                RotationAngle.fromDegrees(leftForeArm, -60F, 20F, 30F),
                RotationAngle.fromDegrees(rightArm, -49.308F, 34.8829F, 81.833F),
                RotationAngle.fromDegrees(rightForeArm, -37.8852F, -9.0337F, -12.7323F),
                RotationAngle.fromDegrees(leftLeg, -120F, 0F, -10F),
                RotationAngle.fromDegrees(leftLowerLeg, 120F, 0F, 0F),
                RotationAngle.fromDegrees(rightLeg, 0F, 0F, 10F),
                RotationAngle.fromDegrees(rightLowerLeg, 45F, 0F, 0F)
        });
        actionAnim.put(TheWorldTSHeavyAttack.TS_PUNCH_POSE, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransition<>(tsPunchPose1, tsPunchPose2))
                .addPose(StandEntityAction.Phase.PERFORM, new ModelPoseTransition<>(tsPunchPose2, tsPunchPose3))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransitionMultiple.Builder<>(tsPunchPose3)
                        .addPose(0.5F, tsPunchPose3)
                        .build(idlePose))
                .build(idlePose));

        ModelPose<OTWEntity>[] kickFrames = new ModelPose[OTWKickBarragePoses.hits()];
        for (int i = 0; i < kickFrames.length; i++) {
            kickFrames[i] = OTWKickBarragePoses.hit(this, i);
        }
        ModelPose<OTWEntity>[] closingFrames = new ModelPose[OTWKickBarragePoses.closingFrames()];
        for (int i = 0; i < closingFrames.length; i++) {
            closingFrames[i] = OTWKickBarragePoses.closing(this, i);
        }
        kickBarrageAnim = KickBarrageAnimation.create(kickFrames, closingFrames, idlePose);
        actionAnim.put(OTWKickBarrage.KICK_BARRAGE, kickBarrageAnim);
    }

    @Override
    public void render(OTWEntity entity, MatrixStack matrixStack, IVertexBuilder buffer,
            int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        super.render(entity, matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        if (entity == null || isLayerModel || kickBarrageAnim == null || !root.visible || !body.visible
                || !entity.isKickBarrageMoving() || entity.getStandPose() != OTWKickBarrage.KICK_BARRAGE
                || !entity.getCurrentTaskPhase().map(phase -> phase == StandEntityAction.Phase.PERFORM).orElse(false)) {
            return;
        }
        float loopPosition = entity.getKickBarrageLoopPosition(ticks - entity.tickCount);
        long segment = (long) Math.floor(loopPosition * OTWKickBarragePoses.hits());
        double rangeEfficiency = entity.getRangeEfficiency();
        for (int i = 0; i < KickAfterimageTiming.SAMPLE_COUNT; i++) {
            if (!KickAfterimageTiming.enabledAtRange(i, rangeEfficiency, segment)) {
                continue;
            }
            float sample = KickAfterimageTiming.sample(loopPosition, OTWKickBarragePoses.hits(), i, entity.getId(), segment);
            if (sample >= 0.0F) {
                KickLegAfterimage.render(kickBarrageAnim, sample, entity, this, matrixStack, buffer,
                        segment, i, yRotRad, xRotRad, packedLight, packedOverlay, red, green, blue, alpha);
            }
        }
    }

    public ModelRenderer part(String name) {
        switch (name) {
        case "body":         return body;
        case "upperPart":    return upperPart;
        case "torso":        return torso;
        case "head":         return head;
        case "leftArm":      return leftArm;
        case "rightArm":     return rightArm;
        case "leftArmXRot":  return leftArmXRot;
        case "rightArmXRot": return rightArmXRot;
        case "leftForeArm":  return leftForeArm;
        case "rightForeArm": return rightForeArm;
        case "leftLeg":      return leftLeg;
        case "rightLeg":     return rightLeg;
        case "leftLegXRot":  return leftLegXRot;
        case "rightLegXRot": return rightLegXRot;
        case "leftLowerLeg": return leftLowerLeg;
        case "rightLowerLeg": return rightLowerLeg;
        default:             return null;
        }
    }

    @Override
    protected void initPoses() {
        super.initPoses();
        idleLoop = new ModelPoseTransition<OTWEntity>(idlePose, initIdlePose2Loop())
                .setEasing(t -> IdleLoopTiming.blend(t));
    }

    @Override
    protected ModelPose<OTWEntity> initIdlePose() {
        return new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body,         -10.34527F, 14.76689F,  -2.66399F),
                RotationAngle.fromDegrees(upperPart,            0F,        0F,         0F),
                RotationAngle.fromDegrees(torso,                0F,        0F,         0F),
                RotationAngle.fromDegrees(leftArm,      12.26163F,   9.8242F, -25.06122F),
                RotationAngle.fromDegrees(leftForeArm, -12.08836F,  2.80018F,  18.57154F),
                RotationAngle.fromDegrees(rightArm,      3.06669F, -8.12721F,  29.62946F),
                RotationAngle.fromDegrees(rightForeArm, -34.60001F, -4.57955F, -21.70887F),
                RotationAngle.fromDegrees(leftLeg,      20.21513F, -12.15456F, -12.22291F),
                RotationAngle.fromDegrees(leftLowerLeg,       7.5F,        0F,         0F),
                RotationAngle.fromDegrees(rightLeg,      6.8105F, -11.29238F,  10.64142F),
                RotationAngle.fromDegrees(rightLowerLeg,       20F,        0F,         0F)
        });
    }

    @Override
    protected ModelPose<OTWEntity> initIdlePose2Loop() {
        return new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body,         -10.34527F, 14.76689F,  -2.66399F),
                RotationAngle.fromDegrees(leftArm,      18.86844F, 10.84862F,    -30.036F),
                RotationAngle.fromDegrees(leftForeArm, -19.30458F,  3.8358F,    23.4714F),
                RotationAngle.fromDegrees(rightArm,      8.06669F, -8.12721F,  29.62946F),
                RotationAngle.fromDegrees(rightForeArm, -44.48694F, -2.79761F, -23.46606F),
                RotationAngle.fromDegrees(leftLeg,      22.71513F, -12.15456F, -12.22291F),
                RotationAngle.fromDegrees(leftLowerLeg,       12.5F,        0F,         0F),
                RotationAngle.fromDegrees(rightLeg,      9.25814F, -8.80988F,  10.94133F),
                RotationAngle.fromDegrees(rightLowerLeg,       25F,        0F,         0F)
        });
    }

    @Override
    public void poseIdleLoop(OTWEntity entity, float ticks, float yRotOffsetRad, float xRotRad, HandSide swingingHand) {
        super.poseIdleLoop(entity, ticks, yRotOffsetRad, xRotRad, swingingHand);
    }

}
