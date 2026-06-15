/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.dimension.DimensionType
 *  net.minecraft.world.level.portal.DimensionTransition
 *  net.neoforged.bus.api.IEventBus
 */
package com.v0id.vomod;

import com.v0id.vomod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.DimensionTransition;
import net.neoforged.bus.api.IEventBus;

public class CorruptionDimension {
    public static final ResourceKey<Level> CORRUPTION_LEVEL = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"corruption"));
    public static final ResourceKey<DimensionType> CORRUPTION_DIM_TYPE = ResourceKey.create((ResourceKey)Registries.DIMENSION_TYPE, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"corruption"));

    public static void register(IEventBus bus) {
    }

    public static ServerLevel getCorruptionLevel(ServerPlayer player) {
        if (player == null || player.getServer() == null) {
            return null;
        }
        return player.getServer().getLevel(CORRUPTION_LEVEL);
    }

    public static ServerLevel getCorruptionLevel(MinecraftServer server) {
        if (server == null) {
            return null;
        }
        return server.getLevel(CORRUPTION_LEVEL);
    }

    public static void teleportToCorruption(ServerPlayer player) {
        ServerLevel sl;
        MinecraftServer server = player.getServer();
        if (server == null) {
            return;
        }
        ServerLevel targetLevel = server.getLevel(CORRUPTION_LEVEL);
        if (targetLevel == null) {
            player.displayClientMessage((Component)Component.literal((String)"\u00a74The void consumes all... but fails to manifest."), true);
            return;
        }
        player.changeDimension(new DimensionTransition(targetLevel, (Entity)player, DimensionTransition.DO_NOTHING));
        
        player.teleportTo(0.5, 1.0, 0.5);
        
        targetLevel.setDayTime(18000L);
        targetLevel.getWorldBorder().setCenter(0.5, 0.5);
        targetLevel.getWorldBorder().setSize(29999984.0); 
        
        
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.BLINDNESS, -1, 0, false, false));
    }

    public static void teleportFromCorruption(ServerPlayer player) {
        MinecraftServer server = player.getServer();
        if (server == null) return;
        
        ServerLevel overworld = server.getLevel(Level.OVERWORLD);
        if (overworld == null) return;
        
        
        player.removeEffect(net.minecraft.world.effect.MobEffects.BLINDNESS);
        
        
        BlockPos spawnPos = overworld.getSharedSpawnPos();
        player.changeDimension(new DimensionTransition(overworld, (Entity)player, DimensionTransition.DO_NOTHING));
        player.teleportTo(spawnPos.getX() + 0.5, spawnPos.getY() + 1.0, spawnPos.getZ() + 0.5);
        
        
    }
}

