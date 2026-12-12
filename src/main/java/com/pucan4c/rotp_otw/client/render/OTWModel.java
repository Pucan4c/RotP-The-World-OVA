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
import com.github.standobyte.jojo.client.render.entity.pose.RigidModelPose;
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
    // but is not a child of it, so when the whole back is bent over the head would stay
    // behind and drift after the body. Here it is pinned to the neck every frame, using the
    // rotation the pose has already applied to the upper part - so it follows the body
    // exactly, without any lag, and comes back on its own when the pose blends out.
    private void attachHeadToTorso() {
        // The upper part rotates around the hips at (0, 12, 0); in this model y grows
        // downwards, so the neck sits 12 units up the local axis from there.
        float xRad = upperPart.xRot;
        float zRad = upperPart.zRot;
        float cosX = MathHelper.cos(xRad);
        float sinX = MathHelper.sin(xRad);
        float cosZ = MathHelper.cos(zRad);
        float sinZ = MathHelper.sin(zRad);

        head.x = -12.0F * sinZ * cosX;
        head.y = 12.0F - 12.0F * cosZ * cosX;
        head.z = 12.0F * sinX;

        // The head leans with the body but not all the way down: the stand still looks
        // where it is kicking instead of staring at the sky.
        head.xRot = xRad * 0.55F;
        head.yRot = 0.0F;
        head.zRot = zRad * 0.7F;
    }

    @Override
    public void setupAnim(OTWEntity entity, float walkAnimPos, float walkAnimSpeed, float ticks,
            float yRotationOffset, float xRotation) {
        super.setupAnim(entity, walkAnimPos, walkAnimSpeed, ticks, yRotationOffset, xRotation);
        if (entity != null && entity.getStandPose() == OTWKickBarrage.KICK_BARRAGE) {
            attachHeadToTorso();
        }
    }

    // The block pose of the base mod keeps the hands at the level of the face, but on this
    // model they end up above the head. Here the stand crouches a bit and holds the forearms
    // in front of the face instead: the elbows stay out to the sides, the hands meet right in
    // front of the head, and the forearms follow the cursor up and down.
    private void initBlockPose() {
        ModelPose<OTWEntity> blockPose = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, 6.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 8.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLeg, -12.0F, -4.0F, -5.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 26.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, -10.0F, 4.0F, 5.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 24.0F, 0.0F, 0.0F)
        });
        blockPose.setAdditionalAnim((rotationAmount, entity, ticks, yRotOffsetRad, xRotRad) -> {
            // The crouch lowers the whole body, so the arms are angled a bit further in.
            body.y = 12.0F * 1.6F * rotationAmount;
            float blockXRot = MathHelper.clamp(xRotRad, -60.0F * MathUtil.DEG_TO_RAD, 60.0F * MathUtil.DEG_TO_RAD) / 2;
            float baseArmXRot = -130.0F * MathUtil.DEG_TO_RAD;

            rightArm.xRot = baseArmXRot + blockXRot;
            leftArm.xRot = rightArm.xRot;

            rightArm.yRot = blockXRot / 2;
            leftArm.yRot = -rightArm.yRot;

            rightArm.zRot = -25.0F * MathUtil.DEG_TO_RAD - Math.abs(blockXRot) / 4;
            leftArm.zRot = -rightArm.zRot;

            leftForeArm.xRot = -50.0F * MathUtil.DEG_TO_RAD - blockXRot;
            rightForeArm.xRot = leftForeArm.xRot;
            leftForeArm.yRot = -20.0F * MathUtil.DEG_TO_RAD;
            rightForeArm.yRot = -leftForeArm.yRot;
            leftForeArm.zRot = 80.0F * MathUtil.DEG_TO_RAD;
            rightForeArm.zRot = -leftForeArm.zRot;
        });
        actionAnim.put(StandPose.BLOCK, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.BUTTON_HOLD, blockPose)
                .build(idlePose));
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
        // The cast ends on the "arms thrown wide" pose. The original clip keeps going and
        // brings the arms back down, but played on top of the idle loop that reads as the
        // stand waving its arms around, so the track stops right there: the stand holds the
        // pose for the whole time stop and drops straight into idle when it ends.
        withHeadFollowingCursor(timeStopPose833, 0.0F);

        actionAnim.put(TimeStop.ANIM, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(idlePose)
                        .addPose(0.15F, timeStopPose025)
                        .addPose(0.62F, timeStopPose833)
                        .addPose(0.88F, timeStopPose090)
                        .build(timeStopPose100))
                // Keep the wide-open pose, the head alone follows the cursor.
                .addPose(StandEntityAction.Phase.PERFORM, new RigidModelPose<>(timeStopPose833))
                // Then settle into the idle pose over the short recovery, no arm waving.
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransition<>(timeStopPose833, idlePose))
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
        // The windup stays the same, but the very last part of it snaps: the arm is thrown
        // all the way through the target in a couple of ticks instead of gliding into place,
        // so the punch reads as a hit and not as a pat.
        ModelPose<OTWEntity> ultraPunchImpact = new ModelPose<>(new RotationAngle[] {
                RotationAngle.fromDegrees(body, 0.0F, 42.0F, 0.0F),
                RotationAngle.fromDegrees(upperPart, 0.0F, 52.0F, 0.0F),
                RotationAngle.fromDegrees(leftArm, 8.0F, 0.0F, -28.0F),
                RotationAngle.fromDegrees(leftForeArm, -40.0F, -10.0F, 20.0F),
                RotationAngle.fromDegrees(rightArm, -82.0F, 20.0F, 10.0F),
                RotationAngle.fromDegrees(rightForeArm, -6.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(leftLeg, 16.0F, 0.0F, -10.0F),
                RotationAngle.fromDegrees(leftLowerLeg, 18.0F, 0.0F, 0.0F),
                RotationAngle.fromDegrees(rightLeg, 20.0F, 0.0F, 12.0F),
                RotationAngle.fromDegrees(rightLowerLeg, 26.0F, 0.0F, 0.0F)
        });
        actionAnim.put(OTWUltraPunch.ULTRA_PUNCH, new PosedActionAnimation.Builder<OTWEntity>()
                .addPose(StandEntityAction.Phase.BUTTON_HOLD, new ModelPoseTransition<>(idlePose, ultraPunchPose1))
                .addPose(StandEntityAction.Phase.WINDUP, new ModelPoseTransitionMultiple.Builder<>(ultraPunchPose1)
                        .addPose(0.55F, ultraPunchPose1)
                        // The arm keeps its windup until the very end, then the punch lands.
                        .addPose(0.92F, ultraPunchPose2)
                        .build(ultraPunchImpact))
                .addPose(StandEntityAction.Phase.RECOVERY, new ModelPoseTransitionMultiple.Builder<>(ultraPunchImpact)
                        .addPose(0.55F, ultraPunchImpact)
                        .build(idlePose))
                .build(idlePose));

        super.initActionPoses();
        initBlockPose();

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

        // Kick barrage: the stand keeps its left leg planted and bends the whole back
        // backwards and to the left, so that the torso lies almost horizontally, the kicking
        // right leg is the upper one and the planted left leg points straight down. Only the
        // right leg kicks: it is drawn back and then thrown forward, the left one never moves.
        RotationAngle[] kickBody = new RotationAngle[] {
                RotationAngle.fromDegrees(body, 0.0F, 0.0F, 0.0F),
                // Backwards (x rotates the torso up axis towards +z) and to the left (+z roll).
                RotationAngle.fromDegrees(upperPart, 88F, 0.0F, 18F),
                // Tucked in close to the body, out of the way of the kick.
                RotationAngle.fromDegrees(leftArm, -65F, 0.0F, -22F),
                RotationAngle.fromDegrees(leftForeArm, -70F, 0.0F, 10F),
                RotationAngle.fromDegrees(rightArm, -60F, 0.0F, 26F),
                RotationAngle.fromDegrees(rightForeArm, -75F, 0.0F, -10F),
                // The supporting leg is straight down, so it reaches the ground.
                RotationAngle.fromDegrees(leftLeg, 4F, -4F, -6F),
                RotationAngle.fromDegrees(leftLowerLeg, 2F, 0.0F, 0.0F)
        };
        // The kicking leg is pulled back, the knee bent - ready for the next kick.
        ModelPose<OTWEntity> kickChamberPose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -58F, 8F, -6F),
                RotationAngle.fromDegrees(rightLowerLeg, 68F, 0.0F, 0.0F)
        }));
        // ... and thrown straight forward, the shin snapping out to the full length.
        ModelPose<OTWEntity> kickKickPose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -96F, 8F, -6F),
                RotationAngle.fromDegrees(rightLowerLeg, 4F, 0.0F, 0.0F)
        }));
        // The stance the leg returns to between the kicks: still up on the left leg only.
        ModelPose<OTWEntity> kickStancePose = new ModelPose<>(concat(kickBody, new RotationAngle[] {
                RotationAngle.fromDegrees(rightLeg, -70F, 8F, -6F),
                RotationAngle.fromDegrees(rightLowerLeg, 76F, 0.0F, 0.0F)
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
            this.kickBarrageAnim.addSwings(entity, HandSide.RIGHT, this.ticks);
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
