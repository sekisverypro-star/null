package com.v0id.vomod.client;

import com.v0id.vomod.NullLogic;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.minecraft.client.renderer.FogRenderer;
import com.mojang.blaze3d.systems.RenderSystem;

@EventBusSubscriber(modid="nullmod", value={Dist.CLIENT})
public class NullFogHandler {
    private static float currentTransitionFactor = 0.5f;
    private static long lastUpdateTick = 0;

    @SubscribeEvent
    public static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        if (player.level().dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)) {
            event.setRed(0.01f);
            event.setGreen(0.01f);
            event.setBlue(0.02f);
            return;
        }

        updateTransition(player);

        
        float r = lerp(0.05f, 0.7f, currentTransitionFactor);
        float g = lerp(0.05f, 0.8f, currentTransitionFactor);
        float b = lerp(0.08f, 0.9f, currentTransitionFactor);

        event.setRed(r);
        event.setGreen(g);
        event.setBlue(b);
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        if (player.level().dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)) {
            event.setNearPlaneDistance(40.0f);
            event.setFarPlaneDistance(150.0f);
            event.setCanceled(true);
            return;
        }

        updateTransition(player);

        
        
        
        float near = lerp(4.0f, 16.0f, currentTransitionFactor);
        float far = lerp(32.0f, 128.0f, currentTransitionFactor);

        event.setNearPlaneDistance(near);
        event.setFarPlaneDistance(far);
        event.setCanceled(true); 
    }

    private static float getTargetFogFactor(Player player) {
        
        float dayTime = player.level().getTimeOfDay(1.0f);
        float brightness = (float)Math.cos(dayTime * 2.0 * Math.PI); 
        return (brightness + 1.0f) / 2.0f;
    }

    private static void updateTransition(Player player) {
        long currentTick = player.level().getGameTime();
        if (currentTick == lastUpdateTick) return;
        lastUpdateTick = currentTick;

        float target = getTargetFogFactor(player);
        
        float step = 0.02f; 
        if (Math.abs(currentTransitionFactor - target) < step) {
            currentTransitionFactor = target;
        } else {
            currentTransitionFactor += (target > currentTransitionFactor) ? step : -step;
        }
    }

    private static float lerp(float start, float end, float pct) {
        return start + (end - start) * pct;
    }
}

