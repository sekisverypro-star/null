package com.v0id.vomod;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

/**
 * "Run" is a temporary visual placeholder used for the inventory flicker.
 * It should not stay in the world if players try to place it.
 */
public class RunBlock extends Block {
    public RunBlock() {
        super(Properties.of()
                .mapColor(MapColor.COLOR_BLACK)
                .strength(-1.0f, 3600000.0f)
                .noLootTable()
                .lightLevel(state -> 0)
                .pushReaction(PushReaction.BLOCK));
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (!level.isClientSide) {
            
            level.removeBlock(pos, false);
        }
    }
}

