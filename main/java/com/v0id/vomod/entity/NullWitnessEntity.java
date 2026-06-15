/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.SignBlockEntity
 *  net.minecraft.world.level.block.entity.SignText
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 */
package com.v0id.vomod.entity;

import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class NullWitnessEntity
extends Mob {
    private int lifetime = 0;
    private int watchTimer = 0;
    private boolean hasLeftMessage = false;
    private ServerPlayer targetedPlayer = null;
    private static final int WATCH_DURATION = 100;
    private static final int DESPAWN_TIME = 24000;
    private static final String[] MESSAGES = new String[]{"i saw what you did", "they remember", "dont trust the void", "you were here before", "its watching you", "he knows", "we all saw", "the origin waits", "fractured again", "nobody leaves"};

    public NullWitnessEntity(EntityType<? extends Mob> type, Level world) {
        super(type, world);
        this.setNoAi(true);
        this.setSilent(true);
        this.setInvulnerable(true);
    }

    protected AABB makeBoundingBox() {
        return new AABB(this.getX() - 0.3, this.getY(), this.getZ() - 0.3, this.getX() + 0.3, this.getY() + 1.8, this.getZ() + 0.3);
    }

    public void tick() {
        super.tick();
        this.setDeltaMovement(0.0, this.getDeltaMovement().y, 0.0);
        ++this.lifetime;
        if (this.lifetime >= 24000) {
            this.level().playLocalSound((Entity)this, (SoundEvent)ModSounds.NULL_WITNESS.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
            this.discard();
            return;
        }
        if (this.level().isClientSide) {
            this.spawnParticles();
            return;
        }
        if (this.targetedPlayer == null || !this.targetedPlayer.isAlive()) {
            this.targetedPlayer = this.findNearestPlayer();
            if (this.targetedPlayer == null) {
                if (this.lifetime > 200) {
                    this.discard();
                }
                return;
            }
        }
        float targetYaw = (float)(Math.atan2(this.targetedPlayer.getZ() - this.getZ(), this.targetedPlayer.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        this.setYRot(targetYaw);
        this.yRotO = targetYaw;
        double dist = this.distanceTo((Entity)this.targetedPlayer);
        NullLogic.applyNullEffects((Player)this.targetedPlayer, dist);
        ++this.watchTimer;
        if (this.watchTimer >= 100 && !this.hasLeftMessage) {
            this.hasLeftMessage = true;
            this.leaveMessage();
        }
        if (this.hasLeftMessage && this.watchTimer >= 140) {
            for (int i = 0; i < 20; ++i) {
                double px = this.getX() + (this.random.nextDouble() - 0.5) * 1.5;
                double py = this.getY() + this.random.nextDouble() * 2.0;
                double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 1.5;
                this.level().addParticle((ParticleOptions)ParticleTypes.SMOKE, px, py, pz, 0.0, 0.05, 0.0);
            }
            this.discard();
        }
    }

    private void leaveMessage() {
        BlockEntity blockEntity;
        BlockPos signPos = this.blockPosition();
        BlockPos belowPos = signPos.below();
        if (this.level().getBlockState(belowPos).isAir()) {
            this.level().setBlockAndUpdate(belowPos, Blocks.OAK_PLANKS.defaultBlockState());
        }
        BlockState signState = Blocks.OAK_WALL_SIGN.defaultBlockState();
        if (this.level().setBlockAndUpdate(signPos, signState) && (blockEntity = this.level().getBlockEntity(signPos)) instanceof SignBlockEntity) {
            SignBlockEntity sign = (SignBlockEntity)blockEntity;
            String message = MESSAGES[this.random.nextInt(MESSAGES.length)];
            SignText text = sign.getFrontText();
            if (message.length() <= 15) {
                text.setMessage(0, (Component)Component.literal((String)message));
            } else {
                int mid = message.length() / 2;
                int splitAt = message.lastIndexOf(32, mid);
                if (splitAt == -1) {
                    splitAt = mid;
                }
                text.setMessage(0, (Component)Component.literal((String)message.substring(0, splitAt)));
                text.setMessage(1, (Component)Component.literal((String)message.substring(splitAt).trim()));
            }
            sign.setText(text, true);
        }
    }

    private void spawnParticles() {
        for (int i = 0; i < 2; ++i) {
            double px = this.getX() + (this.random.nextDouble() - 0.5) * 1.0;
            double py = this.getY() + this.random.nextDouble() * 2.0;
            double pz = this.getZ() + (this.random.nextDouble() - 0.5) * 1.0;
            this.level().addParticle((ParticleOptions)ParticleTypes.ASH, px, py, pz, 0.0, 0.02, 0.0);
        }
    }

    private ServerPlayer findNearestPlayer() {
        ServerPlayer nearest = null;
        double nearestDist = 128.0;
        for (ServerPlayer p : this.level().getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(128.0))) {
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

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }
}

