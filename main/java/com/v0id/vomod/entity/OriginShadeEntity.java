package com.v0id.vomod.entity;

import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.ModSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class OriginShadeEntity extends NullShadeEntity {
    private int lifetime = 0;

    public OriginShadeEntity(EntityType<? extends NullShadeEntity> type, Level world) {
        super(type, world);
        this.setInvulnerable(false);
        this.setInvisible(false);
    }

    @Override
    public void tick() {
        
        if (this.level().isClientSide) {
            super.tick();
            return;
        }

        this.lifetime++;
        if (this.lifetime >= 600) {
            this.discard();
            return;
        }

        
        Player target = this.level().getNearestPlayer(this, 64.0D);
        if (target != null) {
            double dist = this.distanceTo(target);
            float targetYaw = (float)(Math.atan2(target.getZ() - this.getZ(), target.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
            this.setYRot(targetYaw);
            this.yRotO = targetYaw;

            if (dist > 1.5) {
                Vec3 dir = new Vec3(target.getX() - this.getX(), 0.0, target.getZ() - this.getZ()).normalize().scale(0.25);
                this.move(MoverType.SELF, dir);
                if (this.tickCount % 40 == 0) {
                    this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.NULL_SHADE.get(), SoundSource.HOSTILE, 1.0f, 1.0f);
                }
            } else {
                this.doHurtTarget(target);
            }
        }

        
        if (this.tickCount % 20 == 0) {
            ((ServerLevel)this.level()).sendParticles(net.minecraft.core.particles.ParticleTypes.ASH, this.getX(), this.getY() + 1, this.getZ(), 10, 0.5, 0.5, 0.5, 0.02);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof Player) {
            Player p = (Player)source.getEntity();
            if (p.getMainHandItem().getItem() instanceof FracturedBladeItem || p.getOffhandItem().getItem() instanceof FracturedBladeItem) {
                return super.hurt(source, 999.0f); 
            }
        }
        return super.hurt(source, amount);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }
}
