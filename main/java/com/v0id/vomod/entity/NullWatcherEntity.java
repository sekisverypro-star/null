/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.AnimationState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.AggroEngine;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullWatcherEntity
extends Mob {
    private boolean isAngry = false;
    private int teleportCooldown = 0;
    private int messageTimer = 0;
    private int lifetime = 0;
    private static final int DESPAWN_TIME = 24000;
    private int chasingTime = 0;
    private static final int CHASE_DURATION = 600;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();

    public NullWatcherEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setInvulnerable(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    public void tick() {
        Level level;
        super.tick();
        if (this.level().isClientSide) {
            double dist;
            this.spawnBlackParticles();
            Player target = this.getNearestPlayer();
            this.isAngry = target != null ? (dist = (double)this.distanceTo((Entity)target)) < 64.0 || this.isLookingAtMe(target) : false;
            if (this.isAngry && target != null && this.distanceTo((Entity)target) > 4.0f) {
                this.walkAnimationState.startIfStopped(this.tickCount);
                this.idleAnimationState.stop();
            } else {
                this.idleAnimationState.startIfStopped(this.tickCount);
                this.walkAnimationState.stop();
            }
            this.walkAnimationState.updateTime(1.0f, 1.0f);
            this.idleAnimationState.updateTime(1.0f, 1.0f);
            return;
        }
        if (this.teleportCooldown > 0) {
            --this.teleportCooldown;
        }
        if (this.messageTimer > 0) {
            --this.messageTimer;
        }
        ++this.lifetime;
        if (this.lifetime >= 24000) {
            this.discard();
            return;
        }
        Player target = this.getNearestPlayer();
        if (target == null) {
            return;
        }
        double dist = this.distanceTo((Entity)target);
        boolean shouldChaseNow = AggroEngine.shouldChase(this, target);
        if (shouldChaseNow) {
            this.isAngry = true;
            level = this.level();
            if (level instanceof ServerLevel) {
                ServerLevel sl = (ServerLevel)level;
                sl.setDayTime(13000L);
            }
        }
        if (this.isAngry) {
            ++this.chasingTime;
            if (this.chasingTime >= 600) {
                this.discard();
                return;
            }
        } else {
            this.chasingTime = 0;
        }
        if (dist > 50.0 && (level = this.level()) instanceof ServerLevel) {
            ServerLevel sl2 = (ServerLevel)level;
            sl2.setDayTime(6000L);
        }
        float targetYaw = (float)(Math.atan2(target.getZ() - this.getZ(), target.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        if (!this.isAngry && (dist < 64.0 || this.isLookingAtMe(target))) {
            this.isAngry = true;
            this.level().playLocalSound((Entity)this, (SoundEvent)ModSounds.NULL_WATCHER.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
        }
        if (!this.isAngry) {
            return;
        }
        if (dist > 4.0) {
            this.level().playLocalSound((Entity)this, (SoundEvent)ModSounds.NULL_WATCHER.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
            Vec3 dir = new Vec3(target.getX() - this.getX(), target.getY() - this.getY(), target.getZ() - this.getZ()).normalize().scale(0.2);
            this.move(MoverType.SELF, dir);
            Level level2 = this.level();
            if (level2 instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level2;
                NullLogic.handleEntityMovement(this, serverLevel, dir, target);
                NullLogic.handleEntityClimb(this, serverLevel);
                NullLogic.handleAimbot(this, target);
            }
        }
        NullLogic.applyNullEffects(target, dist);
        if (dist < 2.5 && target instanceof ServerPlayer) {
            ServerPlayer sp = (ServerPlayer)target;
            NullLogic.sendToVoid(sp);
        }
    }

    private void spawnBlackParticles() {
        for (int i = 0; i < 3; ++i) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 2.0;
            double py = this.getY() + this.random.nextDouble() * 3.0;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 2.0;
            this.level().addParticle((ParticleOptions)ParticleTypes.ASH, px, py, pz, 0.0, 0.05, 0.0);
        }
    }

    private Player getNearestPlayer() {
        Player nearest = null;
        double nearestDist = Double.MAX_VALUE;
        for (Player p : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(512.0))) {
            double d = this.distanceToSqr((Entity)p);
            if (!(d < nearestDist)) continue;
            nearestDist = d;
            nearest = p;
        }
        return nearest;
    }

    private void teleportNearPlayer(Player player) {
        double angle = this.random.nextDouble() * Math.PI * 2.0;
        double dist = 30.0 + this.random.nextDouble() * 20.0;
        double tx = player.getX() + Math.cos(angle) * dist;
        double tz = player.getZ() + Math.sin(angle) * dist;
        this.teleportTo(tx, player.getY(), tz);
    }

    public boolean isPushable() {
        return false;
    }

    public boolean hurt(DamageSource source, float amount) {
        if (!NullLogic.isDamageAllowed(source)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    public boolean isAngry() {
        return this.isAngry;
    }

    private boolean isLookingAtMe(Player player) {
        Vec3 toEntity;
        Vec3 playerLook = player.getViewVector(1.0f).normalize();
        double dot = playerLook.dot(toEntity = new Vec3(this.getX() - player.getX(), this.getEyeY() - player.getEyeY(), this.getZ() - player.getZ()).normalize());
        return dot > 0.8;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

