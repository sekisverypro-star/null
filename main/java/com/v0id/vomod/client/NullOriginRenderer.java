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
import com.v0id.vomod.NullOriginModel;
import com.v0id.vomod.entity.NullOriginEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class NullOriginRenderer
extends MobRenderer<NullOriginEntity, NullOriginModel<NullOriginEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/origintexture.png");

    public NullOriginRenderer(EntityRendererProvider.Context context) {
        super(context, new NullOriginModel(context.bakeLayer(NullOriginModel.LAYER_LOCATION)), 3.0f);
    }

    public void render(NullOriginEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(2.0f, 2.0f, 2.0f);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        poseStack.popPose();
    }

    public ResourceLocation getTextureLocation(NullOriginEntity entity) {
        return TEXTURE;
    }
}

