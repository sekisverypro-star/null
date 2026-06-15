package com.v0id.vomod.client;

import com.v0id.vomod.entity.OS245InteractEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OS245InteractRenderer extends HumanoidMobRenderer<OS245InteractEntity, HumanoidModel<OS245InteractEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/os245.png");

    public OS245InteractRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OS245InteractEntity entity) {
        return TEXTURE;
    }
}
