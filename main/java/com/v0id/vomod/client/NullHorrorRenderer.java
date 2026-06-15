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
import com.v0id.vomod.NullHorrorModel;
import com.v0id.vomod.entity.NullHorrorEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class NullHorrorRenderer
extends MobRenderer<NullHorrorEntity, NullHorrorModel<NullHorrorEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/null_horror_revealed.png");

    public NullHorrorRenderer(EntityRendererProvider.Context context) {
        super(context, new NullHorrorModel(context.bakeLayer(NullHorrorModel.LAYER_LOCATION)), 2.0f);
    }

    public void render(NullHorrorEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        float shakeX = (entity.level().random.nextFloat() - 0.5f) * 0.1f;
        float shakeY = (float)(Math.sin((double)entity.tickCount * 0.15) * (double)0.15f) + (entity.level().random.nextFloat() - 0.5f) * 0.1f;
        float shakeZ = (entity.level().random.nextFloat() - 0.5f) * 0.1f;
        poseStack.translate(shakeX, shakeY, shakeZ);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        poseStack.popPose();
    }

    public ResourceLocation getTextureLocation(NullHorrorEntity entity) {
        return TEXTURE;
    }
}

