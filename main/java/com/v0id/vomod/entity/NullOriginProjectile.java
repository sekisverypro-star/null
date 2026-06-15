package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;

public class NullOriginProjectile extends AbstractHurtingProjectile {
    public NullOriginProjectile(EntityType<? extends NullOriginProjectile> type, Level world) {
        super(type, world);
    }

    public NullOriginProjectile(Level world, LivingEntity shooter, Vec3 power) {
        super(ModEntities.NULL_ORIGIN_PROJECTILE.get(), shooter, power, world);
        this.setPos(shooter.getX(), shooter.getEyeY(), shooter.getZ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            for (int i = 0; i < 3; ++i) {
                this.level().addParticle(ParticleTypes.SQUID_INK, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
                this.level().addParticle(ParticleTypes.PORTAL, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if (!this.level().isClientSide && hitResult.getEntity() instanceof LivingEntity target && target != this.getOwner()) {
            target.hurt(this.damageSources().magic(), 8.0f);
        }
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }
}
