/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.animation.AnimationChannel
 *  net.minecraft.client.animation.AnimationChannel$Interpolations
 *  net.minecraft.client.animation.AnimationChannel$Targets
 *  net.minecraft.client.animation.AnimationDefinition
 *  net.minecraft.client.animation.AnimationDefinition$Builder
 *  net.minecraft.client.animation.Keyframe
 *  net.minecraft.client.animation.KeyframeAnimations
 *  net.minecraft.client.model.HierarchicalModel
 *  net.minecraft.client.model.geom.ModelLayerLocation
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeDeformation
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 */
package com.v0id.vomod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.v0id.vomod.entity.NullOriginBoss;
import com.v0id.vomod.entity.NullOriginEntity;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class NullOriginModel<T extends Entity>
extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_origin"), "main");
    private final ModelPart root;
    private final ModelPart bone9;
    private final ModelPart bone8;
    private final ModelPart bone7;
    private final ModelPart bone6;
    private final ModelPart bone5;
    private final ModelPart bone4;
    private final ModelPart head;
    private final ModelPart bone;
    private final ModelPart tentacles;
    private final ModelPart tentacles2;
    private final ModelPart bone2;
    private final ModelPart tentacles3;
    private final ModelPart tentacles4;
    private final ModelPart tentacles5;
    private final ModelPart bone3;
    private final ModelPart tentacles6;
    private final ModelPart tentacles7;
    private final ModelPart bb_main;
    public static final AnimationDefinition originWalkAnim = AnimationDefinition.Builder.withLength((float)3.0f).looping().addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5407f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5417f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.2073f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.2083f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.124f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.6657f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.6667f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.3323f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.3333f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone7", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)24.7873f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.75f, KeyframeAnimations.degreeVec((float)17.2873f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)-27.7127f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)24.7873f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.875f, KeyframeAnimations.degreeVec((float)17.2873f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)-27.7127f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)-0.2127f, (float)-3.7419f, (float)6.5045f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone4", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)-32.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.75f, KeyframeAnimations.degreeVec((float)-22.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)-32.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.875f, KeyframeAnimations.degreeVec((float)-22.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)-5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone5", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)25.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.75f, KeyframeAnimations.degreeVec((float)20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)-20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)25.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.875f, KeyframeAnimations.degreeVec((float)20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)-20.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone6", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)30.0f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.75f, KeyframeAnimations.degreeVec((float)22.5f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)-20.0f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)30.0f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.875f, KeyframeAnimations.degreeVec((float)22.5f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)-20.0f, (float)-10.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)2.4644f, (float)-2.507f, (float)0.3266f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone8", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)-32.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)37.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)-32.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)37.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)2.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM)})).addAnimation("bone9", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(0.5f, KeyframeAnimations.degreeVec((float)42.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(1.5417f, KeyframeAnimations.degreeVec((float)-27.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(2.625f, KeyframeAnimations.degreeVec((float)42.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.6667f, KeyframeAnimations.degreeVec((float)-27.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(4.125f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.CATMULLROM)})).build();

    public NullOriginModel(ModelPart root) {
        this.root = root;
        this.bone9 = root.getChild("bone9");
        this.bone8 = root.getChild("bone8");
        this.bone7 = root.getChild("bone7");
        this.bone6 = root.getChild("bone6");
        this.bone5 = root.getChild("bone5");
        this.bone4 = root.getChild("bone4");
        this.head = root.getChild("head");
        this.bone = root.getChild("bone");
        this.tentacles = this.bone.getChild("tentacles");
        this.tentacles2 = this.bone.getChild("tentacles2");
        this.bone2 = this.bone.getChild("bone2");
        this.tentacles3 = this.bone2.getChild("tentacles3");
        this.tentacles4 = this.bone2.getChild("tentacles4");
        this.tentacles5 = this.bone.getChild("tentacles5");
        this.bone3 = this.bone.getChild("bone3");
        this.tentacles6 = this.bone3.getChild("tentacles6");
        this.tentacles7 = this.bone3.getChild("tentacles7");
        this.bb_main = root.getChild("bb_main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition bone9 = partdefinition.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(20, 33).addBox(-8.0f, -16.0f, -8.0f, 16.0f, 47.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-16.0f, (float)-56.0f, (float)0.0f));
        PartDefinition bone8 = partdefinition.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(20, 33).addBox(-8.0f, -16.0f, -8.0f, 16.0f, 45.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)31.0f, (float)-56.0f, (float)0.0f));
        PartDefinition bone7 = partdefinition.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(17, 37).addBox(-7.0f, 14.0f, 0.0f, 14.0f, 16.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offset((float)16.0f, (float)-22.0f, (float)0.0f));
        PartDefinition bone6 = partdefinition.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(45, 48).addBox(-8.0f, 21.0f, -8.0f, 16.0f, 26.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)16.0f, (float)-23.0f, (float)0.0f));
        PartDefinition bone5 = partdefinition.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(20, 33).addBox(-8.0f, 2.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)16.0f, (float)-26.0f, (float)0.0f));
        PartDefinition bone4 = partdefinition.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(22, 46).addBox(-8.0f, -3.9896f, -3.0251f, 16.0f, 50.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-21.0f, (float)0.0f));
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 51).addBox(-8.0f, -30.0f, -15.0f, 32.0f, 30.0f, 34.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-72.0f, (float)0.0f));
        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(15, 71).addBox(-8.0f, -19.0f, 7.0f, 32.0f, 40.0f, 17.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-46.0f, (float)0.0f));
        PartDefinition tentacles = bone.addOrReplaceChild("tentacles", CubeListBuilder.create().texOffs(15, 81).addBox(19.0f, -81.0f, 15.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).texOffs(15, 81).mirror().addBox(-56.0f, -81.0f, 15.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)70.0f, (float)0.0f));
        PartDefinition cube_r1 = tentacles.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(15, 81).mirror().addBox(-56.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-38.0f, (float)-64.0f, (float)29.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition cube_r2 = tentacles.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(15, 81).addBox(19.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)38.0f, (float)-64.0f, (float)29.0f, (float)0.0f, (float)0.7854f, (float)0.0f));
        PartDefinition tentacles2 = bone.addOrReplaceChild("tentacles2", CubeListBuilder.create().texOffs(15, 81).addBox(-53.5411f, -24.0f, -29.8022f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-57.0f, (float)-26.0f, (float)37.0f, (float)-0.0168f, (float)0.1305f, (float)3.0991f));
        PartDefinition cube_r3 = tentacles2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 81).addBox(19.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-34.5411f, (float)-7.0f, (float)-15.8022f, (float)0.0f, (float)0.7854f, (float)0.0f));
        PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation((float)-3.0f, (float)90.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition tentacles3 = bone2.addOrReplaceChild("tentacles3", CubeListBuilder.create().texOffs(15, 81).addBox(19.0f, -81.0f, 15.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r4 = tentacles3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(15, 81).addBox(19.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)38.0f, (float)-64.0f, (float)29.0f, (float)0.0f, (float)0.7854f, (float)0.0f));
        PartDefinition tentacles4 = bone2.addOrReplaceChild("tentacles4", CubeListBuilder.create().texOffs(15, 81).addBox(-53.5411f, -24.0f, -29.8022f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-57.0f, (float)-96.0f, (float)37.0f, (float)-0.0168f, (float)0.1305f, (float)3.0991f));
        PartDefinition cube_r5 = tentacles4.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(14, 81).addBox(19.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-34.5411f, (float)-7.0f, (float)-15.8022f, (float)0.0f, (float)0.7854f, (float)0.0f));
        PartDefinition tentacles5 = bone.addOrReplaceChild("tentacles5", CubeListBuilder.create().texOffs(15, 81).mirror().addBox(16.5411f, -24.0f, -29.8022f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)57.0f, (float)-26.0f, (float)37.0f, (float)-0.0168f, (float)-0.1305f, (float)-3.0991f));
        PartDefinition cube_r6 = tentacles5.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(16, 81).mirror().addBox(-56.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)34.5411f, (float)-7.0f, (float)-15.8022f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation((float)3.0f, (float)90.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.0873f));
        PartDefinition tentacles6 = bone3.addOrReplaceChild("tentacles6", CubeListBuilder.create().texOffs(15, 81).mirror().addBox(-56.0f, -81.0f, 15.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r7 = tentacles6.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(15, 81).mirror().addBox(-56.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)-38.0f, (float)-64.0f, (float)29.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition tentacles7 = bone3.addOrReplaceChild("tentacles7", CubeListBuilder.create().texOffs(15, 81).mirror().addBox(16.5411f, -24.0f, -29.8022f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)57.0f, (float)-96.0f, (float)37.0f, (float)-0.0168f, (float)-0.1305f, (float)-3.0991f));
        PartDefinition cube_r8 = tentacles7.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(14, 81).mirror().addBox(-56.0f, -17.0f, 0.0f, 37.0f, 6.0f, 5.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)34.5411f, (float)-7.0f, (float)-15.8022f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(22, 66).addBox(-6.0f, -64.0f, -6.0f, 30.0f, 16.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(32, 41).addBox(-8.0f, -80.0f, -8.0f, 32.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(22, 59).addBox(-8.0f, -96.0f, -8.0f, 32.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128, (int)128);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof NullOriginEntity) {
            NullOriginEntity origin = (NullOriginEntity)((Object)entity);
            this.animate(origin.walkAnimationState, originWalkAnim, ageInTicks);
        }
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.bone9.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone6.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone4.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    public ModelPart root() {
        return this.root;
    }
}

