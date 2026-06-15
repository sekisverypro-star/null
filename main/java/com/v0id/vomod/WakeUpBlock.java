package com.v0id.vomod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class WakeUpBlock extends Block {
    public WakeUpBlock() {
        super(Properties.of()
                .mapColor(MapColor.COLOR_PURPLE)
                .strength(-1.0f, 3600000.0f)
                .noLootTable()
                .lightLevel(state -> 12)
                .pushReaction(PushReaction.BLOCK));
    }

    @Override
    public net.minecraft.world.phys.shapes.VoxelShape getCollisionShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext context) {
        
        return net.minecraft.world.level.block.Block.box(0.1, 0.1, 0.1, 15.9, 15.9, 15.9);
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, net.minecraft.world.entity.Entity entity) {
        if (!level.isClientSide && entity instanceof ServerPlayer player) {
            if (level.dimension().location().getPath().equals("corruption")) {
                
                com.v0id.vomod.CorruptionDimension.teleportFromCorruption(player);
            }
        }
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, net.minecraft.world.entity.Entity entity) {
        
        this.entityInside(state, level, pos, entity);
        super.stepOn(level, pos, state, entity);
    }
}
