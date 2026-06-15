package com.v0id.vomod.client;

import com.v0id.vomod.entity.OriginMinion1Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OriginMinion1Renderer extends MobRenderer<OriginMinion1Entity, OriginMinion1Model<OriginMinion1Entity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/origin_minion_1.png");

    public OriginMinion1Renderer(EntityRendererProvider.Context context) {
        super(context, new OriginMinion1Model<>(context.bakeLayer(OriginMinion1Model.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OriginMinion1Entity entity) {
        return TEXTURE;
    }
}
