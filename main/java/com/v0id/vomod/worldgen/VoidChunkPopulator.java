/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.network.Filterable
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.WrittenBookContent
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.ChestBlockEntity
 *  net.minecraft.world.level.block.entity.SignBlockEntity
 *  net.minecraft.world.level.block.entity.SignText
 *  net.minecraft.world.level.chunk.ChunkAccess
 */
package com.v0id.vomod.worldgen;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.network.Filterable;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.chunk.ChunkAccess;

public class VoidChunkPopulator {
    private static final double EXIT_CHANCE = 0.005;
    private static final int ROOM_SIZE = 16;
    private static final int ROOM_HEIGHT = 4;
    private static final int FLOOR_Y = 0;
    private static final int DOOR_POS = 6;

    public static void populateVoidChunk(ServerLevel level, ChunkAccess chunk) {
        ChunkPos chunkPos = chunk.getPos();
        long seed = (long)chunkPos.x * 341873128712L + (long)chunkPos.z * 132897987541L;
        RandomSource random = RandomSource.create((long)seed);
        int baseX = chunkPos.x * 16;
        int baseZ = chunkPos.z * 16;
        VoidChunkPopulator.generateRoomBlocks(level, baseX, baseZ, random);
    }

    private static void generateRoomBlocks(ServerLevel level, int baseX, int baseZ, RandomSource random) {
        int z;
        int y;
        int x;
        boolean isExitRoom = random.nextDouble() < 0.005;
        for (x = 1; x < 15; ++x) {
            for (int z2 = 1; z2 < 15; ++z2) {
                level.setBlockAndUpdate(new BlockPos(baseX + x, 0, baseZ + z2), Blocks.BEDROCK.defaultBlockState());
            }
        }
        for (x = 1; x < 15; ++x) {
            for (y = 1; y < 4; ++y) {
                level.setBlockAndUpdate(new BlockPos(baseX + x, 0 + y, baseZ), Blocks.BEDROCK.defaultBlockState());
                level.setBlockAndUpdate(new BlockPos(baseX + x, 0 + y, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
            }
        }
        for (z = 1; z < 15; ++z) {
            for (y = 1; y < 4; ++y) {
                level.setBlockAndUpdate(new BlockPos(baseX, 0 + y, baseZ + z), Blocks.BEDROCK.defaultBlockState());
                level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 0 + y, baseZ + z), Blocks.BEDROCK.defaultBlockState());
            }
        }
        for (x = 0; x < 16; ++x) {
            level.setBlockAndUpdate(new BlockPos(baseX + x, 4, baseZ), Blocks.BEDROCK.defaultBlockState());
            level.setBlockAndUpdate(new BlockPos(baseX + x, 4, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
        }
        for (z = 0; z < 16; ++z) {
            level.setBlockAndUpdate(new BlockPos(baseX, 4, baseZ + z), Blocks.BEDROCK.defaultBlockState());
            level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 4, baseZ + z), Blocks.BEDROCK.defaultBlockState());
        }
        level.setBlockAndUpdate(new BlockPos(baseX + 1, 1, baseZ), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 1, 2, baseZ), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 2, 1, baseZ), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 2, 2, baseZ), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 1, 1, baseZ + 16 - 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 1, 2, baseZ + 16 - 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 2, 1, baseZ + 16 - 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 2, 2, baseZ + 16 - 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 1, baseZ + 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 2, baseZ + 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 1, baseZ + 2), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 2, baseZ + 2), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 1, baseZ + 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 2, baseZ + 1), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 1, baseZ + 2), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 2, baseZ + 2), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 3, 1, baseZ), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 3, 2, baseZ), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 13, 1, baseZ), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 13, 2, baseZ), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 3, 1, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 3, 2, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 13, 1, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 13, 2, baseZ + 16 - 1), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 1, baseZ + 3), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 2, baseZ + 3), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 1, baseZ + 13), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX, 2, baseZ + 13), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 1, baseZ + 3), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 2, baseZ + 3), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 1, baseZ + 13), Blocks.BEDROCK.defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(baseX + 16 - 1, 2, baseZ + 13), Blocks.BEDROCK.defaultBlockState());
        if (isExitRoom) {
            VoidChunkPopulator.createExitRoomContent(level, baseX, baseZ);
        }
    }

    private static void createExitRoomContent(ServerLevel level, int baseX, int baseZ) {
        int centerX = baseX + 7;
        int centerZ = baseZ + 7;
        for (int x = centerX - 1; x <= centerX + 2; ++x) {
            for (int z = centerZ - 1; z <= centerZ + 2; ++z) {
                level.setBlockAndUpdate(new BlockPos(x, 1, z), Blocks.AIR.defaultBlockState());
            }
        }
        level.setBlockAndUpdate(new BlockPos(centerX, 1, centerZ), Blocks.CHEST.defaultBlockState());
        BlockPos signPos1 = new BlockPos(centerX - 1, 1, centerZ);
        BlockPos signPos2 = new BlockPos(centerX + 2, 1, centerZ);
        BlockPos signPos3 = new BlockPos(centerX, 1, centerZ - 1);
        BlockPos signPos4 = new BlockPos(centerX, 1, centerZ + 2);
        level.setBlockAndUpdate(signPos1, Blocks.OAK_WALL_SIGN.defaultBlockState());
        level.setBlockAndUpdate(signPos2, Blocks.OAK_WALL_SIGN.defaultBlockState());
        level.setBlockAndUpdate(signPos3, Blocks.OAK_WALL_SIGN.defaultBlockState());
        level.setBlockAndUpdate(signPos4, Blocks.OAK_WALL_SIGN.defaultBlockState());
        VoidChunkPopulator.setSignText(level, signPos1, "they are");
        VoidChunkPopulator.setSignText(level, signPos2, "watching");
        VoidChunkPopulator.setSignText(level, signPos3, "you");
        VoidChunkPopulator.setSignText(level, signPos4, "run");
        BlockPos chestPos = new BlockPos(centerX, 1, centerZ);
        BlockEntity blockEntity = level.getBlockEntity(chestPos);
        if (blockEntity instanceof ChestBlockEntity) {
            ChestBlockEntity chest = (ChestBlockEntity)blockEntity;
            ItemStack book = new ItemStack((ItemLike)Items.WRITTEN_BOOK);
            WrittenBookContent content = new WrittenBookContent(Filterable.passThrough("face your fears, and fall down"), "Unknown", 0, List.of(Filterable.passThrough(Component.literal("they are watching you")), Filterable.passThrough(Component.literal("they are stalking you")), Filterable.passThrough(Component.literal("they are all witnesses of you")), Filterable.passThrough(Component.literal("they are a shade of a soul")), Filterable.passThrough(Component.literal("what remains is a print of the past."))), true);
            book.set(DataComponents.WRITTEN_BOOK_CONTENT, content);
            chest.setItem(0, book);
        }
    }

    private static void setSignText(ServerLevel level, BlockPos pos, String text) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof SignBlockEntity) {
            SignBlockEntity sign = (SignBlockEntity)blockEntity;
            Component[] messages = new Component[]{Component.literal((String)text), Component.empty(), Component.empty(), Component.empty()};
            Component[] filteredMessages = new Component[]{Component.empty(), Component.empty(), Component.empty(), Component.empty()};
            SignText signText = new SignText(messages, filteredMessages, DyeColor.BLACK, false);
            sign.setText(signText, true);
        }
    }
}

