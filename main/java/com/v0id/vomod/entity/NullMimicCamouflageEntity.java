/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData$Builder
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.util.Mth
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullModConfig;
import com.v0id.vomod.entity.NullMimicEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullMimicCamouflageEntity
extends Mob {
    private static final EntityDataAccessor<Boolean> DATA_TRIGGERED = SynchedEntityData.defineId(NullMimicCamouflageEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private int lookTickCount = 0;
    private ServerPlayer targetedPlayer = null;
    private static final int DESPAWN_TIME = 72000;
    private static final int AGGRO_TICKS = 30;

    public NullMimicCamouflageEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setSilent(true);
        this.setNoAi(true);
        this.setInvulnerable(true);
        
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 2.9, this.getZ() + 0.3);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TRIGGERED, false);
    }

    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }
        if (this.isTriggered()) {
            return;
        }
        this.targetedPlayer = this.findNearestPlayer();
        if (this.targetedPlayer == null) {
            return;
        }

        double dist = this.distanceTo((Entity)this.targetedPlayer);
        boolean playerLookingAtEntity = this.isPlayerLookingAt(this, this.targetedPlayer);

        
        double dx = this.targetedPlayer.getX() - this.getX();
        double dz = this.targetedPlayer.getZ() - this.getZ();
        float targetYaw = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0f;
        
        float lerpYaw = Mth.approachDegrees(this.getYRot(), targetYaw, 15.0f);
        this.setYRot(lerpYaw);
        this.yRotO = lerpYaw;
        
        this.setYHeadRot(targetYaw);
        this.yHeadRotO = targetYaw;

        
        double dy = this.targetedPlayer.getEyeY() - this.getEyeY();
        double horizDist = Math.sqrt(dx * dx + dz * dz);
        float targetPitch = (float)-Math.toDegrees(Math.atan2(dy, horizDist));
        this.setXRot(Mth.approachDegrees(this.getXRot(), targetPitch, 10.0f));
        this.xRotO = this.getXRot();

        if (dist < 15.0) {
            this.triggerAggro();
            return;
        }
        if (playerLookingAtEntity) {
            ++this.lookTickCount;
            if (this.lookTickCount >= 30) {
                this.triggerAggro();
            }
        } else {
            this.lookTickCount = Math.max(0, this.lookTickCount - 1);
        }
    }

    private ServerPlayer findNearestPlayer() {
        ServerPlayer nearest = null;
        double nearestDist = 256.0;
        for (Player p : this.level().getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(256.0))) {
            double d = this.distanceToSqr((Entity)p);
            if (!(d < nearestDist)) continue;
            nearestDist = d;
            nearest = (ServerPlayer)p;
        }
        return nearest;
    }

    private boolean isPlayerLookingAt(NullMimicCamouflageEntity entity, ServerPlayer player) {
        Vec3 lookVec;
        Vec3 toEntity = new Vec3(entity.getX() - player.getX(), entity.getEyeY() - player.getEyeY(), entity.getZ() - player.getZ()).normalize();
        double dot = toEntity.dot(lookVec = player.getLookAngle().normalize());
        return dot > 0.85;
    }

    private void triggerAggro() {
        if (!this.isTriggered()) {
            this.setTriggered(true);
            if (NullModConfig.ENABLE_LOUD_SOUNDS) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.NULL_MIMIC, SoundSource.HOSTILE, 4.0f, 1.0f);
            }
            ServerLevel level = (ServerLevel)this.level();
            NullMimicEntity mimic = new NullMimicEntity(ModEntities.NULL_MIMIC.get(), (Level)level);
            mimic.setPos(this.getX(), this.getY(), this.getZ());
            level.addFreshEntity((Entity)mimic);
            if (this.targetedPlayer != null) {
                mimic.setTarget((LivingEntity)this.targetedPlayer);
            }
            this.discard();
        }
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

