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
import com.v0id.vomod.entity.NullMimicEntity;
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

public class NullMimicModel<T extends Entity>
extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_mimic"), "main");
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart headwear;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;
    public static final AnimationDefinition nullmimicchase = AnimationDefinition.Builder.withLength((float)0.4583f).looping().addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)22.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0823f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0833f, KeyframeAnimations.posVec((float)0.0f, (float)-1.4f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.posVec((float)0.0f, (float)-1.4f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.posVec((float)0.0f, (float)-1.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("headwear", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)88.9124f, (float)-25.8654f, (float)87.1876f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.249f, KeyframeAnimations.degreeVec((float)88.9124f, (float)-25.8654f, (float)87.1876f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.25f, KeyframeAnimations.degreeVec((float)100.5442f, (float)-25.8654f, (float)87.1876f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2907f, KeyframeAnimations.degreeVec((float)100.5442f, (float)-25.8654f, (float)87.1876f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2917f, KeyframeAnimations.degreeVec((float)93.008f, (float)-26.4295f, (float)92.7163f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.degreeVec((float)2.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("right_arm", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.posVec((float)0.0f, (float)-1.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.posVec((float)0.0f, (float)-1.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.degreeVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.degreeVec((float)2.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("left_arm", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.posVec((float)0.0f, (float)-1.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.posVec((float)0.0f, (float)-1.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0823f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0833f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.124f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.125f, KeyframeAnimations.degreeVec((float)30.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1657f, KeyframeAnimations.degreeVec((float)30.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1667f, KeyframeAnimations.degreeVec((float)12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.degreeVec((float)12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.249f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.25f, KeyframeAnimations.degreeVec((float)12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2907f, KeyframeAnimations.degreeVec((float)12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2917f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3323f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3333f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.124f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.125f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1657f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1667f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.249f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.25f, KeyframeAnimations.posVec((float)0.0f, (float)-4.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2907f, KeyframeAnimations.posVec((float)0.0f, (float)-4.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2917f, KeyframeAnimations.posVec((float)0.0f, (float)-4.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3323f, KeyframeAnimations.posVec((float)0.0f, (float)-4.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3333f, KeyframeAnimations.posVec((float)0.0f, (float)-4.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.scaleVec((double)1.0, (double)1.0, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.124f, KeyframeAnimations.scaleVec((double)1.0, (double)1.0, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.125f, KeyframeAnimations.scaleVec((double)1.0, (double)0.6f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.249f, KeyframeAnimations.scaleVec((double)1.0, (double)0.6f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.25f, KeyframeAnimations.scaleVec((double)1.0, (double)0.8f, (double)1.0), AnimationChannel.Interpolations.LINEAR)})).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)-12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0823f, KeyframeAnimations.degreeVec((float)-12.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0833f, KeyframeAnimations.degreeVec((float)-7.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.124f, KeyframeAnimations.degreeVec((float)-7.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.125f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1657f, KeyframeAnimations.degreeVec((float)5.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1667f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2073f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2083f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2907f, KeyframeAnimations.degreeVec((float)17.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.2917f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3323f, KeyframeAnimations.degreeVec((float)15.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3333f, KeyframeAnimations.degreeVec((float)32.5f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0823f, KeyframeAnimations.posVec((float)0.0f, (float)0.0f, (float)-1.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0833f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1657f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.1667f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3323f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3333f, KeyframeAnimations.posVec((float)0.0f, (float)-2.0f, (float)-2.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.scaleVec((double)1.0, (double)0.6f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0823f, KeyframeAnimations.scaleVec((double)1.0, (double)0.6f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.0833f, KeyframeAnimations.scaleVec((double)1.0, (double)0.7f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.124f, KeyframeAnimations.scaleVec((double)1.0, (double)0.7f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.125f, KeyframeAnimations.scaleVec((double)1.0, (double)0.9f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3323f, KeyframeAnimations.scaleVec((double)1.0, (double)0.9f, (double)1.0), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.3333f, KeyframeAnimations.scaleVec((double)1.0, (double)0.5, (double)1.0), AnimationChannel.Interpolations.LINEAR)})).build();
    public static final AnimationDefinition nullmimicidle = AnimationDefinition.Builder.withLength((float)1.25f).looping().addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)10.0f, (float)0.0f, (float)0.0f), AnimationChannel.Interpolations.LINEAR)})).addAnimation("headwear", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{new Keyframe(0.0f, KeyframeAnimations.degreeVec((float)113.9106f, (float)-5.3274f, (float)112.5746f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.374f, KeyframeAnimations.degreeVec((float)113.9106f, (float)-5.3274f, (float)112.5746f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.375f, KeyframeAnimations.degreeVec((float)108.3082f, (float)-13.8187f, (float)76.5946f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.4573f, KeyframeAnimations.degreeVec((float)108.3082f, (float)-13.8187f, (float)76.5946f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.4583f, KeyframeAnimations.degreeVec((float)83.3082f, (float)-13.8187f, (float)76.5946f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.5407f, KeyframeAnimations.degreeVec((float)83.3082f, (float)-13.8187f, (float)76.5946f), AnimationChannel.Interpolations.LINEAR), new Keyframe(0.5417f, KeyframeAnimations.degreeVec((float)113.9106f, (float)-5.3274f, (float)112.5746f), AnimationChannel.Interpolations.LINEAR)})).build();

    public NullMimicModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.headwear = root.getChild("headwear");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(20, 17).addBox(-4.0f, 0.0f, -1.0f, 8.0f, 9.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-15.0f, (float)0.0f));
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)-15.0f, (float)0.0f));
        PartDefinition headwear = partdefinition.addOrReplaceChild("headwear", CubeListBuilder.create().texOffs(6, 16).addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(-0.5f)), PartPose.offsetAndRotation((float)0.0f, (float)-15.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(18, 9).addBox(-1.0f, -1.0f, -1.0f, 2.0f, 30.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-5.0f, (float)-13.0f, (float)0.0f));
        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(18, 29).mirror().addBox(-1.0f, -1.0f, -1.0f, 2.0f, 30.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)5.0f, (float)-13.0f, (float)0.0f));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(26, 6).addBox(-2.0f, 0.0f, -1.0f, 4.0f, 30.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-2.0f, (float)-6.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(15, 10).mirror().addBox(-2.0f, 0.0f, -1.0f, 4.0f, 30.0f, 2.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)2.0f, (float)-6.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof NullMimicEntity) {
            NullMimicEntity mimic = (NullMimicEntity)((Object)entity);
            NullMimicEntity.AnimationState currentState = mimic.getCurrentAnimationState();
            float t = ageInTicks * 0.05f % 0.4583f;
            if (currentState == NullMimicEntity.AnimationState.CHASE) {
                this.applyChaseAnimation(t);
            } else {
                this.applyIdleAnimation(t);
            }
        }
    }

    private void applyChaseAnimation(float t) {
        float leftLegZ;
        float leftLegY;
        float leftLegXRot;
        float rightLegZ;
        float rightLegY;
        float rightLegXRot;
        float leftArmZ;
        float leftArmY;
        float leftArmXRot;
        float rightArmZ;
        float rightArmY;
        float rightArmXRot;
        float headwearZRot;
        float headwearYRot;
        float headwearXRot;
        float bodyXRot = 22.5f;
        float bodyY = 0.0f;
        float bodyZ = 0.0f;
        float rightLegXScale = 1.0f;
        float rightLegYScale = 1.0f;
        float rightLegZScale = 1.0f;
        float leftLegXScale = 1.0f;
        float leftLegYScale = 1.0f;
        float leftLegZScale = 1.0f;
        if (t < 0.0823f) {
            bodyY = 0.0f;
            bodyZ = 0.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 15.0f;
            rightLegY = 0.0f;
            rightLegZ = 0.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 1.0f;
            rightLegZScale = 1.0f;
            leftLegXRot = -12.5f;
            leftLegY = 0.0f;
            leftLegZ = -1.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.6f;
            leftLegZScale = 1.0f;
        } else if (t < 0.0833f) {
            bodyY = 0.0f;
            bodyZ = 0.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 17.5f;
            rightLegY = 0.0f;
            rightLegZ = 0.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 1.0f;
            rightLegZScale = 1.0f;
            leftLegXRot = -7.5f;
            leftLegY = -2.0f;
            leftLegZ = -2.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.7f;
            leftLegZScale = 1.0f;
        } else if (t < 0.124f) {
            bodyY = -1.4f;
            bodyZ = -1.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 17.5f;
            rightLegY = 0.0f;
            rightLegZ = 0.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 1.0f;
            rightLegZScale = 1.0f;
            leftLegXRot = -7.5f;
            leftLegY = -2.0f;
            leftLegZ = -2.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.7f;
            leftLegZScale = 1.0f;
        } else if (t < 0.125f) {
            bodyY = -1.4f;
            bodyZ = -1.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 30.0f;
            rightLegY = 0.0f;
            rightLegZ = -1.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 5.0f;
            leftLegY = -2.0f;
            leftLegZ = -2.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.1657f) {
            bodyY = -1.4f;
            bodyZ = -1.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 30.0f;
            rightLegY = 0.0f;
            rightLegZ = -1.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 5.0f;
            leftLegY = -2.0f;
            leftLegZ = -2.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.1667f) {
            bodyY = -1.4f;
            bodyZ = -1.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 12.5f;
            rightLegY = 0.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 10.0f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.2073f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 0.0f;
            rightArmY = -1.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 0.0f;
            leftArmY = -1.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 12.5f;
            rightLegY = 0.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 10.0f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.2083f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 5.0f;
            rightLegY = -4.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 17.5f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.249f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 88.9124f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 5.0f;
            rightLegY = -4.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.6f;
            rightLegZScale = 1.0f;
            leftLegXRot = 17.5f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.25f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 100.5442f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 12.5f;
            rightLegY = -4.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.8f;
            rightLegZScale = 1.0f;
            leftLegXRot = 17.5f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.2907f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 100.5442f;
            headwearYRot = -25.8654f;
            headwearZRot = 87.1876f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 12.5f;
            rightLegY = -4.0f;
            rightLegZ = -2.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.8f;
            rightLegZScale = 1.0f;
            leftLegXRot = 17.5f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.2917f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 93.008f;
            headwearYRot = -26.4295f;
            headwearZRot = 92.7163f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 5.0f;
            rightLegY = -4.0f;
            rightLegZ = -1.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.8f;
            rightLegZScale = 1.0f;
            leftLegXRot = 15.0f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else if (t < 0.3323f) {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 93.008f;
            headwearYRot = -26.4295f;
            headwearZRot = 92.7163f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 5.0f;
            rightLegY = -4.0f;
            rightLegZ = -1.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.8f;
            rightLegZScale = 1.0f;
            leftLegXRot = 15.0f;
            leftLegY = -2.0f;
            leftLegZ = 0.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.9f;
            leftLegZScale = 1.0f;
        } else {
            bodyY = -1.0f;
            bodyZ = 0.0f;
            headwearXRot = 93.008f;
            headwearYRot = -26.4295f;
            headwearZRot = 92.7163f;
            rightArmXRot = 2.5f;
            rightArmY = -2.0f;
            rightArmZ = -1.0f;
            leftArmXRot = 2.5f;
            leftArmY = -2.0f;
            leftArmZ = -1.0f;
            rightLegXRot = 10.0f;
            rightLegY = -4.0f;
            rightLegZ = 0.0f;
            rightLegXScale = 1.0f;
            rightLegYScale = 0.8f;
            rightLegZScale = 1.0f;
            leftLegXRot = 32.5f;
            leftLegY = -2.0f;
            leftLegZ = -2.0f;
            leftLegXScale = 1.0f;
            leftLegYScale = 0.5f;
            leftLegZScale = 1.0f;
        }
        this.body.xRot = bodyXRot * ((float)Math.PI / 180);
        this.body.y += bodyY * 0.0625f;
        this.body.z += bodyZ * 0.0625f;
        this.headwear.xRot = headwearXRot * ((float)Math.PI / 180);
        this.headwear.yRot = headwearYRot * ((float)Math.PI / 180);
        this.headwear.zRot = headwearZRot * ((float)Math.PI / 180);
        this.right_arm.xRot = rightArmXRot * ((float)Math.PI / 180);
        this.right_arm.y += rightArmY * 0.0625f;
        this.right_arm.z += rightArmZ * 0.0625f;
        this.left_arm.xRot = leftArmXRot * ((float)Math.PI / 180);
        this.left_arm.y += leftArmY * 0.0625f;
        this.left_arm.z += leftArmZ * 0.0625f;
        this.right_leg.xRot = rightLegXRot * ((float)Math.PI / 180);
        this.right_leg.y += rightLegY * 0.0625f;
        this.right_leg.z += rightLegZ * 0.0625f;
        this.right_leg.xScale = rightLegXScale;
        this.right_leg.yScale = rightLegYScale;
        this.right_leg.zScale = rightLegZScale;
        this.left_leg.xRot = leftLegXRot * ((float)Math.PI / 180);
        this.left_leg.y += leftLegY * 0.0625f;
        this.left_leg.z += leftLegZ * 0.0625f;
        this.left_leg.xScale = leftLegXScale;
        this.left_leg.yScale = leftLegYScale;
        this.left_leg.zScale = leftLegZScale;
    }

    private void applyIdleAnimation(float t) {
        float headwearRotZ;
        float headwearRotY;
        float headwearRot;
        float bodyXRot = 10.0f;
        this.body.xRot = bodyXRot * ((float)Math.PI / 180);
        if (t < 0.374f) {
            headwearRot = 113.9106f;
            headwearRotY = -5.3274f;
            headwearRotZ = 112.5746f;
        } else if (t < 0.375f) {
            headwearRot = 108.3082f;
            headwearRotY = -13.8187f;
            headwearRotZ = 76.5946f;
        } else if (t < 0.4573f) {
            headwearRot = 108.3082f;
            headwearRotY = -13.8187f;
            headwearRotZ = 76.5946f;
        } else if (t < 0.4583f) {
            headwearRot = 83.3082f;
            headwearRotY = -13.8187f;
            headwearRotZ = 76.5946f;
        } else if (t < 0.5407f) {
            headwearRot = 83.3082f;
            headwearRotY = -13.8187f;
            headwearRotZ = 76.5946f;
        } else {
            headwearRot = 113.9106f;
            headwearRotY = -5.3274f;
            headwearRotZ = 112.5746f;
        }
        this.headwear.xRot = headwearRot * ((float)Math.PI / 180);
        this.headwear.yRot = headwearRotY * ((float)Math.PI / 180);
        this.headwear.zRot = headwearRotZ * ((float)Math.PI / 180);
    }

    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.headwear.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        this.left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    public ModelPart root() {
        return this.root;
    }
}

