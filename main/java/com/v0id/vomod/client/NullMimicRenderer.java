/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.MobRenderer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 */
package com.v0id.vomod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.v0id.vomod.NullMimicModel;
import com.v0id.vomod.entity.NullMimicEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class NullMimicRenderer
extends MobRenderer<NullMimicEntity, NullMimicModel<NullMimicEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/mimic.png");

    public NullMimicRenderer(EntityRendererProvider.Context context) {
        super(context, new NullMimicModel(context.bakeLayer(NullMimicModel.LAYER_LOCATION)), 0.5f);
    }

    public void render(NullMimicEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        float shakeX = (entity.level().random.nextFloat() - 0.5f) * 0.05f;
        float shakeY = (entity.level().random.nextFloat() - 0.5f) * 0.05f;
        poseStack.translate(shakeX, shakeY, 0.0f);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        poseStack.popPose();
    }

    public ResourceLocation getTextureLocation(NullMimicEntity entity) {
        return TEXTURE;
    }
}

