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
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullHorrorEntity
extends Mob {
    private int teleportCooldown = 0;
    private boolean isAngry = false;
    private float animationTime = 0.0f;
    private int lifetime = 0;
    private static final int DESPAWN_TIME = 24000;
    private int chasingTime = 0;
    private static final int CHASE_DURATION = 600;

    public NullHorrorEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setInvulnerable(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 1.0, this.getY(), this.getZ() - 1.0, this.getX() + 1.0, this.getY() + 3.0, this.getZ() + 1.0);
    }

    public void tick() {
        Player target;
        super.tick();
        ++this.lifetime;
        if (this.lifetime >= 24000) {
            this.discard();
            return;
        }
        if (this.level().isClientSide) {
            this.spawnBlackParticles();
            this.animationTime += 0.05f;
            Player targetClient = this.getNearestPlayer();
            if (targetClient != null) {
                double distClient = this.distanceTo((Entity)targetClient);
                this.isAngry = distClient < 30.0 || this.isLookingAtMe(targetClient);
            } else {
                this.isAngry = false;
            }
            return;
        }
        if (this.teleportCooldown > 0) {
            --this.teleportCooldown;
        }
        if ((target = this.getNearestPlayer()) == null) {
            return;
        }
        double dist = this.distanceTo((Entity)target);
        float targetYaw = (float)(Math.atan2(target.getZ() - this.getZ(), target.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        if (!this.isAngry && (dist < 30.0 || this.isLookingAtMe(target))) {
            this.isAngry = true;
            this.level().playLocalSound((Entity)this, (SoundEvent)ModSounds.WONKT_NODTSUJUOY.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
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
        if (!this.isAngry) {
            return;
        }
        if (dist > 200.0 && this.teleportCooldown <= 0) {
            this.teleportNearPlayer(target);
            this.teleportCooldown = 40;
            return;
        }
        if (dist > 6.0) {
            Vec3 dir = new Vec3(target.getX() - this.getX(), 0.0, target.getZ() - this.getZ()).normalize().scale(0.2);
            this.move(MoverType.SELF, new Vec3(dir.x, Math.sin((double)this.tickCount * 0.1) * 0.05, dir.z));
            Level level = this.level();
            if (level instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                NullLogic.handleEntityMovement(this, serverLevel, dir, target);
                NullLogic.handleEntityClimb(this, serverLevel);
                NullLogic.handleAimbot(this, target);
            }
        }
        NullLogic.applyNullEffects(target, dist);
        if (dist < 3.5 && target instanceof ServerPlayer) {
            ServerPlayer sp = (ServerPlayer)target;
            sp.hurt(sp.damageSources().mobAttack((LivingEntity)this), 9999.0f);
        }
    }

    private void spawnBlackParticles() {
        for (int i = 0; i < 5; ++i) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 3.0;
            double py = this.getY() + this.random.nextDouble() * 3.5;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 3.0;
            this.level().addParticle((ParticleOptions)ParticleTypes.ASH, px, py, pz, 0.0, 0.05, 0.0);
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

    private void teleportNearPlayer(Player player) {
        double angle = this.random.nextDouble() * Math.PI * 2.0;
        double dist = 30.0 + this.random.nextDouble() * 20.0;
        this.teleportTo(player.getX() + Math.cos(angle) * dist, player.getY() - 2.0, player.getZ() + Math.sin(angle) * dist);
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
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

