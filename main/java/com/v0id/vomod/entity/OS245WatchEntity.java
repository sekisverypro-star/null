package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import java.util.Random;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class OS245WatchEntity extends Mob {
    private static final Random RANDOM = new Random();
    private Player targetPlayer = null;

    public OS245WatchEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }

        if (this.targetPlayer == null || this.targetPlayer.isRemoved()) {
            this.targetPlayer = this.level().getNearestPlayer(this, 120.0);
        }

        if (this.targetPlayer != null) {
            double dist = this.distanceTo(this.targetPlayer);
            this.getLookControl().setLookAt(this.targetPlayer, 30.0F, 30.0F);

            if (dist < 10.0) {
                
                this.transformToInteract((ServerLevel) this.level());
            } else if (dist < 40.0) {
                
                Vec3 fleeDir = new Vec3(this.getX() - this.targetPlayer.getX(), 0, this.getZ() - this.targetPlayer.getZ()).normalize().scale(0.35);
                this.setDeltaMovement(new Vec3(fleeDir.x, this.getDeltaMovement().y, fleeDir.z));
                this.setSprinting(true);
            } else {
                
                this.setDeltaMovement(new Vec3(0, this.getDeltaMovement().y, 0));
                this.setSprinting(false);
            }
        }
    }

    private void transformToInteract(ServerLevel level) {
        
        ItemStack gift = new ItemStack(Items.DIAMOND);
        ItemEntity item = new ItemEntity(level, this.getX(), this.getY(), this.getZ(), gift);
        level.addFreshEntity(item);

        
        level.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 1.0, this.getZ(), 10, 0.5, 0.5, 0.5, 0.1);

        this.discard();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.35)
            .add(Attributes.FOLLOW_RANGE, 120.0);
    }
}
