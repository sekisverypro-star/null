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
import com.v0id.vomod.NullStalkerModel;
import com.v0id.vomod.entity.NullStalkerEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class NullStalkerRenderer
extends MobRenderer<NullStalkerEntity, NullStalkerModel<NullStalkerEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/black.png");

    public NullStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new NullStalkerModel(context.bakeLayer(NullStalkerModel.LAYER_LOCATION)), 0.5f);
    }

    public void render(NullStalkerEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(1.5f, 1.5f, 1.5f);
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        poseStack.popPose();
    }

    public ResourceLocation getTextureLocation(NullStalkerEntity entity) {
        return TEXTURE;
    }
}

