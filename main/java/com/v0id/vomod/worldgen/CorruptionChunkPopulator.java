package com.v0id.vomod.worldgen;

import com.v0id.vomod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;

public class CorruptionChunkPopulator {
    public static final ResourceKey<Level> CORRUPTION_LEVEL = ResourceKey.create(Registries.DIMENSION, ResourceLocation.fromNamespaceAndPath("nullmod", "corruption"));
    
    private static final int HALL_Y = 0; 
    private static final int HALL_HEIGHT = 4;
    private static final int GRID_SIZE = 32;
    private static final int HALL_WIDTH = 3;

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        LevelAccessor levelAccessor = event.getLevel();
        if (!(levelAccessor instanceof ServerLevel)) {
            return;
        }
        ServerLevel level = (ServerLevel)levelAccessor;
        if (!level.dimension().equals(CORRUPTION_LEVEL)) {
            return;
        }
        
        ChunkPos chunkPos = event.getChunk().getPos();
        int baseX = chunkPos.x << 4;
        int baseZ = chunkPos.z << 4;
        
        BlockState corruptState = ModBlocks.CORRUPT_BLOCK.get().defaultBlockState();
        
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int worldX = baseX + x;
                int worldZ = baseZ + z;
                
                boolean isHallX = Math.abs(Math.floorMod(worldX, GRID_SIZE)) < HALL_WIDTH;
                boolean isHallZ = Math.abs(Math.floorMod(worldZ, GRID_SIZE)) < HALL_WIDTH;
                
                
                if (Math.abs(worldX) < 5 && Math.abs(worldZ) < 5) {
                    isHallX = true;
                    isHallZ = true;
                }
                
                if (isHallX || isHallZ) {
                    
                    for (int y = HALL_Y; y < HALL_Y + HALL_HEIGHT; y++) {
                        BlockPos localPos = new BlockPos(x, y, z);
                        event.getChunk().setBlockState(localPos, Blocks.AIR.defaultBlockState(), false);
                    }
                    
                    
                    if (level.random.nextFloat() < 0.1f) {
                        event.getChunk().setBlockState(new BlockPos(x, HALL_Y - 1, z), corruptState, false);
                    }
                    
                    
                    if (x == 8 && z == 8 && level.random.nextFloat() < 0.05f) {
                        com.v0id.vomod.entity.NullCorruptWatcherEntity watching = new com.v0id.vomod.entity.NullCorruptWatcherEntity(com.v0id.vomod.ModEntities.NULL_CORRUPT_WATCHER.get(), level);
                        watching.setPos(worldX + 0.5, HALL_Y + 1.0, worldZ + 0.5);
                        level.addFreshEntity(watching);
                    }
                    
                    
                    if (isHallX && isHallZ && worldX % GRID_SIZE == 0 && worldZ % GRID_SIZE == 0 && level.random.nextFloat() < 0.005f) {
                        event.getChunk().setBlockState(new BlockPos(x, HALL_Y, z), ModBlocks.WAKE_UP_BLOCK.get().defaultBlockState(), false);
                    }
                    
                    event.getChunk().setUnsaved(true); 
                }
            }
        }
    }
}
