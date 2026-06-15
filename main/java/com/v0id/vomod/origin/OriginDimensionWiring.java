/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.neoforged.bus.api.IEventBus
 */
package com.v0id.vomod.origin;

import com.v0id.vomod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;

public class OriginDimensionWiring {
    public static final ResourceKey<Level> ORIGIN_LEVEL = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"origin"));
    public static final ResourceKey<Level> CORRUPTION_LEVEL = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"corruption"));

    public static void register(IEventBus bus) {
    }

    public static void ensureOriginPlane(ServerLevel level) {
        if (level == null) {
            return;
        }
        level.getWorldBorder().setCenter(0.5, 0.5);
        level.getWorldBorder().setSize(500.0);
        for (int x = -250; x <= 250; ++x) {
            for (int z = -250; z <= 250; ++z) {
                if (x != -250 && x != 250 && z != -250 && z != 250) continue;
                for (int y = 1; y <= 30; ++y) {
                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.BARRIER.defaultBlockState());
                }
            }
        }
    }

    public static void ensureCorruptionPlane(ServerLevel level) {
        int y;
        int z;
        int x;
        if (level == null) {
            return;
        }
        level.getWorldBorder().setCenter(0.5, 0.5);
        level.getWorldBorder().setSize(1000.0);
        for (x = -500; x <= 500; ++x) {
            for (z = -500; z <= 500; ++z) {
                for (y = 1; y <= 5; ++y) {
                    if (!level.getBlockState(new BlockPos(x, y, z)).isAir()) continue;
                    level.setBlockAndUpdate(new BlockPos(x, y, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                }
            }
        }
        for (x = -500; x <= 500; ++x) {
            for (z = -500; z <= 500; ++z) {
                if (x != -500 && x != 500 && z != -500 && z != 500) continue;
                for (y = 1; y <= 60; ++y) {
                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.BARRIER.defaultBlockState());
                }
            }
        }
        System.out.println("[NullMod] Corruption dimension walls created");
    }

    public static ServerLevel getOriginLevel(MinecraftServer server) {
        if (server == null) {
            return null;
        }
        return server.getLevel(ORIGIN_LEVEL);
    }

    public static ServerLevel getCorruptionLevel(MinecraftServer server) {
        if (server == null) {
            return null;
        }
        return server.getLevel(CORRUPTION_LEVEL);
    }
}

