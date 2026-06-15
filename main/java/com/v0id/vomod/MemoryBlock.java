package com.v0id.vomod;

import com.v0id.vomod.client.MemoryScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class MemoryBlock extends Block {
    public MemoryBlock() {
        super(BlockBehaviour.Properties.of()
            .strength(2.0f)
            .sound(SoundType.WOOD));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) {
            Minecraft.getInstance().setScreen(new MemoryScreen());
        }
        return InteractionResult.SUCCESS;
    }
}
