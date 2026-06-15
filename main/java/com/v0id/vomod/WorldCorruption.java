/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LevelChunk
 */
package com.v0id.vomod;

import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.ModBlocks;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public class WorldCorruption {
    private static final Set<Block> CORRUPTABLE_BLOCKS = new HashSet<Block>();
    private static final Set<Block> PROTECTED_BLOCKS = new HashSet<Block>();
    private static final int CORRUPTION_INTERVAL_TICKS = 200;
    private static final int MAX_BLOCKS_PER_TICK = 30;

    public static void onChunkLoad(ServerLevel level, LevelChunk chunk) {
    }

    public static void tickCorruption(ServerLevel level) {
        long gameTime = level.getGameTime();
        int spreadInterval = CorruptionStages.getCorruptionSpreadInterval();
        if (gameTime % spreadInterval != 0L) {
            return;
        }
        int stage = WorldCorruption.getMaxCorruptionStage(level);
        int currentDay = CorruptionStages.getCurrentDay();
        
        
        if (stage <= 0 && currentDay < 5) {
            return;
        }
        
        float corruptionRate = WorldCorruption.getCorruptionRate(stage);
        Random random = new Random(gameTime + (long)level.dimension().location().hashCode());
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            if (player.level() != level) continue;
            int radius = 16 + stage * 2;
            BlockPos center = player.blockPosition();
            Block corruptBlock = ModBlocks.CORRUPT_BLOCK.get();
            
            
            for (int i = 0; i < 20; i++) {
                BlockPos checkPos = center.offset(random.nextInt(radius * 2) - radius, random.nextInt(10) - 5, random.nextInt(radius * 2) - radius);
                if (level.getBlockState(checkPos).is(corruptBlock)) {
                    BlockPos target = checkPos.offset(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
                    BlockState targetState = level.getBlockState(target);
                    if (CORRUPTABLE_BLOCKS.contains(targetState.getBlock()) && !PROTECTED_BLOCKS.contains(targetState.getBlock()) && random.nextFloat() < corruptionRate) {
                        level.setBlockAndUpdate(target, corruptBlock.defaultBlockState());
                    }
                }
            }
        }
    }

    private static int getMaxCorruptionStage(ServerLevel level) {
        int maxStage = 0;
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            int stage = CorruptionStages.getStage(player.getUUID());
            if (stage <= maxStage) continue;
            maxStage = stage;
        }
        return maxStage;
    }

    private static float getCorruptionRate(int stage) {
        return switch (stage) {
            case 1 -> 0.03f;
            case 2 -> 0.08f;
            case 3 -> 0.15f;
            case 4 -> 0.25f;
            case 5 -> 0.4f;
            case 6 -> 0.55f;
            default -> 0.0f;
        };
    }

    public static void forceSpreadAroundPlayer(ServerPlayer player, int stage) {
        ServerLevel level = (ServerLevel)player.level();
        float corruptionRate = WorldCorruption.getCorruptionRate(stage);
        Random random = new Random();
        int radius = 16;
        int corrupted = 0;
        BlockPos center = player.blockPosition();
        for (int attempt = 0; attempt < 200; ++attempt) {
            int x = center.getX() + random.nextInt(radius * 2) - radius;
            int z = center.getZ() + random.nextInt(radius * 2) - radius;
            int y = center.getY() + random.nextInt(10) - 5;
            BlockPos pos = new BlockPos(x, y, z);
            BlockState state = level.getBlockState(pos);
            Block block = state.getBlock();
            if (!CORRUPTABLE_BLOCKS.contains(block) || PROTECTED_BLOCKS.contains(block) || !(random.nextFloat() < corruptionRate)) continue;
            level.setBlockAndUpdate(pos, ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
            ++corrupted;
        }
        player.sendSystemMessage((Component)Component.literal((String)("\u00a74Corrupted " + corrupted + " blocks.")));
    }

    public static boolean isOnCorruptBlock(Player player) {
        BlockPos pos = player.blockPosition().below();
        return player.level().getBlockState(pos).is((Block)ModBlocks.CORRUPT_BLOCK.get());
    }

    static {
        CORRUPTABLE_BLOCKS.add(Blocks.STONE);
        CORRUPTABLE_BLOCKS.add(Blocks.GRANITE);
        CORRUPTABLE_BLOCKS.add(Blocks.DIORITE);
        CORRUPTABLE_BLOCKS.add(Blocks.ANDESITE);
        CORRUPTABLE_BLOCKS.add(Blocks.DIRT);
        CORRUPTABLE_BLOCKS.add(Blocks.GRASS_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.COARSE_DIRT);
        CORRUPTABLE_BLOCKS.add(Blocks.ROOTED_DIRT);
        CORRUPTABLE_BLOCKS.add(Blocks.SAND);
        CORRUPTABLE_BLOCKS.add(Blocks.RED_SAND);
        CORRUPTABLE_BLOCKS.add(Blocks.GRAVEL);
        CORRUPTABLE_BLOCKS.add(Blocks.CLAY);
        CORRUPTABLE_BLOCKS.add(Blocks.TERRACOTTA);
        CORRUPTABLE_BLOCKS.add(Blocks.WHITE_TERRACOTTA);
        CORRUPTABLE_BLOCKS.add(Blocks.SANDSTONE);
        CORRUPTABLE_BLOCKS.add(Blocks.RED_SANDSTONE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE);
        CORRUPTABLE_BLOCKS.add(Blocks.TUFF);
        CORRUPTABLE_BLOCKS.add(Blocks.CALCITE);
        CORRUPTABLE_BLOCKS.add(Blocks.DRIPSTONE_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.MOSS_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.MYCELIUM);
        CORRUPTABLE_BLOCKS.add(Blocks.PODZOL);
        CORRUPTABLE_BLOCKS.add(Blocks.SNOW_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.ICE);
        CORRUPTABLE_BLOCKS.add(Blocks.PACKED_ICE);
        CORRUPTABLE_BLOCKS.add(Blocks.MUD);
        CORRUPTABLE_BLOCKS.add(Blocks.MUDDY_MANGROVE_ROOTS);
        CORRUPTABLE_BLOCKS.add(Blocks.COAL_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_COAL_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.IRON_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_IRON_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.COPPER_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_COPPER_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.GOLD_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_GOLD_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.REDSTONE_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_REDSTONE_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.EMERALD_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_EMERALD_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DIAMOND_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_DIAMOND_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.LAPIS_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.DEEPSLATE_LAPIS_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.NETHERRACK);
        CORRUPTABLE_BLOCKS.add(Blocks.NETHER_BRICKS);
        CORRUPTABLE_BLOCKS.add(Blocks.RED_NETHER_BRICKS);
        CORRUPTABLE_BLOCKS.add(Blocks.NETHER_QUARTZ_ORE);
        CORRUPTABLE_BLOCKS.add(Blocks.ANCIENT_DEBRIS);
        CORRUPTABLE_BLOCKS.add(Blocks.BASALT);
        CORRUPTABLE_BLOCKS.add(Blocks.BLACKSTONE);
        CORRUPTABLE_BLOCKS.add(Blocks.SOUL_SAND);
        CORRUPTABLE_BLOCKS.add(Blocks.SOUL_SOIL);
        CORRUPTABLE_BLOCKS.add(Blocks.WARPED_NYLIUM);
        CORRUPTABLE_BLOCKS.add(Blocks.CRIMSON_NYLIUM);
        CORRUPTABLE_BLOCKS.add(Blocks.MAGMA_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.END_STONE);
        CORRUPTABLE_BLOCKS.add(Blocks.PURPUR_BLOCK);
        CORRUPTABLE_BLOCKS.add(Blocks.PURPUR_PILLAR);
        CORRUPTABLE_BLOCKS.add(Blocks.CHORUS_PLANT);
        CORRUPTABLE_BLOCKS.add(Blocks.CHORUS_FLOWER);
        PROTECTED_BLOCKS.add(Blocks.BEDROCK);
        PROTECTED_BLOCKS.add(Blocks.CHEST);
        PROTECTED_BLOCKS.add(Blocks.TRAPPED_CHEST);
        PROTECTED_BLOCKS.add(Blocks.BARREL);
        PROTECTED_BLOCKS.add(Blocks.FURNACE);
        PROTECTED_BLOCKS.add(Blocks.BLAST_FURNACE);
        PROTECTED_BLOCKS.add(Blocks.SMOKER);
        PROTECTED_BLOCKS.add(Blocks.CRAFTING_TABLE);
        PROTECTED_BLOCKS.add(Blocks.ENCHANTING_TABLE);
        PROTECTED_BLOCKS.add(Blocks.ANVIL);
        PROTECTED_BLOCKS.add(Blocks.CHIPPED_ANVIL);
        PROTECTED_BLOCKS.add(Blocks.DAMAGED_ANVIL);
        PROTECTED_BLOCKS.add(Blocks.BEACON);
        PROTECTED_BLOCKS.add(Blocks.SPAWNER);
        PROTECTED_BLOCKS.add(Blocks.END_PORTAL_FRAME);
        PROTECTED_BLOCKS.add(Blocks.END_PORTAL);
        PROTECTED_BLOCKS.add(Blocks.NETHER_PORTAL);
        PROTECTED_BLOCKS.add(Blocks.RESPAWN_ANCHOR);
        PROTECTED_BLOCKS.add(Blocks.OBSIDIAN);
        PROTECTED_BLOCKS.add(Blocks.CRYING_OBSIDIAN);
        PROTECTED_BLOCKS.add(Blocks.REINFORCED_DEEPSLATE);
        PROTECTED_BLOCKS.add(Blocks.COMMAND_BLOCK);
        PROTECTED_BLOCKS.add(Blocks.CHAIN_COMMAND_BLOCK);
        PROTECTED_BLOCKS.add(Blocks.REPEATING_COMMAND_BLOCK);
        PROTECTED_BLOCKS.add(Blocks.STRUCTURE_BLOCK);
        PROTECTED_BLOCKS.add(Blocks.STRUCTURE_VOID);
        PROTECTED_BLOCKS.add(Blocks.BARRIER);
        PROTECTED_BLOCKS.add(Blocks.JIGSAW);
        PROTECTED_BLOCKS.add(Blocks.LIGHT);
        PROTECTED_BLOCKS.add(Blocks.DIRT_PATH);
    }
}

