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
import com.v0id.vomod.NullShadeModel;
import com.v0id.vomod.entity.NullShadeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class NullShadeRenderer
extends MobRenderer<NullShadeEntity, NullShadeModel<NullShadeEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/null_shade.png");

    public NullShadeRenderer(EntityRendererProvider.Context context) {
        super(context, new NullShadeModel(context.bakeLayer(NullShadeModel.LAYER_LOCATION)), 0.5f);
    }

    public void render(NullShadeEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.isInvisible()) {
            return;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    public ResourceLocation getTextureLocation(NullShadeEntity entity) {
        return TEXTURE;
    }
}

