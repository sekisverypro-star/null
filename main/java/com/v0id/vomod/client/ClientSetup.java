/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.client.event.EntityRenderersEvent$RegisterLayerDefinitions
 *  net.neoforged.neoforge.client.event.EntityRenderersEvent$RegisterRenderers
 */
package com.v0id.vomod.client;

import com.v0id.vomod.ModEntities;
import com.v0id.vomod.NullBlackModel;
import com.v0id.vomod.NullHorrorModel;
import com.v0id.vomod.NullMimicCamouflageModel;
import com.v0id.vomod.NullMimicModel;
import com.v0id.vomod.NullOriginModel;
import com.v0id.vomod.NullPrintModel;
import com.v0id.vomod.NullShadeModel;
import com.v0id.vomod.NullStalkerModel;
import com.v0id.vomod.client.NullBlackRenderer;
import com.v0id.vomod.client.NullCopycatRenderer;
import com.v0id.vomod.client.NullHorrorRenderer;
import com.v0id.vomod.client.NullMimicRenderer;
import com.v0id.vomod.client.NullOriginRenderer;
import com.v0id.vomod.client.NullPrintRenderer;
import com.v0id.vomod.client.NullShadeRenderer;
import com.v0id.vomod.client.NullStalkerRenderer;
import com.v0id.vomod.client.NullWatcherRenderer;
import com.v0id.vomod.client.NullWitnessRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid="nullmod", value={Dist.CLIENT})
public class ClientSetup {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.NULL_WATCHER.get(), NullWatcherRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_STALKER.get(), NullStalkerRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_SHADE.get(), NullShadeRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_MIMIC.get(), NullMimicRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_HORROR.get(), NullHorrorRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_BLACK.get(), NullBlackRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_PRINT.get(), NullPrintRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_ORIGIN.get(), NullOriginRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_WITNESS.get(), NullWitnessRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_COPYCAT.get(), NullCopycatRenderer::new);
        event.registerEntityRenderer(ModEntities.ORIGIN_MINION_1.get(), OriginMinion1Renderer::new);
        event.registerEntityRenderer(ModEntities.ORIGIN_MINION_2.get(), OriginMinion2Renderer::new);
        event.registerEntityRenderer(ModEntities.ORIGIN_MINION_3.get(), OriginMinion3Renderer::new);
        event.registerEntityRenderer(ModEntities.VOID_BOLT.get(), VoidBoltRenderer::new);
        event.registerEntityRenderer(ModEntities.ORIGIN_SHADE.get(), OriginShadeRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_ORIGIN_PROJECTILE.get(), NullOriginProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_ORIGIN_SHOCKWAVE.get(), NullOriginShockwaveRenderer::new);
        event.registerEntityRenderer(ModEntities.OS245_WATCH.get(), OS245WatchRenderer::new);
        event.registerEntityRenderer(ModEntities.OS245_INTERACT.get(), OS245InteractRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(NullStalkerModel.LAYER_LOCATION, NullStalkerModel::createBodyLayer);
        event.registerLayerDefinition(NullShadeModel.LAYER_LOCATION, NullShadeModel::createBodyLayer);
        event.registerLayerDefinition(NullMimicModel.LAYER_LOCATION, NullMimicModel::createBodyLayer);
        event.registerLayerDefinition(NullMimicCamouflageModel.LAYER_LOCATION, NullMimicCamouflageModel::createBodyLayer);
        event.registerLayerDefinition(NullHorrorModel.LAYER_LOCATION, NullHorrorModel::createBodyLayer);
        event.registerLayerDefinition(NullBlackModel.LAYER_LOCATION, NullBlackModel::createBodyLayer);
        event.registerLayerDefinition(NullPrintModel.LAYER_LOCATION, NullPrintModel::createBodyLayer);
        event.registerLayerDefinition(NullOriginModel.LAYER_LOCATION, NullOriginModel::createBodyLayer);
        event.registerLayerDefinition(OriginMinion1Model.LAYER_LOCATION, OriginMinion1Model::createBodyLayer);
        event.registerLayerDefinition(OriginMinion2Model.LAYER_LOCATION, OriginMinion2Model::createBodyLayer);
        event.registerLayerDefinition(OriginMinion3Model.LAYER_LOCATION, OriginMinion3Model::createBodyLayer);
        event.registerLayerDefinition(VoidBoltModel.LAYER_LOCATION, VoidBoltModel::createBodyLayer);
        event.registerLayerDefinition(NullOriginProjectileModel.LAYER_LOCATION, NullOriginProjectileModel::createBodyLayer);
        event.registerLayerDefinition(NullOriginShockwaveModel.LAYER_LOCATION, NullOriginShockwaveModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRegisterDimensionSpecialEffects(net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent event) {
        net.minecraft.client.renderer.DimensionSpecialEffects effects = new net.minecraft.client.renderer.DimensionSpecialEffects(Float.NaN, false, net.minecraft.client.renderer.DimensionSpecialEffects.SkyType.NONE, false, true) {
            @Override
            public net.minecraft.world.phys.Vec3 getBrightnessDependentFogColor(net.minecraft.world.phys.Vec3 scale, float brightness) {
                return scale;
            }

            @Override
            public boolean isFoggyAt(int x, int y) {
                return false;
            }
        };
        event.register(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("nullmod", "origin"), effects);
    }
}

