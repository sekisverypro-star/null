/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.MapColor
 *  net.minecraft.world.level.material.PushReaction
 */
package com.v0id.vomod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class CorruptBlock
extends Block {
    public CorruptBlock() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(-1.0f, 3600000.0f).noLootTable().isValidSpawn((state, level, pos, entity) -> true).pushReaction(PushReaction.BLOCK).lightLevel(state -> 0));
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() < 0.15f) {
            double x = (double)pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.8;
            double y = (double)pos.getY() + 1.0 + random.nextDouble() * 0.5;
            double z = (double)pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.8;
            level.addParticle((ParticleOptions)ParticleTypes.ASH, x, y, z, 0.0, 0.02, 0.0);
        }
    }

    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity instanceof LivingEntity) {
            LivingEntity living = (LivingEntity)entity;
            if (!level.isClientSide && (entity.getBlockY() == pos.getY() + 1 || entity.getY() - (double)pos.getY() < 1.5) && level.getGameTime() % 10L == 0L) {
                living.hurt(level.damageSources().magic(), 1.0f);
            }
        }
    }
}

