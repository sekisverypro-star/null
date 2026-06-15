package com.v0id.vomod.entity;

import com.v0id.vomod.ModEntities;
import java.util.Random;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class OS245InteractEntity extends Mob {
    private Player targetPlayer = null;

    public OS245InteractEntity(EntityType<? extends Mob> type, Level level) {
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

            if (dist < 6.0) {
                this.triggerGift();
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            this.triggerGift();
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    private void triggerGift() {
        ItemStack gift = new ItemStack(Items.DIAMOND);
        ItemEntity item = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), gift);
        this.level().addFreshEntity(item);

        this.level().playSound(null, this.blockPosition(), SoundEvents.WANDERING_TRADER_YES, SoundSource.NEUTRAL, 1.0f, 1.0f);
        
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 1.0, this.getZ(), 10, 0.5, 0.5, 0.5, 0.1);
        }

        this.discard();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25)
            .add(Attributes.FOLLOW_RANGE, 120.0);
    }
}
