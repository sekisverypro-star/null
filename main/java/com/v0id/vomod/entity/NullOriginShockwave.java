package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class NullOriginShockwave extends Entity {
    public int lifeTicks = 0;
    public float radius = 0.5f;

    public NullOriginShockwave(EntityType<?> type, Level world) {
        super(type, world);
    }

    public NullOriginShockwave(Level world, double x, double y, double z) {
        super(ModEntities.NULL_ORIGIN_SHOCKWAVE.get(), world);
        
        this.setPos(x, 150.0, z);
    }

    @Override
    public void tick() {
        super.tick();
        this.lifeTicks++;
        this.radius += 0.5f; 

        if (!this.level().isClientSide) {
            AABB hitbox = new AABB(this.getX() - radius, this.getY(), this.getZ() - radius,
                                   this.getX() + radius, this.getY() + 1.5D, this.getZ() + radius);
            List<Player> players = this.level().getEntitiesOfClass(Player.class, hitbox);
            for (Player player : players) {
                
                if (player.getY() < this.getY() + 1.25) {
                    player.hurt(this.damageSources().magic(), 12.0f);
                    player.setDeltaMovement(player.getDeltaMovement().add(0, 0.8, 0)); 
                    player.hurtMarked = true;
                }
            }
            if (this.lifeTicks > 40) { 
                this.discard();
            }
        }
    }

    @Override
    protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.lifeTicks = tag.getInt("LifeTicks");
        this.radius = tag.getFloat("Radius");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("LifeTicks", this.lifeTicks);
        tag.putFloat("Radius", this.radius);
    }
}
