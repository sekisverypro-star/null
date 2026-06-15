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

import com.v0id.vomod.entity.NullCopycatEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NullCopycatRenderer
extends HumanoidMobRenderer<NullCopycatEntity, HumanoidModel<NullCopycatEntity>> {
    public NullCopycatRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
    }

    public ResourceLocation getTextureLocation(NullCopycatEntity entity) {
        String customSkin = entity.getCustomSkin();
        if (customSkin != null && !customSkin.isEmpty()) {
            return ResourceLocation.parse((String)customSkin);
        }
        return ResourceLocation.fromNamespaceAndPath((String)"minecraft", (String)"textures/entity/steve.png");
    }
}

