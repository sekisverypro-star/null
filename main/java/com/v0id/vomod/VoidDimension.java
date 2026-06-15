/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.dimension.DimensionType
 *  net.minecraft.world.level.portal.DimensionTransition
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.bus.api.IEventBus
 */
package com.v0id.vomod;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;

public class VoidDimension {
    public static final ResourceKey<DimensionType> VOID_DIM_TYPE = ResourceKey.create((ResourceKey)Registries.DIMENSION_TYPE, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"void"));
    public static final ResourceKey<Level> VOID_LEVEL = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"void"));
    public static final ResourceKey<Level> ORIGIN_BOSS_LEVEL = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"origin_boss"));

    public static void register(IEventBus bus) {
    }

    public static ServerLevel getVoidLevel(ServerPlayer player) {
        if (player == null || player.getServer() == null) {
            return null;
        }
        return player.getServer().getLevel(VOID_LEVEL);
    }

    public static ServerLevel getOriginBossLevel(MinecraftServer server) {
        if (server == null) {
            System.out.println("[VoidDimension] getOriginBossLevel called but server is null");
            return null;
        }
        System.out.println("[VoidDimension] getOriginBossLevel: returning level for " + String.valueOf(ORIGIN_BOSS_LEVEL));
        return server.getLevel(ORIGIN_BOSS_LEVEL);
    }

    public static void teleportToOriginBoss(ServerPlayer player) {
        MinecraftServer server = player.getServer();
        if (server == null) {
            return;
        }
        ServerLevel targetLevel = server.getLevel(ORIGIN_BOSS_LEVEL);
        if (targetLevel == null) {
            return;
        }
        player.changeDimension(new DimensionTransition(targetLevel, new Vec3(0.5, 10.0, 0.5), Vec3.ZERO, player.getYRot(), player.getXRot(), DimensionTransition.DO_NOTHING));
    }

    public static void teleportToVoid(ServerPlayer player) {
        MinecraftServer server = player.getServer();
        if (server == null) return;
        ServerLevel targetLevel = server.getLevel(VOID_LEVEL);
        if (targetLevel == null) return;
        player.changeDimension(new DimensionTransition(targetLevel, new Vec3(0.5, -600.0, 0.5), Vec3.ZERO, player.getYRot(), player.getXRot(), DimensionTransition.DO_NOTHING));
    }
}

