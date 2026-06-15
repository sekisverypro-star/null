/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.fml.common.EventBusSubscriber$Bus
 *  net.neoforged.neoforge.client.event.EntityRenderersEvent$RegisterRenderers
 */
package com.v0id.vomod.client;

import com.v0id.vomod.ModEntities;
import com.v0id.vomod.client.NullBlackRenderer;
import com.v0id.vomod.client.NullHorrorRenderer;
import com.v0id.vomod.client.NullMimicCamouflageRenderer;
import com.v0id.vomod.client.NullMimicRenderer;
import com.v0id.vomod.client.NullOriginBossRenderer;
import com.v0id.vomod.client.NullOriginRenderer;
import com.v0id.vomod.client.NullPrintRenderer;
import com.v0id.vomod.client.NullPrintStalkRenderer;
import com.v0id.vomod.client.NullShadeRenderer;
import com.v0id.vomod.client.NullStalkerRenderer;
import com.v0id.vomod.client.NullWatcherRenderer;
import com.v0id.vomod.client.NullWatchingRenderer;
import com.v0id.vomod.client.NullWitnessRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ModEntityRenderers {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.NULL_WATCHER.get(), NullWatcherRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_STALKER.get(), NullStalkerRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_SHADE.get(), NullShadeRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_MIMIC.get(), NullMimicRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_HORROR.get(), NullHorrorRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_BLACK.get(), NullBlackRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_PRINT.get(), NullPrintRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_PRINT_STALK.get(), NullPrintStalkRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_MIMIC_CAMOUFLAGE.get(), NullMimicCamouflageRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_ORIGIN.get(), NullOriginRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_WITNESS.get(), NullWitnessRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_ORIGIN_BOSS.get(), NullOriginBossRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_WATCHING.get(), NullWatchingRenderer::new);
        event.registerEntityRenderer(ModEntities.NULL_CORRUPT_WATCHER.get(), NullCorruptWatcherRenderer::new);
    }
}
