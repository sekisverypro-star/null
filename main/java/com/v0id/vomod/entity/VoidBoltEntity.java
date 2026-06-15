package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.WitherSkull;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class VoidBoltEntity extends WitherSkull {
    public VoidBoltEntity(EntityType<VoidBoltEntity> type, Level world) {
        super(type, world);
    }

    public VoidBoltEntity(Level world, LivingEntity shooter, Vec3 power) {
        super(ModEntities.VOID_BOLT.get(), world);
        this.setOwner(shooter);
        this.setPos(shooter.getX(), shooter.getEyeY(), shooter.getZ());
        this.setDeltaMovement(power);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            for (int i = 0; i < 2; ++i) {
                this.level().addParticle(ParticleTypes.SQUID_INK, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
            }
        }
    }

    @Override
    public boolean isDangerous() {
        return false; 
    }
}
