package com.v0id.vomod.client;

import com.v0id.vomod.entity.OriginMinion3Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OriginMinion3Renderer extends MobRenderer<OriginMinion3Entity, OriginMinion3Model<OriginMinion3Entity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/null_watcher.png");

    public OriginMinion3Renderer(EntityRendererProvider.Context context) {
        super(context, new OriginMinion3Model<>(context.bakeLayer(OriginMinion3Model.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OriginMinion3Entity entity) {
        return TEXTURE;
    }
}
