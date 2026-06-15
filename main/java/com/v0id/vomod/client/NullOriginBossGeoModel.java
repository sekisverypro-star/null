package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullOriginBoss;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class NullOriginBossGeoModel extends DefaultedEntityGeoModel<NullOriginBoss> {

    public NullOriginBossGeoModel() {
        super(ResourceLocation.fromNamespaceAndPath("nullmod", "null_origin"));
    }

    @Override
    public ResourceLocation getModelResource(NullOriginBoss animatable) {
        return ResourceLocation.fromNamespaceAndPath("nullmod", "geo/null_origin.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NullOriginBoss animatable) {
        return ResourceLocation.fromNamespaceAndPath("nullmod", "textures/entity/origintexture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NullOriginBoss animatable) {
        return ResourceLocation.fromNamespaceAndPath("nullmod", "animations/null_origin.animation.json");
    }
}
