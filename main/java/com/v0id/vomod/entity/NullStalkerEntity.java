/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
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
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.AggroEngine;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.NullModConfig;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullStalkerEntity
extends Mob {
    private boolean hasGifted = false;
    private boolean isAngry = false;
    private int lookCount = 0;
    private boolean wasLookedAt = false;
    private static final int AGGRO_LOOK_TICKS = 30;
    private int continuousLookTicks = 0;
    private boolean hasPlayedAggroSound = false;
    private static final int MAX_LOOK_COUNT = 3;
    private int chasingTime = 0;
    private static final int CHASE_DURATION = 600;

    public NullStalkerEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setNoAi(true);
        this.setSilent(true);
        this.setInvulnerable(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    public void tick() {
        if (this.level().dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY) || com.v0id.vomod.NullLogic.isOriginBossfightActive()) {
            this.discard();
            return;
        }
        Level level;
        super.tick();
        this.setDeltaMovement(0.0, this.getDeltaMovement().y, 0.0);
        if (this.level().isClientSide) {
            this.spawnBlackParticles();
            Player targetClient = this.getNearestPlayer();
            double distClient = targetClient != null ? this.distanceTo((Entity)targetClient) : Double.MAX_VALUE;
            boolean currentlyLooking = targetClient != null && this.isLookingAtMe(targetClient);
            this.isAngry = targetClient != null && (distClient < 64.0 || currentlyLooking);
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
                
                for (int i = 0; i < 10; i++) {
                    double px = target.getX() + (sl.random.nextDouble() - 0.5) * 20;
                    double py = target.getY() + sl.random.nextDouble() * 5;
                    double pz = target.getZ() + (sl.random.nextDouble() - 0.5) * 20;
                    sl.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, px, py, pz, 0.0, 0.02, 0.0);
                }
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
        boolean currentlyLooking = this.isLookingAtMe(target);
        if (currentlyLooking && !this.wasLookedAt) {
            ++this.lookCount;
            if (this.lookCount >= 3 && target instanceof ServerPlayer) {
                ServerPlayer sp = (ServerPlayer)target;
                if (!NullModConfig.KICK_INSTEAD_OF_CRASH) {
                    throw new RuntimeException("null");
                }
                sp.connection.disconnect((Component)Component.literal((String)"null"));
                return;
            }
        }
        if (currentlyLooking) {
            ++this.continuousLookTicks;
            if (this.continuousLookTicks >= 30 && target instanceof ServerPlayer) {
                ServerPlayer sp = (ServerPlayer)target;
                if (!NullModConfig.KICK_INSTEAD_OF_CRASH) {
                    throw new RuntimeException("null");
                }
                sp.connection.disconnect((Component)Component.literal((String)"null"));
                return;
            }
        } else {
            this.continuousLookTicks = Math.max(0, this.continuousLookTicks - 1);
        }
        this.wasLookedAt = currentlyLooking;
        if (!this.isAngry && (dist < 64.0 || currentlyLooking)) {
            this.isAngry = true;
            if (!this.hasPlayedAggroSound && NullModConfig.ENABLE_LOUD_SOUNDS) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.NULL_STALKER, SoundSource.HOSTILE, 4.0f, 1.0f);
                this.hasPlayedAggroSound = true;
            }
        }
        if (!this.isAngry) {
            return;
        }
        if (dist > 4.0) {
            this.level().playLocalSound((Entity)this, (SoundEvent)ModSounds.NULL_STALKER.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
            Vec3 dir = new Vec3(target.getX() - this.getX(), 0.0, target.getZ() - this.getZ()).normalize().scale(0.2);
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
        if (!this.hasGifted && dist < 3.0) {
            BlockPos pos = target.blockPosition();
            this.level().setBlock(pos, Blocks.BEDROCK.defaultBlockState(), 3);
            this.hasGifted = true;
        }
        if (dist < 2.5 && target instanceof ServerPlayer) {
            ServerPlayer sp = (ServerPlayer)target;
            NullLogic.sendToVoid(sp);
        }
    }

    private void spawnBlackParticles() {
        for (int i = 0; i < 3; ++i) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 1.0;
            double py = this.getY() + this.random.nextDouble() * 2.0;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 1.0;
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
        return dot > 0.95;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

