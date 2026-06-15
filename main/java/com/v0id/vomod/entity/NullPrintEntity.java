/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.AnimationState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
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
import com.v0id.vomod.NullModConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import com.v0id.vomod.ModBlocks;

public class NullPrintEntity
extends Mob {
    private static final EntityDataAccessor<Boolean> DATA_DOOMED = SynchedEntityData.defineId(NullPrintEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    public final AnimationState stareAnimationState = new AnimationState();
    private int lifeTime = 0;
    private int teleportTimer = 0;
    private int doomedTimer = 0;
    private int facePlayerTimer = 0;
    private ServerPlayer targetedPlayer = null;
    private static final int DESPAWN_TIME = 24000;

    public NullPrintEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setNoAi(true);
        this.setInvulnerable(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_DOOMED, false);
    }

    public void tick() {
        super.tick();
        ++this.lifeTime;
        if (this.lifeTime >= 24000 && !this.isDoomed()) {
            this.discard();
            return;
        }
        if (this.level().isClientSide) {
            if (this.isDoomed()) {
                this.stareAnimationState.startIfStopped(this.tickCount);
            } else {
                this.stareAnimationState.stop();
            }
            return;
        }
        ++this.lifeTime;
        if (this.targetedPlayer == null || !this.targetedPlayer.isAlive()) {
            this.targetedPlayer = this.findNearestPlayer();
            if (this.targetedPlayer == null) {
                return;
            }
        }
        float targetYaw = (float)(Math.atan2(this.targetedPlayer.getZ() - this.getZ(), this.targetedPlayer.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        if (this.lifeTime <= 200 && !this.isDoomed()) {
            ++this.teleportTimer;
            if (this.teleportTimer >= 10) {
                
                if (this.targetedPlayer != null) {
                    this.level().playSound(null, this.targetedPlayer.getX(), this.targetedPlayer.getY(), this.targetedPlayer.getZ(),
                                           ModSounds.PRINT_IS_HERE, SoundSource.HOSTILE, 1.0f, 1.0f);
                }
                this.teleportBehindPlayer();
                this.teleportTimer = 0;
            }
            if (this.isPlayerLookingAtPrint()) {
                this.setDoomed(true);
                if (this.targetedPlayer != null) {
                    this.targetedPlayer.displayClientMessage((Component)Component.literal((String)"<print> print(\".. / -.-. .- -. / --- -. .-.. -.-- / ... .- ...- . / -.-- --- ..- / -.. --- .. -. --. / - .... .. ... .-.-.- / --. --- --- -.. -... -.-- . .-.-.-\")"), false);
                    if (NullModConfig.ENABLE_LOUD_SOUNDS) {
                        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.HAM22, SoundSource.HOSTILE, 4.0f, 1.0f);
                    }
                }
            }
        } else if (this.lifeTime > 200 && !this.isDoomed()) {
            this.discard();
            return;
        }
        if (this.isDoomed()) {
            this.teleportInFrontOfPlayer();
            ++this.doomedTimer;
            if (this.doomedTimer >= 60) {
                this.discard();
                NullLogic.crashGame(this.targetedPlayer);
            }
        }
        double dist = this.distanceTo((Entity)this.targetedPlayer);
        NullLogic.applyNullEffects((Player)this.targetedPlayer, dist);
    }

    @Override
    public void remove(RemovalReason reason) {
        if (!this.level().isClientSide && (reason == RemovalReason.DISCARDED || reason == RemovalReason.KILLED)) {
            BlockPos pos = this.blockPosition();
            if (this.level().getBlockState(pos).isAir() || this.level().getBlockState(pos).canBeReplaced()) {
                this.level().setBlockAndUpdate(pos, ModBlocks.MEMORY_BLOCK.get().defaultBlockState());
            }
        }
        super.remove(reason);
    }

    private ServerPlayer findNearestPlayer() {
        ServerPlayer nearest = null;
        double nearestDist = 256.0;
        for (ServerPlayer p : this.level().getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(256.0))) {
            double d = this.distanceToSqr((Entity)p);
            if (!(d < nearestDist)) continue;
            nearestDist = d;
            nearest = p;
        }
        return nearest;
    }

    private void teleportBehindPlayer() {
        if (this.targetedPlayer == null) {
            return;
        }
        double yaw = Math.toRadians(this.targetedPlayer.getYRot());
        double tx = this.targetedPlayer.getX() + Math.sin(yaw) * 1.0;
        double tz = this.targetedPlayer.getZ() - Math.cos(yaw) * 1.0;
        this.teleportTo(tx, this.targetedPlayer.getY(), tz);
    }

    private void teleportInFrontOfPlayer() {
        if (this.targetedPlayer == null) {
            return;
        }
        double yaw = Math.toRadians(this.targetedPlayer.getYRot());
        double tx = this.targetedPlayer.getX() - Math.sin(yaw) * 1.0;
        double tz = this.targetedPlayer.getZ() + Math.cos(yaw) * 1.0;
        this.teleportTo(tx, this.targetedPlayer.getY(), tz);
    }

    private boolean isPlayerLookingAtPrint() {
        Vec3 lookVec;
        if (this.targetedPlayer == null) {
            return false;
        }
        Vec3 toEntity = new Vec3(this.getX() - this.targetedPlayer.getX(), this.getEyeY() - this.targetedPlayer.getEyeY(), this.getZ() - this.targetedPlayer.getZ()).normalize();
        double dot = toEntity.dot(lookVec = this.targetedPlayer.getLookAngle().normalize());
        return dot > 0.85;
    }

    public boolean isDoomed() {
        return (Boolean)this.entityData.get(DATA_DOOMED);
    }

    public void setDoomed(boolean doomed) {
        this.entityData.set(DATA_DOOMED, doomed);
    }

    public ServerPlayer getTargetedPlayer() {
        return this.targetedPlayer;
    }

    public boolean isPushable() {
        return false;
    }

    public boolean hurt(DamageSource source, float amount) {
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

