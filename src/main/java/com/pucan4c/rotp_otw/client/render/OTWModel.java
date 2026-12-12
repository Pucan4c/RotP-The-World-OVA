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

import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.util.Direction;
import net.minecraft.util.HandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector3f;

public class OTWModel extends HumanoidStandModel<OTWEntity> {
    private KickBarrageAnimation kickBarrageAnim;
    private final ModelRenderer headpiece;
    private final ModelRenderer leftCable;
    private final ModelRenderer rightCable;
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
//            .startFaceCalcNormal()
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
//            .startFaceCalcNormal()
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

        // Tubes run from the back of the torso up into the helmet, same as the original OVA model.
        leftCable = new ModelRenderer(this);
        leftCable.setPos(1.5F, 2.25F, 1.25F);
        torso.addChild(leftCable);
        setRotationAngle(leftCable, -0.1138F, 0.1137F, 0.4731F);
        leftCable.texOffs(9, 35).addBox(-0.5F, -5.5F, -0.5F, 1.0F, 6.0F, 3.0F, 0.0F, false);
        leftCable.texOffs(10, 44).addBox(-0.5F, -4.5F, -0.5F, 1.0F, 5.0F, 2.0F, 0.0F, false);

        rightCable = new ModelRenderer(this);
        rightCable.setPos(-1.5F, 2.25F, 1.25F);
        torso.addChild(rightCable);
        setRotationAngle(rightCable, -0.1138F, -0.1137F, -0.4731F);
        rightCable.texOffs(9, 35).addBox(-0.5F, -5.5F, -0.5F, 1.0F, 6.0F, 3.0F, 0.0F, true);
        rightCable.texOffs(10, 44).addBox(-0.5F, -4.5F, -0.5F, 1.0F, 5.0F, 2.0F, 0.0F, true);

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

    // The regular The World turns its head towards the cursor from the moment the arms
    // are thrown wide: the gecko animation switches the head to its query.head_x_rotation
    // / query.head_y_rotation values and keeps them until the end of the clip. The legacy
    // animator has no molang queries, so the same thing is done here by hand - the head is
    // lerped towards the look direction over the keyframe angles. This way the head starts
    // following the cursor while the arms are still coming down, instead of waiting for
    // the animation to end and the stand to drop back into its idle pose.
    private ModelPose<OTWEntity> withHeadFollowingCursor(ModelPose<OTWEntity> pose, float headXOffsetDeg) {
        pose.setAdditionalAnim((rotationAmount, entity, ticks, yRotOffsetRad, xRotRad) -> {
            if (rotationAmount <= 0.0F) {
                return;
            }
            float xRot = xRotRad + headXOffsetDeg * MathUtil.DEG_TO_RAD;
            head.yRot = MathUtil.rotLerpRad(rotationAmount, head.yRot, yRotOffsetRad);
            head.xRot = MathUtil.rotLerpRad(rotationAmount, head.xRot, xRot);
        });
        return pose;
    }

    // In the OVA model the head is a separate top-level part: it sits on top of the torso
    // and does not follow it by itself. As soon as the torso is bent over, the neck moves
    // away from the head's default spot, so the head is carried over to the new neck
    // position and tilted together with the back. The blend factor is animated by hand, so
    // the head slides into place when the barrage starts and back when it ends.
    private float headKickBlend = 0.0F;
    private float headKickBlendTick = -1.0F;

    @Override
    public void setupAnim(OTWEntity entity, float walkAnimPos, float walkAnimSpeed, float ticks,
            float yRotationOffset, float xRotation) {
        super.setupAnim(entity, walkAnimPos, walkAnimSpeed, ticks, yRotationOffset, xRotation);

        // Frame-rate independent blend, so the head slides over in the same time on any FPS.
        float deltaTicks = headKickBlendTick < 0.0F ? 1.0F : MathHelper.clamp(ticks - headKickBlendTick, 0.0F, 2.0F);
        headKickBlendTick = ticks;
        boolean kicking = entity != null && entity.getStandPose() == OTWKickBarrage.KICK_BARRAGE;
        headKickBlend = MathHelper.clamp(headKickBlend + (kicking ? 0.2F : -0.2F) * deltaTicks, 0.0F, 1.0F);
        if (headKickBlend <= 0.0F) {
            return;
        }

        // The torso rotates around the hips at (0, 12, 0), so the neck lands at
        // hips + R * (0, -12, 0) with R being the rotation of the upper part.
        float torsoX = upperPart.xRot;
        float torsoZ = upperPart.zRot;
        float cosX = MathHelper.cos(torsoX);
        float neckX = 12.0F * cosX * MathHelper.sin(torsoZ);
        float neckY = 12.0F - 12.0F * cosX * MathHelper.cos(torsoZ);
        float neckZ = -12.0F * MathHelper.sin(torsoX);

        head.x = MathHelper.lerp(headKickBlend, head.x, neckX);
        head.y = MathHelper.lerp(headKickBlend, head.y, neckY);
        head.z = MathHelper.lerp(headKickBlend, head.z, neckZ);
        // The head is tilted with the back, but not all the way down - the face still looks
        // at whatever the stand is kicking.
        head.xRot = MathHelper.lerp(headKickBlend, head.xRot, torsoX - 25.0F * MathUtil.DEG_TO_RAD);
        head.yRot = MathHelper.lerp(headKickBlend, head.yRot, 0.0F);
        head.zRot = MathHelper.lerp(headKickBlend, head.zRot, torsoZ);
    }

    private static RotationAngle[] concat(RotationAngle[] first, RotationAngle[] second) {
        RotationAngle[] result = new RotationAngle[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    @Override
    protected void initActionPoses() {

        // Time stop: the whole keyframe track of the regular The World's timeStop
        // animation (re-created as legacy poses, sampled at the original key times).
        // WINDUP ends with the arms thrown wide, PERFORM walks them back down to the
        // resting pose - exactly like the Gecko animation, so the stand keeps moving
        // for as long as the stopped time lasts and never hangs in one pose.
        ModelPose<OTWEntity> timeStopPose025 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, 27.5F, 0.0F, 0.0F),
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
                RotationAngle.fromDegrees(head, 20.0F, 0.0F, 0.0F),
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
                RotationAngle.fromDegrees(head, 20.0F, 0.0F, 0.0F),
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
                RotationAngle.fromDegrees(head, 20.0F, 0.0F, 0.0F),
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
                RotationAngle.fromDegrees(head, 20.0F, 0.0F, 0.0F),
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
        // The original animation switches the head to query.head_x_rotation /
        // query.head_y_rotation at 1.15 s - right after the arms are thrown wide and the
        // stand starts coming back down. Same here: from that keyframe on the head follows
        // the cursor while the rest of the body keeps finishing the animation.
        withHeadFollowingCursor(timeStopPose115, -15.0F);
        withHeadFollowingCursor(timeStopPose167, 0.0F);
        withHeadFollowingCursor(timeStopPose198, 0.0F);
        withHeadFollowingCursor(timeStopPose220, 0.0F);

        // The 1.0 s keyframe only moves the arms, so the rest keeps the 0.8333 s pose.
        actionAnim.put(TimeStop.ANIM, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(idlePose)
                        .addPose(0.15F, timeStopPose025)
                        .addPose(0.62F, timeStopPose833)
                        .addPose(0.88F, timeStopPose090)
                        .build(timeStopPose100))
                // 1.0 s -> 2.2 s of the original: the arms come down and the legs land.
                .addPose(StandEntityAction.Phase.PERFORM, new ModelPoseTransitionMultiple.Builder<>(timeStopPose100)
                        .addPose(0.13F, timeStopPose115)
                        .addPose(0.55F, timeStopPose167)
                        .addPose(0.82F, timeStopPose198)
                        .build(timeStopPose220))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransition<>(timeStopPose220, idlePose))
                .build(idlePose));

        ModelPose<OTWEntity> kickPose1 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, -7.5F, 153.33F, 0F),
                RotationAngle.fromDegrees(body, 0F, 153.33F, 0F),
                RotationAngle.fromDegrees(leftArm, 0F, 0F, -30F),
                RotationAngle.fromDegrees(leftForeArm, 0F, 0F, 15F),
                RotationAngle.fromDegrees(rightArm, -32.5F, 22.5F, -22.5F),
                RotationAngle.fromDegrees(rightForeArm, 0F, 0F, -45F),
                RotationAngle.fromDegrees(leftLeg, 0F, 0F, 0F),
                RotationAngle.fromDegrees(rightLeg, -10F, 0F, 20F),
                RotationAngle.fromDegrees(rightLowerLeg, 50F, 0F, 0F)
        });
        ModelPose<OTWEntity> kickPose2 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, -11.25F, 230F, 0F),
                RotationAngle.fromDegrees(body, 0F, 230F, 0F),
                RotationAngle.fromDegrees(leftArm, 0F, 0F, -45F),
                RotationAngle.fromDegrees(leftForeArm, 0F, 0F, 22.5F),
                RotationAngle.fromDegrees(rightArm, -25.28F, 17.5F, -17.5F),
                RotationAngle.fromDegrees(rightForeArm, 0F, 0F, -35F),
                RotationAngle.fromDegrees(rightLeg, -15F, 0F, 30F),
                RotationAngle.fromDegrees(rightLowerLeg, 75F, 0F, 0F)
        });
        ModelPose<OTWEntity> kickPose3 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(head, -15F, 360F, 0F),
                RotationAngle.fromDegrees(body, -43.00306F, 308.28988F, 36.20399F),
                RotationAngle.fromDegrees(leftArm, 0F, 0F, -60F),
                RotationAngle.fromDegrees(leftForeArm, 0F, 0F, 30F),
                RotationAngle.fromDegrees(rightArm, -18.06F, 12.5F, -12.5F),
                RotationAngle.fromDegrees(rightForeArm, 0F, 0F, -25F),
                RotationAngle.fromDegrees(leftLeg, 15.55245F, 35.50838F, -13.04428F),
                RotationAngle.fromDegrees(rightLeg, -30F, 0F, 105F),
                RotationAngle.fromDegrees(rightLowerLeg, 0F, 0F, 0F)
        });
        actionAnim.put(StandPose.HEAVY_ATTACK_FINISHER, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(idlePose)
                        .addPose(0.5F, kickPose1)
                        .addPose(0.75F, kickPose2)
                        .build(kickPose3))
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

        ModelPose<OTWEntity> ultraPunchPose1 = new ModelPose<>(new RotationAngle[] {
				RotationAngle.fromDegrees(body, 0.0F, 35F, 0.0F),
				RotationAngle.fromDegrees(upperPart, 0.0F, 35F, 0.0F),
				RotationAngle.fromDegrees(leftArm, 32.5F, 0.0F, 0.0F),
				RotationAngle.fromDegrees(leftForeArm, -52.5F, 0.0F, 0.0F),
				RotationAngle.fromDegrees(rightArm, 28.88636F, -15.58394F, 25.96295F),
				RotationAngle.fromDegrees(rightForeArm, -60F, 0.0F, 0),
				RotationAngle.fromDegrees(leftLeg, 10F, 0.0F, -7.5F),
				RotationAngle.fromDegrees(leftLowerLeg, 10F, 0.0F, 0.0F),
				RotationAngle.fromDegrees(rightLeg, 25F, 0.0F, 10F),
				RotationAngle.fromDegrees(rightLowerLeg, 15F, 0.0F, 0.0F)
        });
        ModelPose<OTWEntity> ultraPunchPose2 = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, 0.0F, -20F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, -30, 0.0F),
                RotationAngle.fromDegrees(leftArm, 0.0F, 0.0F, -20F),
                RotationAngle.fromDegrees(leftForeArm, -31.70243F, -15.10504F, 24.93934F),
                RotationAngle.fromDegrees(rightArm, -16.42141F, 25.23304F, 26.12805F),
                RotationAngle.fromDegrees(rightForeArm, -42.5F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 15F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 10F, 0.0F, 10F),
                RotationAngle.fromDegrees(rightLowerLeg, 32.5F, 0.0F, 0.0F)
        });
        actionAnim.put(OTWUltraPunch.ULTRA_PUNCH, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.BUTTON_HOLD, new ModelPoseTransition<>(idlePose, ultraPunchPose1))
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(ultraPunchPose1)
                        .addPose(0.5F, ultraPunchPose1)
                        .addPose(1F, ultraPunchPose2)
                        .build(ultraPunchPose2))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransitionMultiple.Builder<>(ultraPunchPose2)
                        .addPose(0.5F, ultraPunchPose2)
                        .build(idlePose))
                .build(idlePose));

        super.initActionPoses();

        // Time Breaker: the same animation as the base mod's The World
        // (its gecko "timeBreaker" keyframes, re-created as legacy poses).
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

        // Kick barrage: the stand keeps its left leg planted and bends the whole back over
        // to the side, so that the torso lies almost horizontally and the head goes with it.
        // Only the right leg kicks - it is drawn back between the kicks and thrown forward
        // from there, the left leg never leaves the ground.
        RotationAngle[] kickBody = new RotationAngle[] {
                RotationAngle.fromDegrees(body, 0.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 74F, 0.0F, 16F),
                RotationAngle.fromDegrees(leftArm, -20F, 0.0F, -30F),
                RotationAngle.fromDegrees(leftForeArm, -50F, 0.0F, 20F),
                RotationAngle.fromDegrees(rightArm, -25F, 0.0F, 35F),
                RotationAngle.fromDegrees(rightForeArm, -55F, 0.0F, -25F),
                RotationAngle.fromDegrees(leftLeg, 4F, -3F, -4F),
                RotationAngle.fromDegrees(leftLowerLeg, -4F, 0.0F, 0.0F)
        };
        // The kicking leg is pulled back, the knee bent, ready for the next kick.
        ModelPose<OTWEntity> kickChamberPose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -60F, 0.0F, 6F),
                RotationAngle.fromDegrees(rightLowerLeg, 70F, 0.0F, 0.0F)
        }));
        // ... and thrown straight forward, the shin snapping out to the full length.
        ModelPose<OTWEntity> kickKickPose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -95F, 0.0F, 2F),
                RotationAngle.fromDegrees(rightLowerLeg, 2F, 0.0F, 0.0F)
        }));
        // The stance the leg returns to between the kicks: still up on the left leg only.
        ModelPose<OTWEntity> kickStancePose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -72F, 0.0F, 6F),
                RotationAngle.fromDegrees(rightLowerLeg, 78F, 0.0F, 0.0F)
        }));
        this.kickBarrageAnim = new KickBarrageAnimation(this,
                new ModelPoseTransition<>(kickChamberPose, kickKickPose).setEasing(HumanoidStandModel::barrageHitEasing),
                new ModelPoseTransition<>(kickStancePose, idlePose));
        actionAnim.put(OTWKickBarrage.KICK_BARRAGE, this.kickBarrageAnim);
    }

    @Override
    public void addBarrageSwings(OTWEntity entity) {
        super.addBarrageSwings(entity);
        // The base animator only adds afterimage swings for the regular BARRAGE pose,
        // so the kick barrage (its own pose) is handled here.
        if (this.kickBarrageAnim != null
                && entity.getStandPose() == OTWKickBarrage.KICK_BARRAGE
                && entity.getCurrentTaskPhase().map(phase -> phase == StandEntityAction.Phase.PERFORM).orElse(false)) {
            this.kickBarrageAnim.addSwings(entity, entity.getPunchingHand(), this.ticks);
        }
    }

    @Override
    protected ModelPose<OTWEntity> initIdlePose() {
        return new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body,             0F,         0F,         0F),
                RotationAngle.fromDegrees(upperPart,        0F,         0F,         0F),
                RotationAngle.fromDegrees(torso,            0F,         0F,         0F),
                RotationAngle.fromDegrees(leftArm,     -44.11732F, -52.71561F, 20.41555F),
                RotationAngle.fromDegrees(leftForeArm,      -35F,        0F,         0F),
                RotationAngle.fromDegrees(rightArm,         -30F,      47.5F,         0F),
                RotationAngle.fromDegrees(rightForeArm,     -35F,        0F,         0F),
                RotationAngle.fromDegrees(leftLeg,      13.80962F,  -7.38542F,  -10.08453F),
                RotationAngle.fromDegrees(leftLowerLeg,     27.5F,      0F,          0F),
                RotationAngle.fromDegrees(rightLeg,      1.31845F,   9.91358F,   7.61435F),
                RotationAngle.fromDegrees(rightLowerLeg,      20F,      0F,          0F)
        });
    }

    @Override
    protected ModelPose<OTWEntity> initIdlePose2Loop() {
        return new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(leftArm,    -45.11732F, -53.71561F, 19.41555F),
                RotationAngle.fromDegrees(leftForeArm,      -35F,        0F,         0F),
                RotationAngle.fromDegrees(rightArm,         -31F,      46.5F,        -1F),
                RotationAngle.fromDegrees(rightForeArm,     -35F,        0F,         0F)
    });
    }

    @Override
    public void poseIdleLoop(OTWEntity entity, float ticks, float yRotOffsetRad, float xRotRad, HandSide swingingHand) {
        super.poseIdleLoop(entity, ticks, yRotOffsetRad, xRotRad, swingingHand);
    }

}
