package com.v0id.vomod.client;

import com.v0id.vomod.entity.OS245WatchEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OS245WatchRenderer extends HumanoidMobRenderer<OS245WatchEntity, HumanoidModel<OS245WatchEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/os245.png");

    public OS245WatchRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OS245WatchEntity entity) {
        return TEXTURE;
    }
}
