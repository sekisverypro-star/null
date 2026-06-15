/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.DustParticleOptions
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3f
 */
package com.v0id.vomod.entity;

import java.util.List;
import java.util.Random;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.client.NullOverlayHandler;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class NullWatchingEntity
        extends Mob {
    private static final Random RANDOM = new Random();
    private static final EntityDataAccessor<Boolean> DATA_REPORTING = SynchedEntityData
            .defineId(NullWatchingEntity.class, (EntityDataSerializer) EntityDataSerializers.BOOLEAN);
    private int lifeTime = 0;
    private ServerPlayer targetPlayer = null;
    private int teleportTimer = 0;

    public NullWatchingEntity(EntityType type, Level level) {
        super(type, level);
        this.noPhysics = false;
        this.setNoGravity(true);
        this.setInvulnerable(true);
        this.setSilent(true);
        this.setCustomName((Component) Component.literal((String) "watching"));
        this.setCustomNameVisible(true);
        if (!level.isClientSide()) {
            level.playSound(null, this.getX(), this.getY(), this.getZ(), (Holder) SoundEvents.AMBIENT_CAVE,
                    SoundSource.HOSTILE, 1.0f, 1.0f);

            
            if (level instanceof ServerLevel) {
                ServerLevel sl = (ServerLevel) level;
                boolean isCorruption = sl.dimension().location().getPath().equals("corruption");
                if (!isCorruption) {
                    sl.getServer().getPlayerList().broadcastSystemMessage(
                            Component.literal("watching joined the game").withStyle(net.minecraft.ChatFormatting.YELLOW),
                            false);
                }
            }
        }
    }

    public boolean isReporting() {
        return (Boolean) this.entityData.get(DATA_REPORTING);
    }

    public void setReporting(boolean reporting) {
        this.entityData.set(DATA_REPORTING, reporting);
    }

    public void triggerManualReport() {
        this.setReporting(true);
        if (this.level() instanceof ServerLevel sl) {
            sl.getServer().tell(new net.minecraft.server.TickTask(sl.getServer().getTickCount() + 16, () -> {
                if (this.isAlive()) this.setReporting(false);
            }));
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 100.0).add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    public void tick() {
        super.tick();
        ++this.lifeTime;
        Level level = this.level();
        if (level instanceof ServerLevel) {
            ServerLevel sl = (ServerLevel) level;
            this.findTargetPlayer();

            if (this.targetPlayer != null) {
                
                this.lookAt(this.targetPlayer, 180.0f, 180.0f);
                this.setYHeadRot(this.getYRot());
                this.yBodyRot = this.getYRot();

                if (this.isPlayerLookingAtMe(this.targetPlayer)) {
                    this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                            (Holder) SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 1.0f);
                    this.discard();
                    return;
                }

                
                if (this.tickCount % 100 == 0 && this.distanceTo(this.targetPlayer) > 10.0) {
                    if (RANDOM.nextDouble() < 0.2) { 
                        this.setReporting(true);
                        this.teleportSomewhereCloser();
                    } else {
                        this.teleportSomewhereCloser();
                    }
                }

                if (this.isReporting() && this.tickCount % 20 == 0) {
                    this.setReporting(false);
                }
            }

            if (this.lifeTime % 10 == 0) {
                sl.sendParticles((ParticleOptions) new DustParticleOptions(new Vector3f(0.0f, 0.0f, 0.0f), 1.0f),
                        this.getX(), this.getY() + 1.0, this.getZ(), 1, 0.2, 0.2, 0.2, 0.0);
            }
        }
    }

    private void findTargetPlayer() {
        List players = this.level().getEntitiesOfClass(ServerPlayer.class,
                new AABB(this.blockPosition()).inflate(50.0));
        if (!players.isEmpty()) {
            this.targetPlayer = (ServerPlayer) players.get(0);
        }
    }

    private boolean isPlayerLookingAtMe(ServerPlayer player) {
        Vec3 toEntity;
        Vec3 lookVec = player.getLookAngle();
        return lookVec.dot(toEntity = new Vec3(this.getX() - player.getX(),
                this.getY() + (double) this.getEyeHeight() - (player.getY() + (double) player.getEyeHeight()),
                this.getZ() - player.getZ()).normalize()) > 0.98;
    }

    private void teleportSomewhereCloser() {
        if (this.targetPlayer == null)
            return;

        
        double targetDist = 8.0 + RANDOM.nextDouble() * 2.0;
        double angle = RANDOM.nextDouble() * Math.PI * 2.0;
        double newX = this.targetPlayer.getX() + Math.cos(angle) * targetDist;
        double newZ = this.targetPlayer.getZ() + Math.sin(angle) * targetDist;

        
        int newY = this.level().getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, (int)newX, (int)newZ);
        
        
        for (int i = 0; i < 15; i++) {
            double testAngle = RANDOM.nextDouble() * Math.PI * 2.0;
            double tx = this.targetPlayer.getX() + Math.cos(testAngle) * targetDist;
            double tz = this.targetPlayer.getZ() + Math.sin(testAngle) * targetDist;
            int ty = this.level().getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, (int)tx, (int)tz);
            
            
            net.minecraft.world.phys.Vec3 playerEyes = this.targetPlayer.getEyePosition();
            net.minecraft.world.phys.Vec3 entityEyes = new net.minecraft.world.phys.Vec3(tx, ty + 1.5, tz);
            
            net.minecraft.world.level.ClipContext context = new net.minecraft.world.level.ClipContext(
                playerEyes, entityEyes, 
                net.minecraft.world.level.ClipContext.Block.COLLIDER, 
                net.minecraft.world.level.ClipContext.Fluid.NONE, 
                this.targetPlayer
            );
            
            if (this.level().clip(context).getType() != net.minecraft.world.phys.HitResult.Type.MISS) {
                
                if (this.level().noCollision(this, this.getBoundingBox().move(tx - this.getX(), ty - this.getY(), tz - this.getZ()))) {
                    newX = tx;
                    newZ = tz;
                    newY = ty;
                    break;
                }
            }
        }
        
        this.teleportTo(newX, newY, newZ);
    }

    public boolean isPushable() {
        return false;
    }

    public boolean canBeCollidedWith() {
        return true;
    }

    public boolean isPickable() {
        return false;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_REPORTING, false);
    }

    protected boolean shouldDropLoot() {
        return false;
    }
}
