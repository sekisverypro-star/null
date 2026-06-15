/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.client.event.RenderGuiEvent$Post
 */
package com.v0id.vomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.ModBlocks;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.NullModConfig;
import com.v0id.vomod.entity.NullHorrorEntity;
import com.v0id.vomod.entity.NullMimicEntity;
import com.v0id.vomod.entity.NullShadeEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import java.util.List;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.minecraft.client.gui.screens.PauseScreen;

@EventBusSubscriber(modid = "nullmod", value = { Dist.CLIENT })
public class NullOverlayHandler {
    private static final ResourceLocation OVERLAY_TEXTURE = ResourceLocation.fromNamespaceAndPath((String) "nullmod",
            (String) "textures/effect/nullmimicoverlay.png");
    private static boolean overlayVisible = false;
    private static long lastToggleTime = 0L;
    private static long nextToggleDelay = 0L;
    private static Mob nearestChaser = null;
    private static boolean voidEntryOverlayActive = false;
    private static long voidEntryOverlayStartTime = 0L;
    private static final long VOID_ENTRY_DURATION = 1000L;
    private static boolean kickOverlayActive = false;
    private static long kickOverlayStartTime = 0L;
    private static final long KICK_OVERLAY_DURATION = 500L;
    private static boolean bossfightStartOverlayActive = false;
    private static long bossfightStartOverlayTime = 0L;
    private static final long BOSSFIGHT_OVERLAY_DURATION = 1000L;
    private static boolean wasInBossfight = false;
    public static boolean alertOverlayActive = false;
    public static long alertOverlayStartTime = 0L;
    public static final long ALERT_OVERLAY_DURATION = 5000L;
    public static boolean permanentBanOverlayActive = false;
    private static final ResourceLocation[] PRINTSTALK_OVERLAYS = new ResourceLocation[] {
            ResourceLocation.fromNamespaceAndPath((String) "nullmod", (String) "textures/effect/nullmimicoverlay.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay1.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay2.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay3.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay2.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay4.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay1.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay5.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay6.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay7.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay6.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay5.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay7.png"),
            ResourceLocation.fromNamespaceAndPath((String) "nullmod",
                    (String) "textures/effect/printstalkingoverlay8.png") };
    private static final long[] PRINTSTALK_DELAYS = new long[] { 200L, 200L, 200L, 200L, 200L, 200L, 200L, 200L, 10L,
            100L, 90L, 80L, 60L, 50L };
    public static boolean printStalkOverlayActive = false;
    public static long printStalkOverlayStartTime = 0L;
    public static int printStalkCurrentFrame = 0;
    private static UUID crashPlayerUUID = null;

    public static boolean reportOverlayActive = false;
    public static long reportOverlayStartTime = 0L;
    public static final long REPORT_OVERLAY_DURATION = 750L; 

    private static final ResourceLocation VOID_SUN_TEXTURE = ResourceLocation.fromNamespaceAndPath("nullmod",
            "textures/effect/void_sun.png");

    public static void triggerPermanentBanOverlay() {
        permanentBanOverlayActive = true;
    }

    public static void triggerPrintStalkOverlay() {
        printStalkOverlayActive = true;
        printStalkOverlayStartTime = System.currentTimeMillis();
        printStalkCurrentFrame = 0;
    }

    public static void setPrintStalkCrashPlayer(UUID uuid) {
        crashPlayerUUID = uuid;
    }

    public static void triggerAlert() {
        alertOverlayActive = true;
        alertOverlayStartTime = System.currentTimeMillis();
    }

    public static void triggerReportOverlay() {
        reportOverlayActive = true;
        reportOverlayStartTime = System.currentTimeMillis();
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        float alpha;
        long elapsed;
        boolean shouldFlicker;
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || player.level() == null) {
            return;
        }
        long currentTime = System.currentTimeMillis();
        boolean isInBossfight = NullLogic.isOriginBossfightActive();
        if (isInBossfight && !wasInBossfight) {
            bossfightStartOverlayActive = true;
            bossfightStartOverlayTime = currentTime;
        }
        wasInBossfight = isInBossfight;
        if (bossfightStartOverlayActive && currentTime - bossfightStartOverlayTime > 1000L) {
            bossfightStartOverlayActive = false;
        }
        if (player.getY() < -2000.0 && !kickOverlayActive) {
            kickOverlayActive = true;
            kickOverlayStartTime = currentTime;
        }
        if (player.getY() < -500.0 && player.getY() >= -2000.0 && !voidEntryOverlayActive) {
            voidEntryOverlayActive = true;
            voidEntryOverlayStartTime = currentTime;
        }
        if (player.getY() >= -500.0) {
            voidEntryOverlayActive = false;
        }
        if (voidEntryOverlayActive && currentTime - voidEntryOverlayStartTime > 1000L) {
            voidEntryOverlayActive = false;
        }
        if (player.getY() >= -2000.0) {
            kickOverlayActive = false;
        }
        if (kickOverlayActive && currentTime - kickOverlayStartTime > 500L) {
            kickOverlayActive = false;
        }
        nearestChaser = null;
        double nearestDist = Double.MAX_VALUE;
        for (Entity e : player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(256.0))) {
            NullHorrorEntity horror;
            NullShadeEntity shade;
            NullStalkerEntity stalker;
            NullWatcherEntity watcher;
            double d;
            NullMimicEntity mimic;
            if (e instanceof NullMimicEntity && (mimic = (NullMimicEntity) e).isChasing()
                    && (d = player.distanceToSqr(e)) < nearestDist) {
                nearestDist = d;
                nearestChaser = mimic;
            }
            if (e instanceof NullWatcherEntity && (watcher = (NullWatcherEntity) e).isAngry()
                    && (d = player.distanceToSqr(e)) < nearestDist) {
                nearestDist = d;
                nearestChaser = watcher;
            }
            if (e instanceof NullStalkerEntity && (stalker = (NullStalkerEntity) e).isAngry()
                    && (d = player.distanceToSqr(e)) < nearestDist) {
                nearestDist = d;
                nearestChaser = stalker;
            }
            if (e instanceof NullShadeEntity && (shade = (NullShadeEntity) e).isAngry()
                    && (d = player.distanceToSqr(e)) < nearestDist) {
                nearestDist = d;
                nearestChaser = shade;
            }
            if (!(e instanceof NullHorrorEntity) || !(horror = (NullHorrorEntity) e).isAngry()
                    || !((d = player.distanceToSqr(e)) < nearestDist))
                continue;
            nearestDist = d;
            nearestChaser = horror;
        }
        boolean anyChasing = nearestChaser != null;
        BlockPos belowPos = player.blockPosition().below();
        boolean onCorruptBlock = player.level().getBlockState(belowPos).is((Block) ModBlocks.CORRUPT_BLOCK.get());
        if (!NullModConfig.ENABLE_FLASHING_OVERLAYS) {
            overlayVisible = false;
        } else {
            shouldFlicker = anyChasing || onCorruptBlock;
            if (shouldFlicker) {
                
                boolean flickerOn = ((currentTime / 1000L) % 2L) == 0L;
                if (flickerOn != overlayVisible) {
                    overlayVisible = flickerOn;
                    lastToggleTime = currentTime;

                    if (overlayVisible && nearestChaser != null && mc.player != null) {
                        try {
                            UUID pid = mc.player.getGameProfile().getId();
                            int stage = CorruptionStages.getStage(pid);
                            if (stage == 2 || stage == 3) {
                                NullOverlayHandler.forceLookAt(player, (Entity) nearestChaser);
                            }
                        } catch (Exception ignored) {}
                    }
                }
            } else {
                
                overlayVisible = false;
            }
        }

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int width = mc.getWindow().getGuiScaledWidth();
        int height = mc.getWindow().getGuiScaledHeight();
        RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        if (overlayVisible) {
            guiGraphics.blit(OVERLAY_TEXTURE, 0, 0, 0.0f, 0.0f, width, height, width, height);
        }
        if (voidEntryOverlayActive) {
            elapsed = currentTime - voidEntryOverlayStartTime;
            alpha = Math.min(1.0f, (float) elapsed / 200.0f);
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) alpha);
            guiGraphics.blit(OVERLAY_TEXTURE, 0, 0, 0.0f, 0.0f, width, height, width, height);
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
        }
        if (kickOverlayActive) {
            elapsed = currentTime - kickOverlayStartTime;
            alpha = Math.min(1.0f, (float) elapsed / 100.0f);
            if (elapsed / 100L % 2L == 0L) {
                RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) alpha);
                guiGraphics.blit(OVERLAY_TEXTURE, 0, 0, 0.0f, 0.0f, width, height, width, height);
                RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
            }
        }
        if (bossfightStartOverlayActive) {
            elapsed = currentTime - bossfightStartOverlayTime;
            alpha = Math.min(1.0f, (float) elapsed / 200.0f);
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) alpha);
            guiGraphics.blit(OVERLAY_TEXTURE, 0, 0, 0.0f, 0.0f, width, height, width, height);
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
        }
        if (alertOverlayActive) {
            elapsed = currentTime - alertOverlayStartTime;
            if (elapsed > 5000L) {
                alertOverlayActive = false;
            } else {
                alpha = 1.0f;
                if (elapsed < 500L) {
                    alpha = (float) elapsed / 500.0f;
                } else if (elapsed > 4500L) {
                    alpha = (float) (5000L - elapsed) / 500.0f;
                }
                guiGraphics.fill(0, 0, width, height, (int) (alpha * 230.0f) << 24);
                String msg = "print(\".--. .-. .. -. - / ... . . / -.-- --- ..- .-. / ..-. .- - . / .--. .-. .. -. -./ -.-- --- ..- .-. / ..-. .- - . / ... . . / .--. .-. .. -. -./ -.-- --- ..- .-. / ..-. .- - . / .--. .-. .. -.\")";
                guiGraphics.drawCenteredString(mc.font, msg, width / 2, height / 2 + 20,
                        (int) (alpha * 255.0f) << 24 | 0xFF888888);
            }
        }

        if (!reportOverlayActive) {
            List<com.v0id.vomod.entity.NullWatchingEntity> watchers = player.level().getEntitiesOfClass(
                    com.v0id.vomod.entity.NullWatchingEntity.class, player.getBoundingBox().inflate(64.0));
            for (com.v0id.vomod.entity.NullWatchingEntity w : watchers) {
                if (w.isReporting()) {
                    triggerReportOverlay();
                    break;
                }
            }
        }

        
        if (player.level().random.nextDouble() < 0.000001 && mc.screen == null) {
            NativeAlertHelper.showFolderAccessDenied();
        }

        
        if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
            net.minecraft.world.effect.MobEffectInstance effect = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            if (effect != null) {
                if (effect.getAmplifier() == 1 && mc.screen == null) {
                    mc.setScreen(new MemoryScreen());
                }
            }
        }

        
        if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
            net.minecraft.world.effect.MobEffectInstance effect = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            if (effect != null && effect.getAmplifier() == 4 && mc.screen == null) {
                player.removeEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
                NativeAlertHelper.showFolderAccessDenied();
            }
        }

        
        int day = CorruptionStages.getCurrentDay();
        if (day == 40 && !player.getPersistentData().getBoolean("NullMod_Day40Triggered") && mc.screen == null) {
            player.getPersistentData().putBoolean("NullMod_Day40Triggered", true);
            NativeAlertHelper.showFolderAccessDenied();
        }

        
        if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
            net.minecraft.world.effect.MobEffectInstance effect = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            if (effect != null && effect.getAmplifier() == 3 && mc.screen == null) {
                player.removeEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
                NativeAlertHelper.showFolderAccessDenied();
            }
        }

        if (reportOverlayActive) {
            elapsed = currentTime - reportOverlayStartTime;
            if (elapsed > REPORT_OVERLAY_DURATION) {
                reportOverlayActive = false;
                mc.setCameraEntity(player); 
            } else {
                
                guiGraphics.fill(0, 0, width, height, 0xAA222222);

                
                String reportMsg = "report";
                guiGraphics.drawCenteredString(mc.font, reportMsg, width / 2, height / 2, 0xFFAAAAAA);

                
                if (mc.getCameraEntity() == player) {
                    List<com.v0id.vomod.entity.NullWatchingEntity> watchers = player.level().getEntitiesOfClass(
                            com.v0id.vomod.entity.NullWatchingEntity.class, player.getBoundingBox().inflate(64.0));
                    if (!watchers.isEmpty()) {
                        mc.setCameraEntity(watchers.get(0));
                    }
                }
            }
        }
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
        if (printStalkOverlayActive) {
            elapsed = currentTime - printStalkOverlayStartTime;
            int calculatedFrame = 0;
            long cumulativeTime = 0L;
            for (int i = 0; i < PRINTSTALK_DELAYS.length; ++i) {
                if (elapsed < (cumulativeTime += PRINTSTALK_DELAYS[i])) {
                    calculatedFrame = i;
                    break;
                }
                if (i != PRINTSTALK_DELAYS.length - 1)
                    continue;
                calculatedFrame = PRINTSTALK_DELAYS.length - 1;
            }
            printStalkCurrentFrame = calculatedFrame;
            if (elapsed >= cumulativeTime) {
                printStalkOverlayActive = false;
                return;
            }
            ResourceLocation currentTexture = PRINTSTALK_OVERLAYS[printStalkCurrentFrame];
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
            guiGraphics.blit(currentTexture, 0, 0, 0.0f, 0.0f, width, height, width, height);
        }
        if (permanentBanOverlayActive) {
            RenderSystem.setShaderColor((float) 1.0f, (float) 1.0f, (float) 1.0f, (float) 1.0f);
            guiGraphics.blit(OVERLAY_TEXTURE, 0, 0, 0.0f, 0.0f, width, height, width, height);
        }

        
        int currentDay = CorruptionStages.getCurrentDay();

        
        

        
        if (currentDay >= 99) {
            if (currentTime % 100L < 50L) {
                float staticAlpha = 0.3f + (float) Math.random() * 0.2f;
                RenderSystem.setShaderColor(0.1f, 0.1f, 0.1f, staticAlpha);
                guiGraphics.blit(OVERLAY_TEXTURE, (int) (Math.random() * 10 - 5), (int) (Math.random() * 10 - 5), 0, 0,
                        width, height, width, height);
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
            if (currentTime % 2000L < 200L) {
                guiGraphics.drawCenteredString(mc.font, "\u00a74THE END", width / 2, height / 2, 0xFFFF0000);
            }
        }

        
        if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
            net.minecraft.world.effect.MobEffectInstance effect = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            if (effect != null && effect.getAmplifier() == 0) {
                 guiGraphics.fill(0, 0, width, height, 0xFF000000);
                 
                 
                 if (currentTime % 5000L < 200L) {
                     guiGraphics.drawCenteredString(mc.font, "\u00a78[YOU ARE NOT ALONE]", width / 2, height / 2, 0xFF444444);
                 }
            }
        }
    }

    @SubscribeEvent
    public static void onScreenOpen(ScreenEvent.Opening event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        boolean forceHijack = false;
        if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
            net.minecraft.world.effect.MobEffectInstance effect = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            if (effect != null && effect.getAmplifier() == 2) {
                forceHijack = true;
                player.removeEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT);
            }
        }

        if (event.getScreen() instanceof PauseScreen && (forceHijack || Math.random() < 0.05)) {
            event.setNewScreen(new CorruptedPauseScreen());
        }
    }

    private static void forceLookAt(LocalPlayer player, Entity target) {
        Vec3 diff = new Vec3(target.getX() - player.getX(), target.getEyeY() - player.getEyeY(),
                target.getZ() - player.getZ());
        double dist = diff.length();
        if (dist < 0.001) {
            return;
        }
        double targetYaw = Math.toDegrees(Math.atan2(diff.z, diff.x)) - 90.0;
        double targetPitch = -Math.toDegrees(Math.asin(diff.y / dist));
        player.setYRot((float) targetYaw);
        player.yRotO = (float) targetYaw;
        player.setXRot((float) Math.max(-90.0, Math.min(90.0, targetPitch)));
        player.xRotO = player.getXRot();
    }
}
