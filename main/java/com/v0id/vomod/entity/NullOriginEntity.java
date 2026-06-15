/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.AnimationState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.storage.LevelResource
 *  net.minecraft.world.phys.AABB
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.NullLogic;
import com.v0id.vomod.VoidDimension;
import java.io.File;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.AABB;

public class NullOriginEntity
extends Mob {
    public final AnimationState walkAnimationState = new AnimationState();
    private int silenceTimer = 0;
    private boolean playerNear = false;
    private int lifetime = 0;
    private int closeProximityTimer = 0;

    public NullOriginEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setNoAi(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 3.0, this.getY(), this.getZ() - 3.0, this.getX() + 3.0, this.getY() + 8.0, this.getZ() + 3.0);
    }

    public void tick() {
        super.tick();
        ++this.lifetime;
        if (this.level().isClientSide) {
            this.walkAnimationState.startIfStopped(this.tickCount);
            this.spawnParticles();
            return;
        }
        Player target = this.getNearestPlayer();
        if (target == null) {
            return;
        }
        double dist = this.distanceTo((Entity)target);
        float targetYaw = (float)(Math.atan2(target.getZ() - this.getZ(), target.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        if (dist < 30.0) {
            ServerPlayer sp;
            boolean isOriginDimension;
            if (!this.playerNear) {
                this.playerNear = true;
                this.silenceTimer = 0;
                if (target instanceof ServerPlayer) {
                    ServerPlayer sp2 = (ServerPlayer)target;
                    sp2.displayClientMessage((Component)Component.literal((String)""), true);
                }
            }
            ++this.silenceTimer;
            ResourceKey dimKey = this.level().dimension();
            boolean bl = isOriginDimension = dimKey == VoidDimension.ORIGIN_BOSS_LEVEL;
            if (!isOriginDimension && dist < 20.0) {
                target.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, false, false));
                if (dist < 10.0) {
                    target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 1, false, false));
                    target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, false, false));
                }
            }
            if (dist < 5.0) {
                ++this.closeProximityTimer;
                if (this.closeProximityTimer >= 60 && target instanceof ServerPlayer) {
                    ServerPlayer sp3 = (ServerPlayer)target;
                    this.banPlayer(sp3);
                    return;
                }
            } else {
                this.closeProximityTimer = 0;
            }
            if (this.silenceTimer == 120 && target instanceof ServerPlayer) {
                sp = (ServerPlayer)target;
                sp.displayClientMessage((Component)Component.literal((String)"you shouldn't be here"), true);
            }
            if (this.silenceTimer == 240 && target instanceof ServerPlayer) {
                sp = (ServerPlayer)target;
                sp.displayClientMessage((Component)Component.literal((String)"this is where it started"), true);
            }
            if (this.silenceTimer == 360 && target instanceof ServerPlayer) {
                sp = (ServerPlayer)target;
                sp.displayClientMessage((Component)Component.literal((String)"leave now"), true);
            }
        } else {
            this.playerNear = false;
            this.silenceTimer = 0;
        }
        if (this.lifetime > 12000 && !this.playerNear) {
            this.discard();
        }
    }

    private void spawnParticles() {
        for (int i = 0; i < 8; ++i) {
            double angle = this.random.nextDouble() * Math.PI * 2.0;
            double radius = 2.0 + this.random.nextDouble() * 2.0;
            double px = this.getX() + Math.cos(angle) * radius;
            double py = this.getY() + this.random.nextDouble() * 7.0;
            double pz = this.getZ() + Math.sin(angle) * radius;
            this.level().addParticle((ParticleOptions)ParticleTypes.SMOKE, px, py, pz, 0.0, 0.02, 0.0);
        }
        if (this.random.nextInt(5) == 0) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 4.0;
            double py = this.getY() + 1.0 + this.random.nextDouble() * 5.0;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 4.0;
            this.level().addParticle((ParticleOptions)ParticleTypes.SOUL, px, py, pz, 0.0, 0.05, 0.0);
        }
    }

    private Player getNearestPlayer() {
        Player nearest = null;
        double nearestDist = 256.0;
        for (Player p : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(256.0))) {
            double d = this.distanceToSqr((Entity)p);
            if (!(d < nearestDist)) continue;
            nearestDist = d;
            nearest = p;
        }
        return nearest;
    }

    private void banPlayer(ServerPlayer player) {
        ResourceKey dimKey = player.level().dimension();
        if (dimKey == VoidDimension.VOID_LEVEL) {
            player.hurt(player.level().damageSources().generic(), 6.0f);
            return;
        }
        MinecraftServer server = player.getServer();
        if (server == null) {
            return;
        }
        player.displayClientMessage((Component)Component.literal((String)"you saw too much"), true);
        server.execute(() -> {
            try {
                File worldDir = server.getWorldPath(LevelResource.ROOT).toFile();
                if (worldDir.exists()) {
                    this.deleteDirectory(worldDir);
                }
                player.connection.disconnect((Component)Component.literal((String)"This is only the beginning."));
            }
            catch (Exception e) {
                e.printStackTrace();
                player.connection.disconnect((Component)Component.literal((String)"This is only the beginning."));
            }
        });
    }

    private void deleteDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    this.deleteDirectory(f);
                    continue;
                }
                f.delete();
            }
        }
        dir.delete();
    }

    public boolean isPushable() {
        return false;
    }

    public boolean isInvisible() {
        return false;
    }

    public boolean hurt(DamageSource source, float amount) {
        if (!NullLogic.isDamageAllowed(source)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 1000.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

