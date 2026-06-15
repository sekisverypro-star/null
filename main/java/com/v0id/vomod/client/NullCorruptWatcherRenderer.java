package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullCorruptWatcherEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NullCorruptWatcherRenderer
extends HumanoidMobRenderer<NullCorruptWatcherEntity, HumanoidModel<NullCorruptWatcherEntity>> {
    private static final ResourceLocation TEXTURE_BLACK = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/black.png");

    public NullCorruptWatcherRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(NullCorruptWatcherEntity entity) {
        return TEXTURE_BLACK;
    }
}
