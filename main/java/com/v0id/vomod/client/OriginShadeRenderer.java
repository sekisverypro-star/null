package com.v0id.vomod.client;

import com.v0id.vomod.NullShadeModel;
import com.v0id.vomod.entity.OriginShadeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class OriginShadeRenderer extends MobRenderer<OriginShadeEntity, NullShadeModel<OriginShadeEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/null_shade.png");

    public OriginShadeRenderer(EntityRendererProvider.Context context) {
        super(context, new NullShadeModel<>(context.bakeLayer(NullShadeModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(OriginShadeEntity entity) {
        return TEXTURE;
    }
}
