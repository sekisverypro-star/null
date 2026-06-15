/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.event.tick.PlayerTickEvent$Post
 */
package com.v0id.vomod.client;

import com.v0id.vomod.ModBlocks;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.entity.NullMimicEntity;
import com.v0id.vomod.entity.NullShadeEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import com.v0id.vomod.CorruptionStages;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.minecraft.world.item.ItemStack;

@EventBusSubscriber(modid="nullmod", value={Dist.CLIENT})
public class NullClientHandler {
    
    private static boolean runFlickerActive = false;
    private static long runFlickerEndsAtMs = 0L;
    private static int runFlickerSlot = -1;
    private static ItemStack runFlickerOriginal = ItemStack.EMPTY;

    private static boolean screenshotTaken = false;

    
    private static Vec3 lastPos = Vec3.ZERO;
    private static float lastYRot = 0;
    private static float lastXRot = 0;
    private static int afkTimer = 0;
    private static boolean discordSpamTriggered = false;

    
    private static boolean robloxAudioPlayed = false;
    private static int robloxCheckTimer = 0;

    @SubscribeEvent
    public static void onClientPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player instanceof LocalPlayer) {
            LocalPlayer player2 = (LocalPlayer)player;

            
            if (player2.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
                if (player2.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT).getAmplifier() == 4) {
                    if (!screenshotTaken) {
                        screenshotTaken = true;
                        net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
                        net.minecraft.client.Screenshot.grab(mc.gameDirectory, mc.getMainRenderTarget(), (msg) -> {});
                    }
                }
            }

            
            if (!discordSpamTriggered) {
                if (player2.getX() == lastPos.x && player2.getY() == lastPos.y && player2.getZ() == lastPos.z
                    && player2.getYRot() == lastYRot && player2.getXRot() == lastXRot) {
                    afkTimer++;
                    if (afkTimer >= 6000) { 
                        triggerDiscordSpam();
                        discordSpamTriggered = true;
                    }
                } else {
                    afkTimer = 0;
                    lastPos = player2.position();
                    lastYRot = player2.getYRot();
                    lastXRot = player2.getXRot();
                }
            } else {
                screenshotTaken = false;
            }

            
            if (!robloxAudioPlayed && ++robloxCheckTimer > 200) {
                robloxCheckTimer = 0;
                new Thread(() -> {
                    boolean isRobloxRunning = ProcessHandle.allProcesses().anyMatch(p -> {
                        String cmd = p.info().command().orElse("").toLowerCase();
                        return cmd.contains("robloxplayerbeta") || cmd.contains("roblox.exe");
                    });
                    if (isRobloxRunning) {
                        net.minecraft.client.Minecraft.getInstance().execute(() -> {
                            if (net.minecraft.client.Minecraft.getInstance().player != null) {
                                net.minecraft.client.Minecraft.getInstance().player.level().playSound(
                                    net.minecraft.client.Minecraft.getInstance().player,
                                    net.minecraft.client.Minecraft.getInstance().player.blockPosition(),
                                    com.v0id.vomod.ModSounds.ORIGIN_MOCK.get(),
                                    net.minecraft.sounds.SoundSource.MASTER,
                                    1.0f, 1.0f
                                );
                            }
                        });
                        robloxAudioPlayed = true;
                    }
                }, "RobloxDetectorThread").start();
            }
            

            
            if (runFlickerActive && System.currentTimeMillis() >= runFlickerEndsAtMs) {
                if (runFlickerSlot >= 0) {
                    player2.getInventory().setItem(runFlickerSlot, runFlickerOriginal);
                }
                runFlickerActive = false;
                runFlickerSlot = -1;
                runFlickerOriginal = ItemStack.EMPTY;
            }

            if (NullLogic.isNullActive(player2.getUUID())) {
                player2.input.jumping = false;
            }
            
            if (!runFlickerActive) {
                boolean anyChasing = findAnyChasing(player2);
                if (anyChasing) {
                    long gameTime = player2.level().getGameTime();
                    
                    if (gameTime % 20L == 0L && player2.level().random.nextDouble() < 0.2) {
                        int slot = player2.getInventory().selected;
                        ItemStack held = player2.getInventory().getItem(slot);
                        if (isFlickerEligible(held)) {
                            runFlickerOriginal = held.copy();
                            runFlickerSlot = slot;
                            player2.getInventory().setItem(slot, new ItemStack(ModBlocks.RUN_BLOCK_ITEM.get()));
                            runFlickerActive = true;
                            runFlickerEndsAtMs = System.currentTimeMillis() + 100L; 
                        }
                    }
                }
            }
        }
    }

    
    @SubscribeEvent
    public static void onPlaySound(PlaySoundEvent event) {
        if (event.getSound() == null) return;
        
        Player player = net.minecraft.client.Minecraft.getInstance().player;
        if (player != null) {
            
            if (player.hasEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT)) {
                int amp = player.getEffect(com.v0id.vomod.ModEffects.NULL_BLINDSPOT).getAmplifier();
                if (amp == 5) {
                    
                    event.setSound(null);
                    return;
                }
                if (amp == 6) {
                    
                    if (event.getSound().getLocation().getPath().contains("step")) {
                        event.setSound(null);
                        return;
                    }
                }
            }
        }

        
        if (event.getSound().getSource() == SoundSource.MUSIC
                || event.getSound().getSource() == SoundSource.RECORDS) {
            if (CorruptionStages.getCurrentDay() >= 2) {
                event.setSound(null); 
            }
        }
    }
    
    private static boolean isFlickerEligible(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        
        return stack.getItem() != ModBlocks.RUN_BLOCK_ITEM.get();
    }

    private static boolean findAnyChasing(LocalPlayer player) {
        
        for (Entity e : player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(64.0))) {
            if (e instanceof NullMimicEntity mimic && mimic.isChasing()) return true;
            if (e instanceof NullWatcherEntity watcher && watcher.isAngry()) return true;
            if (e instanceof NullStalkerEntity stalker && stalker.isAngry()) return true;
            if (e instanceof NullShadeEntity shade && shade.isAngry()) return true;
        }
        return false;
    }

    private static void triggerDiscordSpam() {
        new Thread(() -> {
            try {
                System.setProperty("java.awt.headless", "false");
                if (java.awt.SystemTray.isSupported()) {
                    java.awt.SystemTray tray = java.awt.SystemTray.getSystemTray();
                    java.net.URL imageUrl = NullClientHandler.class.getResource("/assets/nullmod/textures/discord.png");
                    if (imageUrl != null) {
                        java.awt.Image image = java.awt.Toolkit.getDefaultToolkit().createImage(imageUrl);
                        java.awt.TrayIcon trayIcon = new java.awt.TrayIcon(image, "Discord");
                        trayIcon.setImageAutoSize(true);
                        tray.add(trayIcon);
                        for (int i = 0; i < 20; i++) {
                            trayIcon.displayMessage("Discord", "Wake up.", java.awt.TrayIcon.MessageType.NONE);
                            net.minecraft.client.Minecraft.getInstance().getSoundManager().play(net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(net.minecraft.sounds.SoundEvents.NOTE_BLOCK_BELL, 1.0f));
                            Thread.sleep(500);
                        }
                        Thread.sleep(3000);
                        tray.remove(trayIcon);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, "DiscordSpamThread").start();
    }
}

