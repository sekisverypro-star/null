/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.client.NullOverlayHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.core.BlockPos;
import com.v0id.vomod.ModBlocks;

public class NullPrintStalkEntity
extends Mob {
    private static final EntityDataAccessor<Boolean> DATA_TRIGGERED = SynchedEntityData.defineId(NullPrintStalkEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private int lifeTime = 0;
    private ServerPlayer targetedPlayer = null;
    private static final int DESPAWN_TIME = 200;
    private boolean hasPlayedSound = false;
    private int triggeredTickCount = 0;
    private static final int CRASH_DELAY_TICKS = 40;
    private final Deque<Vec3> playerEcho = new ArrayDeque<>();
    private static final int ECHO_DELAY = 100; 

    public NullPrintStalkEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setNoAi(true);
        this.setInvulnerable(true);
        this.setNoGravity(true);
        this.setBoundingBox(new AABB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
        
        if (!world.isClientSide && world.getServer() != null) {
            world.getServer().getPlayerList().broadcastSystemMessage(
                Component.literal("Print joined the game").withStyle(net.minecraft.ChatFormatting.YELLOW),
                false
            );
        }
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TRIGGERED, false);
    }

    public void tick() {
        super.tick();
        ++this.lifeTime;
        if (this.lifeTime >= 200) {
            this.discard();
            return;
        }
        if (this.level().isClientSide) {
            return;
        }
        if (this.targetedPlayer == null || !this.targetedPlayer.isAlive()) {
            this.targetedPlayer = this.findNearestPlayer();
            if (this.targetedPlayer == null) {
                return;
            }
        }
        float targetYaw = (float)(Math.atan2(this.targetedPlayer.getZ() - this.getZ(), this.targetedPlayer.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        if (this.isTriggered()) {
            this.targetedPlayer.setYRot(targetYaw);
            this.targetedPlayer.yRotO = targetYaw;
            this.targetedPlayer.setXRot(-90.0f);
            this.targetedPlayer.xRotO = -90.0f;
            this.targetedPlayer.setDeltaMovement(Vec3.ZERO);
            this.targetedPlayer.xxa = 0.0f;
            this.targetedPlayer.zza = 0.0f;
            if (!this.hasPlayedSound) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), (net.minecraft.sounds.SoundEvent)ModSounds.DONTYOOKNOW.get(), SoundSource.HOSTILE, 8.0f, 1.0f);
                this.hasPlayedSound = true;
            }
            if (this.triggeredTickCount == 0) {
                NullOverlayHandler.triggerPrintStalkOverlay();
            }
            ++this.triggeredTickCount;
            
            
            if (this.triggeredTickCount % 5 == 0) {
                double tx = this.getX() + (this.targetedPlayer.getX() - this.getX()) * 0.4;
                double ty = this.getY() + (this.targetedPlayer.getY() - this.getY()) * 0.4;
                double tz = this.getZ() + (this.targetedPlayer.getZ() - this.getZ()) * 0.4;
                this.setPos(tx, ty, tz);
            }

            if (this.triggeredTickCount >= 40) {
                NullLogic.crashGame(this.targetedPlayer);
                this.discard();
                return;
            }
            return;
        }

        
        if (this.targetedPlayer != null) {
            this.playerEcho.addLast(this.targetedPlayer.position());
            if (this.playerEcho.size() > ECHO_DELAY) {
                Vec3 echoPos = this.playerEcho.removeFirst();
                double lerp = 0.15;
                this.setPos(
                    this.getX() + (echoPos.x - this.getX()) * lerp,
                    this.getY() + (echoPos.y - this.getY()) * lerp,
                    this.getZ() + (echoPos.z - this.getZ()) * lerp
                );
            }
        }

        if (this.isPlayerLookingAtPrintStalk()) {
            this.setTriggered(true);
            NullOverlayHandler.triggerPrintStalkOverlay();
        }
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

    private boolean isPlayerLookingAtPrintStalk() {
        Vec3 lookVec;
        if (this.targetedPlayer == null) {
            return false;
        }
        Vec3 toEntity = new Vec3(this.getX() - this.targetedPlayer.getX(), this.getEyeY() - this.targetedPlayer.getEyeY(), this.getZ() - this.targetedPlayer.getZ()).normalize();
        double dot = toEntity.dot(lookVec = this.targetedPlayer.getLookAngle().normalize());
        return dot > 0.85;
    }

    public boolean isTriggered() {
        return (Boolean)this.entityData.get(DATA_TRIGGERED);
    }

    public void setTriggered(boolean triggered) {
        this.entityData.set(DATA_TRIGGERED, triggered);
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

