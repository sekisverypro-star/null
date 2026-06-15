package com.v0id.vomod.client;

import com.v0id.vomod.entity.OriginMinion2Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OriginMinion2Renderer extends MobRenderer<OriginMinion2Entity, OriginMinion2Model<OriginMinion2Entity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/origin_minion_2.png");

    public OriginMinion2Renderer(EntityRendererProvider.Context context) {
        super(context, new OriginMinion2Model<>(context.bakeLayer(OriginMinion2Model.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OriginMinion2Entity entity) {
        return TEXTURE;
    }
}
