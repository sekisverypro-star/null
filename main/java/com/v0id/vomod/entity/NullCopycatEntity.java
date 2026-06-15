/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 */
package com.v0id.vomod.entity;

import com.mojang.authlib.GameProfile;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullModConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public class NullCopycatEntity
extends Mob {
    private static final EntityDataAccessor<String> DATA_TARGET_NAME = SynchedEntityData.defineId(NullCopycatEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_TARGET_UUID = SynchedEntityData.defineId(NullCopycatEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Boolean> DATA_TRIGGERED = SynchedEntityData.defineId(NullCopycatEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_LOOK_TICKS = SynchedEntityData.defineId(NullCopycatEntity.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<String> DATA_CUSTOM_SKIN = SynchedEntityData.defineId(NullCopycatEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private ServerPlayer targetPlayer;
    private int lastLookCount = 0;
    private int continuousLookTicks = 0;
    private String lastChatMessage = "";
    private static final int MAX_LOOK_COUNT = 3;
    private static final int CONTINUOUS_LOOK_TICKS = 30;
    private int chasingTime = 0;
    private static final int CHASE_DURATION = 200;
    private double prevPlayerX = 0.0;
    private double prevPlayerZ = 0.0;

    public NullCopycatEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setInvulnerable(true);
        
        this.setNoGravity(false);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TARGET_NAME, "");
        builder.define(DATA_TARGET_UUID, "");
        builder.define(DATA_TRIGGERED, false);
        builder.define(DATA_LOOK_TICKS, 0);
        builder.define(DATA_CUSTOM_SKIN, "");
    }

    public String getCustomSkin() {
        return (String)this.entityData.get(DATA_CUSTOM_SKIN);
    }

    public void setCustomSkin(String skinUrl) {
        this.entityData.set(DATA_CUSTOM_SKIN, skinUrl);
    }

    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }
        if (this.isTriggered()) {
            return;
        }
        if (this.targetPlayer == null || !this.targetPlayer.isAlive()) {
            this.targetPlayer = this.findNearestPlayer();
            if (this.targetPlayer != null) {
                this.setCustomName((Component)Component.literal((String)this.targetPlayer.getName().getString()));
                this.entityData.set(DATA_TARGET_NAME, this.targetPlayer.getName().getString());
                this.entityData.set(DATA_TARGET_UUID, this.targetPlayer.getUUID().toString());
                try {
                    GameProfile profile = this.targetPlayer.getGameProfile();
                    if (profile != null) {
                        String playerName = profile.getName();
                        System.out.println("[NullMod] Copycat targeting player: " + playerName);
                    }
                }
                catch (Exception e) {
                    System.out.println("[NullMod] Could not get player profile");
                }
                this.level().getServer().getPlayerList().broadcastSystemMessage((Component)Component.literal((String)(this.targetPlayer.getName().getString() + " has joined the game.")), false);
                System.out.println("[NullMod] Copycat spawned mimicking: " + this.targetPlayer.getName().getString());
            }
            return;
        }
        
        double targetX = this.targetPlayer.getX();
        double targetZ = this.targetPlayer.getZ();
        
        
        double lerp = 0.1;
        double newX = this.getX() + (targetX - this.getX()) * lerp;
        double newZ = this.getZ() + (targetZ - this.getZ()) * lerp;
        
        this.setPos(newX, this.targetPlayer.getY(), newZ);
        
        
        this.lookAt(this.targetPlayer, 180.0f, 180.0f);
        this.setYHeadRot(this.getYRot());
        
        boolean playerLooking = this.isPlayerLookingAt(this, this.targetPlayer);
        if (playerLooking) {
            ++this.continuousLookTicks;
            
            this.setDeltaMovement(this.random.nextGaussian() * 0.05, 0, this.random.nextGaussian() * 0.05);
            
            if (this.continuousLookTicks >= 40) { 
                this.triggerAggro(this.targetPlayer);
            }
        } else {
            this.continuousLookTicks = Math.max(0, this.continuousLookTicks - 2);
        }
        this.entityData.set(DATA_LOOK_TICKS, this.continuousLookTicks);
        
        
        if (this.tickCount > 600) {
            this.discard();
        }
    }

    private ServerPlayer findNearestPlayer() {
        ServerPlayer nearest = null;
        double nearestDist = 256.0;
        for (ServerPlayer p : this.level().getServer().getPlayerList().getPlayers()) {
            double d = this.distanceToSqr((Entity)p);
            if (!(d < nearestDist)) continue;
            nearestDist = d;
            nearest = p;
        }
        return nearest;
    }

    private boolean isPlayerLookingAt(NullCopycatEntity entity, ServerPlayer player) {
        double dot;
        double dz;
        double dy;
        double dx = entity.getX() - player.getX();
        double dist = Math.sqrt(dx * dx + (dy = entity.getEyeY() - player.getEyeY()) * dy + (dz = entity.getZ() - player.getZ()) * dz);
        if (dist < 0.001) {
            dist = 0.001;
        }
        return (dot = (dx * player.getLookAngle().x + dy * player.getLookAngle().y + dz * player.getLookAngle().z) / dist) > 0.95;
    }

    private void triggerAggro(ServerPlayer player) {
        if (!this.isTriggered()) {
            this.setTriggered(true);
            if (NullModConfig.ENABLE_LOUD_SOUNDS) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.NULL_STALKER, SoundSource.HOSTILE, 4.0f, 1.0f);
            }
            if (NullModConfig.KICK_INSTEAD_OF_CRASH) {
                player.connection.disconnect((Component)Component.literal((String)"You looked too long."));
            } else {
                this.crashGame(player);
            }
            this.discard();
        }
    }

    private void crashGame(ServerPlayer player) {
        try {
            int[] crash = new int[]{};
            for (int i = 0; i < crash.length; ++i) {
                System.out.println(crash[i]);
            }
        }
        catch (Exception e) {
            throw new RuntimeException("NullMod: You looked too long.");
        }
    }

    public boolean isTriggered() {
        return (Boolean)this.entityData.get(DATA_TRIGGERED);
    }

    public void setTriggered(boolean triggered) {
        this.entityData.set(DATA_TRIGGERED, triggered);
    }

    public String getTargetName() {
        return (String)this.entityData.get(DATA_TARGET_NAME);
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

