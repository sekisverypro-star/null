/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.goal.Goal
 *  net.minecraft.world.entity.ai.goal.Goal$Flag
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.AggroEngine;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import java.util.EnumSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullMimicEntity
extends Mob {
    private static final EntityDataAccessor<Boolean> DATA_IS_CHASING = SynchedEntityData.defineId(NullMimicEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private int teleportCooldown = 0;
    private float animationTime = 0.0f;
    private int lifetime = 0;
    private static final int DESPAWN_TIME = 24000;
    private int chasingTime = 0;
    private static final int CHASE_DURATION = 600;

    public NullMimicEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setInvulnerable(true);
    }

    public boolean hurt(DamageSource source, float amount) {
        if (!NullLogic.isDamageAllowed(source)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_IS_CHASING, false);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, (Goal)new MimicChaseGoal());
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    public void tick() {
        Level level;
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
            return;
        }
        if (this.teleportCooldown > 0) {
            --this.teleportCooldown;
        }
        if ((target = this.getNearestPlayer()) == null) {
            this.setIsChasing(false);
            return;
        }
        double dist = this.distanceTo((Entity)target);
        boolean shouldChaseNow = AggroEngine.shouldChase(this, target);
        if (!this.isChasing() && (dist < 10.0 || this.isLookingAtMe(target))) {
            this.setIsChasing(true);
            shouldChaseNow = true;
        }
        if (shouldChaseNow) {
            this.setIsChasing(true);
            level = this.level();
            if (level instanceof ServerLevel) {
                ServerLevel sl = (ServerLevel)level;
                sl.setDayTime(13000L);
            }
        }
        if (this.isChasing()) {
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
        if (dist > 100.0 && this.teleportCooldown <= 0) {
            this.teleportNearPlayer(target);
            this.teleportCooldown = 20;
            return;
        }
        if (this.isChasing() && dist > 2.0) {
            Vec3 dir = new Vec3(target.getX() - this.getX(), 0.0, target.getZ() - this.getZ()).normalize().scale(0.5);
            this.move(MoverType.SELF, new Vec3(dir.x, 0.0, dir.z));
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

    private boolean isLookingAtMe(Player player) {
        Vec3 toMimic;
        Vec3 playerLook = player.getViewVector(1.0f).normalize();
        double dot = playerLook.dot(toMimic = new Vec3(this.getX() - player.getX(), this.getEyeY() - player.getEyeY(), this.getZ() - player.getZ()).normalize());
        return dot > 0.95;
    }

    private void spawnBlackParticles() {
        for (int i = 0; i < 3; ++i) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 0.6;
            double py = this.getY() + this.random.nextDouble() * 1.8;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 0.6;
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
        this.teleportTo(player.getX() + Math.cos(angle) * dist, player.getY(), player.getZ() + Math.sin(angle) * dist);
    }

    public boolean isPushable() {
        return false;
    }

    public boolean isChasing() {
        return (Boolean)this.entityData.get(DATA_IS_CHASING);
    }

    public void setIsChasing(boolean chasing) {
        this.entityData.set(DATA_IS_CHASING, chasing);
    }

    public float getAnimationTime() {
        return this.animationTime;
    }

    public AnimationState getCurrentAnimationState() {
        return this.isChasing() ? AnimationState.CHASE : AnimationState.IDLE;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    private class MimicChaseGoal
    extends Goal {
        public MimicChaseGoal() {
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        public boolean canUse() {
            Player target = NullMimicEntity.this.getNearestPlayer();
            if (target == null || !target.isAlive()) {
                return false;
            }
            if (NullLogic.shouldFlee(NullMimicEntity.this)) {
                return false;
            }
            if (NullMimicEntity.this.isLookingAtMe(target)) {
                return true;
            }
            return NullMimicEntity.this.distanceTo((Entity)target) < 25.0f;
        }

        public boolean canContinueToUse() {
            Player target = NullMimicEntity.this.getNearestPlayer();
            if (target == null || !target.isAlive()) {
                return false;
            }
            if (NullLogic.shouldFlee(NullMimicEntity.this)) {
                return false;
            }
            if (NullMimicEntity.this.isLookingAtMe(target)) {
                return true;
            }
            return NullMimicEntity.this.distanceTo((Entity)target) < 25.0f;
        }

        public void start() {
            NullMimicEntity.this.setIsChasing(true);
        }

        public void stop() {
            NullMimicEntity.this.setIsChasing(false);
            NullMimicEntity.this.level().playLocalSound((Entity)NullMimicEntity.this, (SoundEvent)ModSounds.NULL_MIMIC.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
        }
    }

    public static enum AnimationState {
        IDLE,
        CHASE;

    }
}

