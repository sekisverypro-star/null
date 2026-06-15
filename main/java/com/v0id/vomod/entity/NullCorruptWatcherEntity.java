package com.v0id.vomod.entity;

import java.util.List;
import java.util.Random;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import com.v0id.vomod.ModSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class NullCorruptWatcherEntity extends Mob {
    private static final Random RANDOM = new Random();
    private static final EntityDataAccessor<Boolean> DATA_REPORTING = SynchedEntityData
            .defineId(NullCorruptWatcherEntity.class, (EntityDataSerializer) EntityDataSerializers.BOOLEAN);
    private int lifeTime = 0;
    private ServerPlayer targetPlayer = null;

    public NullCorruptWatcherEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
        this.noPhysics = false;
        this.setNoGravity(true);
        this.setInvulnerable(true);
        this.setSilent(true);
        this.setCustomName(Component.literal("watching"));
        this.setCustomNameVisible(true);
        
        if (!level.isClientSide()) {
            
            level.playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.CORRUPT.get(),
                    SoundSource.HOSTILE, 1.0f, 0.5f);
        }
    }

    public boolean isReporting() {
        return (Boolean) this.entityData.get(DATA_REPORTING);
    }

    public void setReporting(boolean reporting) {
        this.entityData.set(DATA_REPORTING, reporting);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 100.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    public void tick() {
        super.tick();
        ++this.lifeTime;
        Level level = this.level();
        if (level instanceof ServerLevel) {
            this.findTargetPlayer();

            if (this.targetPlayer != null) {
                
                this.lookAt(this.targetPlayer, 180.0f, 180.0f);
                this.setYHeadRot(this.getYRot());
                this.yBodyRot = this.getYRot();

                if (this.isPlayerLookingAtMe(this.targetPlayer)) {
                    
                    this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                            ModSounds.CORRUPT.get(), SoundSource.HOSTILE, 1.0f, 1.5f);
                    this.discard();
                    return;
                }

                
                if (this.tickCount % 100 == 0 && this.distanceTo(this.targetPlayer) > 6.0) {
                    this.teleportSomewhereCloser();
                }
            }

            if (this.lifeTime % 10 == 0) {
                ((ServerLevel)level).sendParticles((ParticleOptions) new DustParticleOptions(new Vector3f(0.0f, 0.0f, 0.0f), 1.0f),
                        this.getX(), this.getY() + 1.0, this.getZ(), 1, 0.2, 0.2, 0.2, 0.0);
            }
        }
    }

    private void findTargetPlayer() {
        List<ServerPlayer> players = this.level().getEntitiesOfClass(ServerPlayer.class,
                new AABB(this.blockPosition()).inflate(64.0));
        if (!players.isEmpty()) {
            this.targetPlayer = players.get(0);
        }
    }

    private boolean isPlayerLookingAtMe(ServerPlayer player) {
        Vec3 lookVec = player.getLookAngle();
        Vec3 toEntity = new Vec3(this.getX() - player.getX(),
                this.getY() + (double) this.getEyeHeight() - (player.getY() + (double) player.getEyeHeight()),
                this.getZ() - player.getZ()).normalize();
        return lookVec.dot(toEntity) > 0.98;
    }

    private void teleportSomewhereCloser() {
        if (this.targetPlayer == null) return;

        for (int i = 0; i < 10; i++) { 
            double targetDist = 6.0 + RANDOM.nextDouble() * 2.0;
            double angle = RANDOM.nextDouble() * Math.PI * 2.0;
            double newX = this.targetPlayer.getX() + Math.cos(angle) * targetDist;
            double newZ = this.targetPlayer.getZ() + Math.sin(angle) * targetDist;
            double newY = this.targetPlayer.getY();

            net.minecraft.core.BlockPos targetPos = net.minecraft.core.BlockPos.containing(newX, newY, newZ);
            if (this.level().getBlockState(targetPos).isAir()) {
                this.teleportTo(newX, newY, newZ);
                
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), 
                        net.minecraft.sounds.SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 1.0f);
                return;
            }
        }
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getAmbientSound() {
        return net.minecraft.sounds.SoundEvents.AMBIENT_CAVE.value();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 120; 
    }

    public boolean isPushable() { return false; }
    public boolean canBeCollidedWith() { return true; }
    public boolean isPickable() { return false; }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_REPORTING, false);
    }

    protected boolean shouldDropLoot() { return false; }
}
