/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.HumanoidModel
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.HumanoidMobRenderer
 *  net.minecraft.resources.ResourceLocation
 */
package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullWatcherEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NullWatcherRenderer
extends HumanoidMobRenderer<NullWatcherEntity, HumanoidModel<NullWatcherEntity>> {
    private static final ResourceLocation TEXTURE_BLACK = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/black.png");
    private static final ResourceLocation TEXTURE_REVEALED = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/null_watcher.png");

    public NullWatcherRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    public ResourceLocation getTextureLocation(NullWatcherEntity entity) {
        return entity.isAngry() ? TEXTURE_REVEALED : TEXTURE_BLACK;
    }
}

