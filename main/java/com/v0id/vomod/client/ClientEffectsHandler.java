package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullOriginBoss;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

import java.util.Random;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.minecraft.client.renderer.texture.DynamicTexture;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.world.phys.Vec3;

@EventBusSubscriber(modid = "nullmod", value = Dist.CLIENT)
public class ClientEffectsHandler {

    private static final Random RANDOM = new Random();
    private static final ResourceLocation ORIGIN_OVERLAY = ResourceLocation.fromNamespaceAndPath("nullmod",
            "textures/gui/originoverlayandsky.png");

    private static final ResourceLocation[] GLITCH_TEXS = {
            ResourceLocation.fromNamespaceAndPath("nullmod", "textures/effect/glitchparticle1.png"),
            ResourceLocation.fromNamespaceAndPath("nullmod", "textures/effect/glitchparticle2.png")
    };

    private static final int NUM_STATIC_TEXTURES = 16;
    private static final DynamicTexture[] staticTextures = new DynamicTexture[NUM_STATIC_TEXTURES];
    private static final ResourceLocation[] staticTextureLocations = new ResourceLocation[NUM_STATIC_TEXTURES];
    private static boolean staticTexturesInitialized = false;

    private static final java.util.List<CustomEffect> customEffects = new java.util.concurrent.CopyOnWriteArrayList<>();
    private static final java.util.Set<Integer> seenShockwaves = new java.util.HashSet<>();
    private static final java.util.Set<Integer> seenLightnings = new java.util.HashSet<>();

    private static void initializeStaticTextures() {
        if (staticTexturesInitialized)
            return;
        Minecraft mc = Minecraft.getInstance();
        for (int i = 0; i < NUM_STATIC_TEXTURES; i++) {
            NativeImage image = new NativeImage(256, 256, false);
            for (int y = 0; y < 256; y++) {
                for (int x = 0; x < 256; x++) {
                    int color = RANDOM.nextBoolean() ? 0xFFFFFFFF : 0xFF000000;
                    image.setPixelRGBA(x, y, color);
                }
            }
            staticTextures[i] = new DynamicTexture(image);
            staticTextureLocations[i] = mc.getTextureManager().register("origin_static_" + i, staticTextures[i]);
        }
        staticTexturesInitialized = true;
    }

    private static int shakeTimer = 0;
    private static float shakeIntensity = 0;
    private static int glitchFlashTimer = 0;

    private static BossMusicInstance phase1MusicInstance = null;
    private static BossMusicInstance phase2MusicInstance = null;

    public static class BossMusicInstance extends AbstractSoundInstance {
        public BossMusicInstance(SoundEvent soundEvent) {
            super(soundEvent, SoundSource.HOSTILE, RandomSource.create());
            this.volume = 1.0F;
            this.pitch = 1.0F;
            this.looping = true;
            this.delay = 0;
            this.attenuation = net.minecraft.client.resources.sounds.SoundInstance.Attenuation.NONE;
            this.relative = true;
            this.x = 0;
            this.y = 0;
            this.z = 0;
        }

        public void setPitch(float pitch) {
            this.pitch = pitch;
        }

        public void setVolume(float volume) {
            this.volume = volume;
        }
    }

    public static void stopBossMusic() {
        Minecraft mc = Minecraft.getInstance();
        if (phase1MusicInstance != null) {
            mc.getSoundManager().stop(phase1MusicInstance);
            phase1MusicInstance = null;
        }
        if (phase2MusicInstance != null) {
            mc.getSoundManager().stop(phase2MusicInstance);
            phase2MusicInstance = null;
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            stopBossMusic();
            customEffects.clear();
            seenShockwaves.clear();
            seenLightnings.clear();
            return;
        }

        if (mc.isPaused())
            return;

        
        customEffects.removeIf(CustomEffect::tick);

        
        seenShockwaves.removeIf(id -> mc.level.getEntity(id) == null);
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof com.v0id.vomod.entity.NullOriginShockwave shockwave) {
                if (!seenShockwaves.contains(shockwave.getId())) {
                    seenShockwaves.add(shockwave.getId());
                    customEffects.add(new GlitchShockwave(shockwave.position()));
                }
            }
        }

        
        seenLightnings.removeIf(id -> mc.level.getEntity(id) == null);
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof net.minecraft.world.entity.LightningBolt bolt) {
                if (!seenLightnings.contains(bolt.getId())) {
                    seenLightnings.add(bolt.getId());
                    customEffects.add(new GlitchLightning(bolt.position()));
                }
            }
        }

        NullOriginBoss boss = findActiveBoss(mc.level);
        if (boss != null && boss.isAlive()) {
            
            int particleCount = 2 + RANDOM.nextInt(3);
            for (int i = 0; i < particleCount; i++) {
                double px = boss.getX() + (RANDOM.nextDouble() - 0.5) * 4.0;
                double py = boss.getY() + RANDOM.nextDouble() * 5.0;
                double pz = boss.getZ() + (RANDOM.nextDouble() - 0.5) * 4.0;
                customEffects.add(new GlitchParticle(new Vec3(px, py, pz)));
            }
            boolean phase2 = boss.getHealth() <= boss.getMaxHealth() * 0.5f;
            boolean phase3 = boss.getHealth() <= boss.getMaxHealth() * 0.15f;
            boolean inMonologue = boss.isMonologuePlaying();
            boolean introOrBefore = boss.getCurrentState() == NullOriginBoss.AttackState.PHASE0
                    || boss.getCurrentState() == NullOriginBoss.AttackState.PHASE1_INTRO;

            if (introOrBefore) {
                stopBossMusic();
            } else if (inMonologue) {
                stopBossMusic();
            } else if (phase3) {
                if (phase1MusicInstance != null) {
                    mc.getSoundManager().stop(phase1MusicInstance);
                    phase1MusicInstance = null;
                }
                if (phase2MusicInstance == null) {
                    phase2MusicInstance = new BossMusicInstance(com.v0id.vomod.ModSounds.ORIGIN_THEME_PHASE2.get());
                    mc.getSoundManager().play(phase2MusicInstance);
                } else {
                    
                    phase2MusicInstance.setPitch(0.70f + RANDOM.nextFloat() * 0.55f);
                    phase2MusicInstance.setVolume(0.80f + RANDOM.nextFloat() * 0.2f);
                }
            } else {
                if (phase2MusicInstance != null) {
                    mc.getSoundManager().stop(phase2MusicInstance);
                    phase2MusicInstance = null;
                }
                if (phase1MusicInstance == null) {
                    phase1MusicInstance = new BossMusicInstance(com.v0id.vomod.ModSounds.ORIGIN_MUSIC.get());
                    mc.getSoundManager().play(phase1MusicInstance);
                } else if (phase2) {
                    
                    phase1MusicInstance.setPitch(0.92f + RANDOM.nextFloat() * 0.16f);
                }
            }

            if (phase3) {
                
                
                double hpPercent = boss.getHealth() / boss.getMaxHealth();
                int alertChance = (int) (600 + (hpPercent / 0.15) * 1800);
                if (RANDOM.nextInt(alertChance) == 0) {
                    NativeAlertHelper.showFolderAccessDenied();
                }

                
                if (RANDOM.nextInt(25) == 0) {
                    glitchFlashTimer = 6;
                }
            } else if (phase2) {
                
                if (RANDOM.nextInt(150) == 0) {
                    glitchFlashTimer = 3;
                }
            }

            
            boolean shouldShake = false;
            float targetIntensity = 0.0f;
            int targetDuration = 0;

            for (Entity entity : mc.level.entitiesForRendering()) {
                if (entity instanceof com.v0id.vomod.entity.NullOriginShockwave shockwave) {
                    double distSq = mc.player.distanceToSqr(entity);
                    if (distSq < 2500.0) { 
                        double dist = Math.sqrt(distSq);
                        if (shockwave.lifeTicks <= 5) {
                            float intensity = (float) (5.0f * (1.0 - (dist / 50.0)));
                            if (intensity > targetIntensity) {
                                targetIntensity = intensity;
                                targetDuration = 15;
                                shouldShake = true;
                            }
                        } else {
                            float intensity = (float) (1.5f * (1.0 - (dist / 50.0)));
                            if (intensity > targetIntensity) {
                                targetIntensity = intensity;
                                targetDuration = 3;
                                shouldShake = true;
                            }
                        }
                    }
                } else if (entity instanceof net.minecraft.world.entity.LightningBolt) {
                    double distSq = mc.player.distanceToSqr(entity);
                    if (distSq < 3600.0) { 
                        double dist = Math.sqrt(distSq);
                        float intensity = (float) (4.0f * (1.0 - (dist / 60.0)));
                        if (intensity > targetIntensity) {
                            targetIntensity = intensity;
                            targetDuration = 12;
                            shouldShake = true;
                        }
                    }
                }
            }

            if (mc.player.hurtTime == 9 && mc.player.getLastHurtByMob() == boss) {
                if (3.0f > targetIntensity) {
                    targetIntensity = 3.0f;
                    targetDuration = 8;
                    shouldShake = true;
                }
            }

            if (shouldShake) {
                shakeTimer = targetDuration;
                shakeIntensity = targetIntensity;
            }
        } else {
            stopBossMusic();
        }

        if (shakeTimer > 0)
            shakeTimer--;
        if (glitchFlashTimer > 0)
            glitchFlashTimer--;
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_SKY) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null
                    && mc.level.dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)) {
                PoseStack poseStack = event.getPoseStack();
                poseStack.pushPose();

                initializeStaticTextures();
                int texIndex = RANDOM.nextInt(NUM_STATIC_TEXTURES);
                RenderSystem.setShader(GameRenderer::getPositionTexShader);
                RenderSystem.setShaderTexture(0, staticTextureLocations[texIndex]);
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);

                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.disableCull();

                Tesselator tesselator = Tesselator.getInstance();
                BufferBuilder builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

                PoseStack.Pose pose = poseStack.last();
                float S = 96.0f; 
                float T = 12.0f; 

                float uOff = RANDOM.nextFloat();
                float vOff = RANDOM.nextFloat();

                float uMin = uOff;
                float uMax = uOff + T;
                float vMin = vOff;
                float vMax = vOff + T;

                
                builder.addVertex(pose, -S, S, -S).setUv(uMin, vMax);
                builder.addVertex(pose, S, S, -S).setUv(uMax, vMax);
                builder.addVertex(pose, S, -S, -S).setUv(uMax, vMin);
                builder.addVertex(pose, -S, -S, -S).setUv(uMin, vMin);

                
                builder.addVertex(pose, S, S, S).setUv(uMax, vMax);
                builder.addVertex(pose, -S, S, S).setUv(uMin, vMax);
                builder.addVertex(pose, -S, -S, S).setUv(uMin, vMin);
                builder.addVertex(pose, S, -S, S).setUv(uMax, vMin);

                
                builder.addVertex(pose, S, -S, S).setUv(uMin, vMax);
                builder.addVertex(pose, S, S, S).setUv(uMax, vMax);
                builder.addVertex(pose, S, S, -S).setUv(uMax, vMin);
                builder.addVertex(pose, S, -S, -S).setUv(uMin, vMin);

                
                builder.addVertex(pose, -S, S, S).setUv(uMax, vMax);
                builder.addVertex(pose, -S, -S, S).setUv(uMin, vMax);
                builder.addVertex(pose, -S, -S, -S).setUv(uMin, vMin);
                builder.addVertex(pose, -S, S, -S).setUv(uMax, vMin);

                
                builder.addVertex(pose, -S, S, S).setUv(uMin, vMax);
                builder.addVertex(pose, S, S, S).setUv(uMax, vMax);
                builder.addVertex(pose, S, S, -S).setUv(uMax, vMin);
                builder.addVertex(pose, -S, S, -S).setUv(uMin, vMin);

                
                builder.addVertex(pose, -S, -S, -S).setUv(uMin, vMin);
                builder.addVertex(pose, S, -S, -S).setUv(uMax, vMin);
                builder.addVertex(pose, S, -S, S).setUv(uMax, vMax);
                builder.addVertex(pose, -S, -S, S).setUv(uMin, vMax);

                com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(builder.buildOrThrow());

                RenderSystem.enableCull();
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(true);

                poseStack.popPose();
            }
        } else if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_PARTICLES) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null && mc.level.dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)
                    && !customEffects.isEmpty()) {
                PoseStack poseStack = event.getPoseStack();
                poseStack.pushPose();

                RenderSystem.setShader(GameRenderer::getPositionTexShader);
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.disableCull();

                Vec3 camPos = event.getCamera().getPosition();
                PoseStack.Pose pose = poseStack.last();

                for (CustomEffect effect : customEffects) {
                    effect.render(pose, camPos, event.getPartialTick().getGameTimeDeltaTicks());
                }

                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
                RenderSystem.depthMask(true);
                RenderSystem.enableCull();
                poseStack.popPose();
            }
        }
    }

    @SubscribeEvent
    public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
        if (shakeTimer > 0) {
            event.setPitch(event.getPitch() + (RANDOM.nextFloat() * 2 - 1) * shakeIntensity);
            event.setYaw(event.getYaw() + (RANDOM.nextFloat() * 2 - 1) * shakeIntensity);
            event.setRoll(event.getRoll() + (RANDOM.nextFloat() * 2 - 1) * shakeIntensity * 0.7f);
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null)
            return;

        NullOriginBoss boss = findActiveBoss(mc.level);
        boolean phase3 = boss != null && boss.getHealth() <= boss.getMaxHealth() * 0.15f;

        if (glitchFlashTimer > 0) {
            GuiGraphics guiGraphics = event.getGuiGraphics();
            int width = mc.getWindow().getGuiScaledWidth();
            int height = mc.getWindow().getGuiScaledHeight();

            guiGraphics.pose().pushPose();

            
            if (RANDOM.nextBoolean()) {
                guiGraphics.setColor(1.0f, 1.0f, 1.0f, 0.75f);
                guiGraphics.blit(ORIGIN_OVERLAY, 0, 0, 0, 0, width, height, width, height);
                guiGraphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
            }

            
            if (RANDOM.nextBoolean()) {
                int color = RANDOM.nextBoolean() ? 0x99FF0000 : 0x99000000;
                guiGraphics.fill(0, 0, width, height, color);
            }

            guiGraphics.pose().popPose();
        }

        if (phase3) {
            GuiGraphics guiGraphics = event.getGuiGraphics();
            int width = mc.getWindow().getGuiScaledWidth();
            int height = mc.getWindow().getGuiScaledHeight();

            
            if (RANDOM.nextInt(12) == 0) {
                String[] textPool = { "null", "????????????????????", "null", "n u ll ", "============",
                        "????????????????????" };
                String msg = textPool[RANDOM.nextInt(textPool.length)];

                net.minecraft.network.chat.Component component = net.minecraft.network.chat.Component.literal(msg)
                        .withStyle(style -> style
                                .withFont(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("nullmod",
                                        "sliced_mono"))
                                .withColor(net.minecraft.ChatFormatting.RED));

                guiGraphics.pose().pushPose();
                guiGraphics.pose().translate(width / 2.0f, height / 2.0f, 0.0f);
                float scale = 3.0f + RANDOM.nextFloat() * 4.0f;
                guiGraphics.pose().scale(scale, scale, 1.0f);
                guiGraphics.drawCenteredString(mc.font, component, 0, (RANDOM.nextInt(80) - 40), 0xFFFF0000);
                guiGraphics.pose().popPose();
            }
        }
    }

    private static NullOriginBoss findActiveBoss(net.minecraft.client.multiplayer.ClientLevel level) {
        for (Entity entity : level.entitiesForRendering()) {
            if (entity instanceof NullOriginBoss) {
                return (NullOriginBoss) entity;
            }
        }
        return null;
    }

    
    
    
    public static abstract class CustomEffect {
        public final Vec3 pos;
        public final int maxLife;
        public int age = 0;

        public CustomEffect(Vec3 pos, int maxLife) {
            this.pos = pos;
            this.maxLife = maxLife;
        }

        public boolean tick() {
            this.age++;
            return this.age >= this.maxLife;
        }

        public abstract void render(PoseStack.Pose pose, Vec3 camPos, float partialTicks);

        public abstract float getAlpha();
    }

    public static class GlitchParticle extends CustomEffect {
        private final Vec3 velocity;
        private final float size;
        public final boolean isWhite;
        private final int texIndex;

        public GlitchParticle(Vec3 pos) {
            super(pos, 15 + RANDOM.nextInt(15));
            this.velocity = new Vec3(
                    (RANDOM.nextDouble() - 0.5) * 0.05,
                    0.05 + RANDOM.nextDouble() * 0.05,
                    (RANDOM.nextDouble() - 0.5) * 0.05);
            this.size = 0.15f + RANDOM.nextFloat() * 0.20f;
            this.isWhite = RANDOM.nextBoolean();
            this.texIndex = RANDOM.nextInt(2);
        }

        @Override
        public void render(PoseStack.Pose pose, Vec3 camPos, float partialTicks) {
            double rx = this.pos.x + this.velocity.x * (this.age + partialTicks) - camPos.x;
            double ry = this.pos.y + this.velocity.y * (this.age + partialTicks) - camPos.y;
            double rz = this.pos.z + this.velocity.z * (this.age + partialTicks) - camPos.z;

            float alpha = getAlpha();
            if (this.isWhite) {
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);
            } else {
                RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, alpha);
            }
            RenderSystem.setShaderTexture(0, GLITCH_TEXS[texIndex]);

            Tesselator tesselator = Tesselator.getInstance();
            BufferBuilder builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

            float uMin = 0.0f;
            float uMax = 1.0f;
            float vMin = 0.0f;
            float vMax = 1.0f;
            float hs = this.size / 2.0f;

            
            builder.addVertex(pose, (float) rx - hs, (float) ry, (float) rz - hs).setUv(uMin, vMin);
            builder.addVertex(pose, (float) rx + hs, (float) ry, (float) rz - hs).setUv(uMax, vMin);
            builder.addVertex(pose, (float) rx + hs, (float) ry, (float) rz + hs).setUv(uMax, vMax);
            builder.addVertex(pose, (float) rx - hs, (float) ry, (float) rz + hs).setUv(uMin, vMax);

            
            builder.addVertex(pose, (float) rx, (float) ry - hs, (float) rz - hs).setUv(uMin, vMin);
            builder.addVertex(pose, (float) rx, (float) ry + hs, (float) rz - hs).setUv(uMax, vMin);
            builder.addVertex(pose, (float) rx, (float) ry + hs, (float) rz + hs).setUv(uMax, vMax);
            builder.addVertex(pose, (float) rx, (float) ry - hs, (float) rz + hs).setUv(uMin, vMax);

            
            builder.addVertex(pose, (float) rx - hs, (float) ry - hs, (float) rz).setUv(uMin, vMin);
            builder.addVertex(pose, (float) rx + hs, (float) ry - hs, (float) rz).setUv(uMax, vMin);
            builder.addVertex(pose, (float) rx + hs, (float) ry + hs, (float) rz).setUv(uMax, vMax);
            builder.addVertex(pose, (float) rx - hs, (float) ry + hs, (float) rz).setUv(uMin, vMax);

            com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(builder.buildOrThrow());
        }

        @Override
        public float getAlpha() {
            return 1.0f - ((float) this.age / this.maxLife);
        }
    }

    public static class GlitchShockwave extends CustomEffect {
        private final float maxRadius;
        private final boolean[] segmentMissing;
        private final int numSegments = 32;

        public GlitchShockwave(Vec3 pos) {
            super(pos, 30);
            this.maxRadius = 25.0f;
            this.segmentMissing = new boolean[numSegments];
            for (int i = 0; i < numSegments; i++) {
                this.segmentMissing[i] = RANDOM.nextFloat() < 0.35f;
            }
        }

        @Override
        public void render(PoseStack.Pose pose, Vec3 camPos, float partialTicks) {
            double rx = this.pos.x - camPos.x;
            double ry = 150.05 - camPos.y;
            double rz = this.pos.z - camPos.z;

            float progress = (float) this.age / this.maxLife;
            float radius = progress * this.maxRadius;
            float nextRadius = (progress + 0.03f) * this.maxRadius;
            float alpha = getAlpha();

            double angleStep = (Math.PI * 2.0) / numSegments;
            boolean hasDrawnAny = false;
            Tesselator tesselator = null;
            BufferBuilder builder = null;

            for (int i = 0; i < numSegments; i++) {
                if (segmentMissing[i])
                    continue;

                if (!hasDrawnAny) {
                    tesselator = Tesselator.getInstance();
                    builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                    hasDrawnAny = true;
                }

                boolean isWhite = (i % 2 == 0) ^ (this.age % 2 == 0);
                if (isWhite) {
                    RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);
                } else {
                    RenderSystem.setShaderColor(0.0f, 0.0f, 0.0f, alpha);
                }
                ResourceLocation tex = GLITCH_TEXS[i % 2];
                RenderSystem.setShaderTexture(0, tex);

                double angle1 = i * angleStep;
                double angle2 = (i + 1) * angleStep;

                float x1_in = (float) (rx + Math.cos(angle1) * radius);
                float z1_in = (float) (rz + Math.sin(angle1) * radius);
                float x2_in = (float) (rx + Math.cos(angle2) * radius);
                float z2_in = (float) (rz + Math.sin(angle2) * radius);

                float x1_out = (float) (rx + Math.cos(angle1) * nextRadius);
                float z1_out = (float) (rz + Math.sin(angle1) * nextRadius);
                float x2_out = (float) (rx + Math.cos(angle2) * nextRadius);
                float z2_out = (float) (rz + Math.sin(angle2) * nextRadius);

                builder.addVertex(pose, x1_in, (float) ry, z1_in).setUv(0.0f, 0.0f);
                builder.addVertex(pose, x2_in, (float) ry, z2_in).setUv(1.0f, 0.0f);
                builder.addVertex(pose, x2_out, (float) ry, z2_out).setUv(1.0f, 1.0f);
                builder.addVertex(pose, x1_out, (float) ry, z1_out).setUv(0.0f, 1.0f);
            }

            if (hasDrawnAny) {
                com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(builder.buildOrThrow());
            }
        }

        @Override
        public float getAlpha() {
            return 1.0f - ((float) this.age / this.maxLife);
        }
    }

    public static class GlitchLightning extends CustomEffect {
        private final Vec3[] points;
        private final float width;
        private final int[] shapeIndices;

        public GlitchLightning(Vec3 pos) {
            super(pos, 10 + RANDOM.nextInt(8));
            int numPoints = 12;
            this.points = new Vec3[numPoints];
            this.width = 0.8f + RANDOM.nextFloat() * 0.6f;
            this.shapeIndices = new int[numPoints - 1];

            double currentX = pos.x;
            double currentZ = pos.z;
            double yStep = (200.0 - 150.0) / (numPoints - 1);

            for (int i = 0; i < numPoints; i++) {
                double targetY = 200.0 - i * yStep;
                if (i == 0) {
                    this.points[i] = new Vec3(currentX, 200.0, currentZ);
                } else if (i == numPoints - 1) {
                    this.points[i] = new Vec3(pos.x, 150.0, pos.z);
                } else {
                    currentX += (RANDOM.nextDouble() - 0.5) * 4.0;
                    currentZ += (RANDOM.nextDouble() - 0.5) * 4.0;
                    this.points[i] = new Vec3(currentX, targetY, currentZ);
                }

                if (i > 0) {
                    this.shapeIndices[i - 1] = RANDOM.nextInt(2); 
                }
            }
        }

        @Override
        public void render(PoseStack.Pose pose, Vec3 camPos, float partialTicks) {
            if (RANDOM.nextFloat() < 0.25f)
                return;

            float alpha = getAlpha();
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, alpha);

            float w = this.width;
            Tesselator tesselator = Tesselator.getInstance();
            BufferBuilder builder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

            for (int i = 0; i < points.length - 1; i++) {
                Vec3 p1 = points[i];
                Vec3 p2 = points[i + 1];

                double r1x = p1.x - camPos.x;
                double r1y = p1.y - camPos.y;
                double r1z = p1.z - camPos.z;

                double r2x = p2.x - camPos.x;
                double r2y = p2.y - camPos.y;
                double r2z = p2.z - camPos.z;

                ResourceLocation tex = GLITCH_TEXS[shapeIndices[i]];
                RenderSystem.setShaderTexture(0, tex);

                float uMin = 0.0f;
                float uMax = 1.0f;
                float vMin = 0.0f;
                float vMax = 1.0f;

                
                builder.addVertex(pose, (float) (r1x - w), (float) r1y, (float) r1z).setUv(uMin, vMin);
                builder.addVertex(pose, (float) (r1x + w), (float) r1y, (float) r1z).setUv(uMax, vMin);
                builder.addVertex(pose, (float) (r2x + w), (float) r2y, (float) r2z).setUv(uMax, vMax);
                builder.addVertex(pose, (float) (r2x - w), (float) r2y, (float) r2z).setUv(uMin, vMax);

                
                builder.addVertex(pose, (float) r1x, (float) r1y, (float) (r1z - w)).setUv(uMin, vMin);
                builder.addVertex(pose, (float) r1x, (float) r1y, (float) (r1z + w)).setUv(uMax, vMin);
                builder.addVertex(pose, (float) r2x, (float) r2y, (float) (r2z + w)).setUv(uMax, vMax);
                builder.addVertex(pose, (float) r2x, (float) r2y, (float) (r2z - w)).setUv(uMin, vMax);
            }

            com.mojang.blaze3d.vertex.BufferUploader.drawWithShader(builder.buildOrThrow());
        }

        @Override
        public float getAlpha() {
            return 1.0f - ((float) this.age / this.maxLife);
        }
    }
}
