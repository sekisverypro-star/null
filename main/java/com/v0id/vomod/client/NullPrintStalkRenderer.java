/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.MobRenderer
 *  net.minecraft.resources.ResourceLocation
 */
package com.v0id.vomod.client;

import com.v0id.vomod.NullPrintModel;
import com.v0id.vomod.entity.NullPrintStalkEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NullPrintStalkRenderer
extends MobRenderer<NullPrintStalkEntity, NullPrintModel<NullPrintStalkEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"textures/entity/null_print.png");

    public NullPrintStalkRenderer(EntityRendererProvider.Context context) {
        super(context, new NullPrintModel(context.bakeLayer(NullPrintModel.LAYER_LOCATION)), 0.3f);
    }

    public ResourceLocation getTextureLocation(NullPrintStalkEntity entity) {
        return TEXTURE;
    }
}

