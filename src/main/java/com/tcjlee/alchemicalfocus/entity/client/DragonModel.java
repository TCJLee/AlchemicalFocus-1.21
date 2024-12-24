package com.tcjlee.alchemicalfocus.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.entity.custom.DragonEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class DragonModel<T extends DragonEntity> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(AlchemicalFocusMod.MODID, "dragon"), "main");
    private final ModelPart Body;
    private final ModelPart Tail;
    private final ModelPart Tail2;
    private final ModelPart Tail3;
    private final ModelPart Tail4;
    private final ModelPart TailEnd;
    private final ModelPart LeftLeg;
    private final ModelPart Calf;
    private final ModelPart Foot;
    private final ModelPart RightLeg;
    private final ModelPart Calf2;
    private final ModelPart Foot2;
    private final ModelPart UpperBody;
    private final ModelPart LeftArm;
    private final ModelPart Forearm;
    private final ModelPart RightArm;
    private final ModelPart Forearm2;
    private final ModelPart NeckHead;
    private final ModelPart HeadMouth;
    private final ModelPart Mouth;
    private final ModelPart Lower;
    private final ModelPart Upper;
    private final ModelPart Head;
    private final ModelPart LeftHorn;
    private final ModelPart Horn2;
    private final ModelPart Horn3;
    private final ModelPart RightHorn;
    private final ModelPart Horn4;
    private final ModelPart Horn5;
    private final ModelPart LeftWing;
    private final ModelPart RightWing;

    public DragonModel(ModelPart root) {
        this.Body = root.getChild("Body");
        this.Tail = this.Body.getChild("Tail");
        this.Tail2 = this.Tail.getChild("Tail2");
        this.Tail3 = this.Tail2.getChild("Tail3");
        this.Tail4 = this.Tail3.getChild("Tail4");
        this.TailEnd = this.Tail4.getChild("TailEnd");
        this.LeftLeg = this.Body.getChild("LeftLeg");
        this.Calf = this.LeftLeg.getChild("Calf");
        this.Foot = this.Calf.getChild("Foot");
        this.RightLeg = this.Body.getChild("RightLeg");
        this.Calf2 = this.RightLeg.getChild("Calf2");
        this.Foot2 = this.Calf2.getChild("Foot2");
        this.UpperBody = this.Body.getChild("UpperBody");
        this.LeftArm = this.UpperBody.getChild("LeftArm");
        this.Forearm = this.LeftArm.getChild("Forearm");
        this.RightArm = this.UpperBody.getChild("RightArm");
        this.Forearm2 = this.RightArm.getChild("Forearm2");
        this.NeckHead = this.UpperBody.getChild("NeckHead");
        this.HeadMouth = this.NeckHead.getChild("HeadMouth");
        this.Mouth = this.HeadMouth.getChild("Mouth");
        this.Lower = this.Mouth.getChild("Lower");
        this.Upper = this.Mouth.getChild("Upper");
        this.Head = this.HeadMouth.getChild("Head");
        this.LeftHorn = this.Head.getChild("LeftHorn");
        this.Horn2 = this.LeftHorn.getChild("Horn2");
        this.Horn3 = this.Horn2.getChild("Horn3");
        this.RightHorn = this.Head.getChild("RightHorn");
        this.Horn4 = this.RightHorn.getChild("Horn4");
        this.Horn5 = this.Horn4.getChild("Horn5");
        this.LeftWing = this.UpperBody.getChild("LeftWing");
        this.RightWing = this.UpperBody.getChild("RightWing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Lower_r1 = Body.addOrReplaceChild("Lower_r1", CubeListBuilder.create().texOffs(0, 25).addBox(-4.0F, -3.5F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.5F, -4.0F, 0.3491F, 0.0F, 0.0F));

        PartDefinition Tail = Body.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, -5.5F, -4.0F));

        PartDefinition TailBase_r1 = Tail.addOrReplaceChild("TailBase_r1", CubeListBuilder.create().texOffs(0, 36).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 3.0F, 1.1781F, 0.0F, 0.0F));

        PartDefinition Tail2 = Tail.addOrReplaceChild("Tail2", CubeListBuilder.create(), PartPose.offset(0.0F, 1.5F, 4.0F));

        PartDefinition Tail2_r1 = Tail2.addOrReplaceChild("Tail2_r1", CubeListBuilder.create().texOffs(42, 45).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 2.0F, 1.7017F, 0.0F, 0.0F));

        PartDefinition Tail3 = Tail2.addOrReplaceChild("Tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.0873F, 0.0F, 0.0F));

        PartDefinition Tail3_r1 = Tail3.addOrReplaceChild("Tail3_r1", CubeListBuilder.create().texOffs(68, 55).addBox(-1.0F, -3.0F, 0.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7423F, 2.0986F, 2.2253F, 0.0F, 0.0F));

        PartDefinition Tail4 = Tail3.addOrReplaceChild("Tail4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.7423F, 3.5986F, 0.1309F, 0.0F, 0.0F));

        PartDefinition Tail4_r1 = Tail4.addOrReplaceChild("Tail4_r1", CubeListBuilder.create().texOffs(18, 36).addBox(-1.0F, -3.0F, 1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.9829F, 1.7611F, 3.1416F, 0.0F, 0.0F));

        PartDefinition TailEnd = Tail4.addOrReplaceChild("TailEnd", CubeListBuilder.create().texOffs(18, 45).addBox(1.0F, -4.0F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(48, 29).addBox(1.0F, -4.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(48, 31).addBox(-2.0F, -4.0F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 48).addBox(-2.0F, -4.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.9829F, 0.2611F));

        PartDefinition TailEnd_r1 = TailEnd.addOrReplaceChild("TailEnd_r1", CubeListBuilder.create().texOffs(56, 43).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 1.5F, 3.1416F, 0.0F, 0.0F));

        PartDefinition LeftLeg = Body.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(4.0F, -7.0F, -4.0F));

        PartDefinition Hip_r1 = LeftLeg.addOrReplaceChild("Hip_r1", CubeListBuilder.create().texOffs(54, 55).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.0F, 0.0F, -0.2146F, -0.0005F, -0.0393F));

        PartDefinition Calf = LeftLeg.addOrReplaceChild("Calf", CubeListBuilder.create(), PartPose.offset(1.0F, 3.0F, 0.0F));

        PartDefinition Calf_r1 = Calf.addOrReplaceChild("Calf_r1", CubeListBuilder.create().texOffs(62, 63).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7453F, -0.0005F, -0.0393F));

        PartDefinition Foot = Calf.addOrReplaceChild("Foot", CubeListBuilder.create().texOffs(8, 56).addBox(-1.0F, 0.0F, -4.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, 2.0F));

        PartDefinition RightLeg = Body.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(-4.0F, -7.0F, -4.0F));

        PartDefinition Hip_r2 = RightLeg.addOrReplaceChild("Hip_r2", CubeListBuilder.create().texOffs(54, 55).mirror().addBox(-2.0F, -2.0F, -2.0F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -0.2146F, 0.0005F, 0.0393F));

        PartDefinition Calf2 = RightLeg.addOrReplaceChild("Calf2", CubeListBuilder.create(), PartPose.offset(-1.0F, 3.0F, 0.0F));

        PartDefinition Calf_r2 = Calf2.addOrReplaceChild("Calf_r2", CubeListBuilder.create().texOffs(62, 63).mirror().addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7453F, 0.0005F, 0.0393F));

        PartDefinition Foot2 = Calf2.addOrReplaceChild("Foot2", CubeListBuilder.create().texOffs(8, 56).mirror().addBox(-2.0F, 0.0F, -4.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 3.0F, 2.0F));

        PartDefinition UpperBody = Body.addOrReplaceChild("UpperBody", CubeListBuilder.create().texOffs(0, 14).addBox(-6.0F, -16.0F, -7.0F, 12.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition LeftArm = UpperBody.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, -15.0F, -5.0F, 0.0F, 0.0873F, 0.0F));

        PartDefinition Arm_r1 = LeftArm.addOrReplaceChild("Arm_r1", CubeListBuilder.create().texOffs(42, 34).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.568F, 1.0F, -1.1062F, -0.1745F, 0.0F, -0.2618F));

        PartDefinition Forearm = LeftArm.addOrReplaceChild("Forearm", CubeListBuilder.create(), PartPose.offset(0.568F, 1.0F, -1.1062F));

        PartDefinition Forearm_r1 = Forearm.addOrReplaceChild("Forearm_r1", CubeListBuilder.create().texOffs(14, 48).addBox(-1.0F, -2.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 5.0F, -2.0F, -0.0247F, 0.3084F, 0.0872F));

        PartDefinition RightArm = UpperBody.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -15.0F, -5.0F, 0.0F, -0.0873F, 0.0F));

        PartDefinition Arm_r2 = RightArm.addOrReplaceChild("Arm_r2", CubeListBuilder.create().texOffs(0, 44).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5642F, 1.0F, -1.019F, -0.1745F, 0.0F, 0.2618F));

        PartDefinition Forearm2 = RightArm.addOrReplaceChild("Forearm2", CubeListBuilder.create(), PartPose.offset(-1.5642F, 1.0F, -1.019F));

        PartDefinition Forearm_r2 = Forearm2.addOrReplaceChild("Forearm_r2", CubeListBuilder.create().texOffs(52, 8).addBox(-1.0F, -2.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 5.0F, -2.0F, -0.0247F, -0.3084F, -0.0872F));

        PartDefinition NeckHead = UpperBody.addOrReplaceChild("NeckHead", CubeListBuilder.create().texOffs(56, 49).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.0F, -6.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition HeadMouth = NeckHead.addOrReplaceChild("HeadMouth", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.0F, 0.5F, 0.0873F, 0.0F, 0.0F));

        PartDefinition Mouth = HeadMouth.addOrReplaceChild("Mouth", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.091F, -2.0834F, 0.2182F, 0.0F, 0.0F));

        PartDefinition Lower = Mouth.addOrReplaceChild("Lower", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -3.0F));

        PartDefinition ToothBR_r1 = Lower.addOrReplaceChild("ToothBR_r1", CubeListBuilder.create().texOffs(52, 16).addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 50).addBox(3.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.3105F, -3.2316F, 0.2618F, 0.0F, 0.0F));

        PartDefinition ToothR_r1 = Lower.addOrReplaceChild("ToothR_r1", CubeListBuilder.create().texOffs(38, 52).addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(52, 31).addBox(3.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.8105F, -5.1566F, 0.2618F, 0.0F, 0.0F));

        PartDefinition LowerMouth_r1 = Lower.addOrReplaceChild("LowerMouth_r1", CubeListBuilder.create().texOffs(32, 14).addBox(-2.0F, -1.0F, -4.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition Upper = Mouth.addOrReplaceChild("Upper", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition ToothR_r2 = Upper.addOrReplaceChild("ToothR_r2", CubeListBuilder.create().texOffs(14, 44).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(18, 42).addBox(2.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -0.2409F, -10.5384F, -0.0436F, 0.0F, 0.0F));

        PartDefinition UpperMouth_r1 = Upper.addOrReplaceChild("UpperMouth_r1", CubeListBuilder.create().texOffs(24, 25).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -5.0F, -0.0436F, 0.0F, 0.0F));

        PartDefinition Head = HeadMouth.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.909F, -1.0834F));

        PartDefinition RightEye_r1 = Head.addOrReplaceChild("RightEye_r1", CubeListBuilder.create().texOffs(52, 29).addBox(0.0F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -3.5F, -6.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition LeftEye_r1 = Head.addOrReplaceChild("LeftEye_r1", CubeListBuilder.create().texOffs(52, 18).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -3.5F, -6.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition Head_r1 = Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -5.0F, -5.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition LeftHorn = Head.addOrReplaceChild("LeftHorn", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5F, -6.5F, 1.0F, -0.0443F, 0.2181F, -0.0039F));

        PartDefinition HornBase_r1 = LeftHorn.addOrReplaceChild("HornBase_r1", CubeListBuilder.create().texOffs(48, 21).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.75F, 1.5F, 0.48F, 0.0F, 0.0F));

        PartDefinition Horn2 = LeftHorn.addOrReplaceChild("Horn2", CubeListBuilder.create(), PartPose.offset(0.5F, 0.75F, 1.5F));

        PartDefinition Horn2_r1 = Horn2.addOrReplaceChild("Horn2_r1", CubeListBuilder.create().texOffs(66, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.825F, 3.9567F, 0.1745F, 0.0F, 0.0F));

        PartDefinition Horn3 = Horn2.addOrReplaceChild("Horn3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Horn3_r1 = Horn3.addOrReplaceChild("Horn3_r1", CubeListBuilder.create().texOffs(32, 21).addBox(0.0F, -2.0F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.1723F, 7.2013F, -0.1745F, 0.0F, 0.0F));

        PartDefinition RightHorn = Head.addOrReplaceChild("RightHorn", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5F, -6.5F, 1.0F, -0.0443F, -0.2181F, 0.0039F));

        PartDefinition HornBase_r2 = RightHorn.addOrReplaceChild("HornBase_r2", CubeListBuilder.create().texOffs(50, 0).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.75F, 1.5F, 0.48F, 0.0F, 0.0F));

        PartDefinition Horn4 = RightHorn.addOrReplaceChild("Horn4", CubeListBuilder.create(), PartPose.offset(-0.5F, 0.75F, 1.5F));

        PartDefinition Horn2_r2 = Horn4.addOrReplaceChild("Horn2_r2", CubeListBuilder.create().texOffs(68, 6).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.825F, 3.9567F, 0.1745F, 0.0F, 0.0F));

        PartDefinition Horn5 = Horn4.addOrReplaceChild("Horn5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Horn3_r2 = Horn5.addOrReplaceChild("Horn3_r2", CubeListBuilder.create().texOffs(40, 21).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.1723F, 7.2013F, -0.1745F, 0.0F, 0.0F));

        PartDefinition LeftWing = UpperBody.addOrReplaceChild("LeftWing", CubeListBuilder.create(), PartPose.offsetAndRotation(1.9211F, -14.1769F, -4.0F, 0.2317F, -0.3405F, -0.0786F));

        PartDefinition WingInner_r1 = LeftWing.addOrReplaceChild("WingInner_r1", CubeListBuilder.create().texOffs(24, 63).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4633F, 7.9173F, 1.0F, 0.0F, 0.0F, -0.2618F));

        PartDefinition WingMiddle_r1 = LeftWing.addOrReplaceChild("WingMiddle_r1", CubeListBuilder.create().texOffs(8, 62).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6512F, 4.285F, 1.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition WingOuter_r1 = LeftWing.addOrReplaceChild("WingOuter_r1", CubeListBuilder.create().texOffs(0, 55).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1512F, 0.035F, 1.0F, 0.0F, 0.0F, -0.6981F));

        PartDefinition WingFlap_r1 = LeftWing.addOrReplaceChild("WingFlap_r1", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, -10.0F, -1.0F, 8.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5789F, -0.8231F, 1.5F, 0.0F, 0.0F, 1.0908F));

        PartDefinition WingBone_r1 = LeftWing.addOrReplaceChild("WingBone_r1", CubeListBuilder.create().texOffs(30, 48).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0789F, -1.8231F, 1.0F, 0.0F, 0.0F, 1.0036F));

        PartDefinition RightWing = UpperBody.addOrReplaceChild("RightWing", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.9211F, -14.1769F, -4.0F, 0.2317F, 0.3405F, 0.0786F));

        PartDefinition WingInner_r2 = RightWing.addOrReplaceChild("WingInner_r2", CubeListBuilder.create().texOffs(54, 63).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4633F, 7.9173F, 1.0F, 0.0F, 0.0F, 0.2618F));

        PartDefinition WingMiddle_r2 = RightWing.addOrReplaceChild("WingMiddle_r2", CubeListBuilder.create().texOffs(16, 62).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6512F, 4.285F, 1.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition WingOuter_r2 = RightWing.addOrReplaceChild("WingOuter_r2", CubeListBuilder.create().texOffs(46, 55).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1512F, 0.035F, 1.0F, 0.0F, 0.0F, 0.6981F));

        PartDefinition WingFlap_r2 = RightWing.addOrReplaceChild("WingFlap_r2", CubeListBuilder.create().texOffs(24, 34).addBox(-7.0F, -10.0F, -1.0F, 8.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5789F, -0.8231F, 1.5F, 0.0F, 0.0F, -1.0908F));

        PartDefinition WingBone_r2 = RightWing.addOrReplaceChild("WingBone_r2", CubeListBuilder.create().texOffs(38, 55).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0789F, -1.8231F, 1.0F, 0.0F, 0.0F, -1.0036F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(DragonEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(netHeadYaw, headPitch);

        this.animateWalk(DragonAnimations.ANIM_DRAGON_FLYING, limbSwing, limbSwingAmount, 1f, 1f);
        this.animate(entity.idleAnimationState, DragonAnimations.ANIM_DRAGON_FLYING, ageInTicks, 1f);
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.NeckHead.yRot = headYaw * ((float)Math.PI / 180f);
        this.NeckHead.xRot = headPitch *  ((float)Math.PI / 180f);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return Body;
    }
}
