package com.v0id.vomod;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.v0id.vomod.entity.*;
import com.v0id.vomod.ModEffects;
import com.v0id.vomod.origin.OriginMusicScheduler;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class ModCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> builder = Commands.literal("nullmod")
            .requires(source -> source.hasPermission(2));

        
        builder.then(Commands.literal("trigger")
            .then(Commands.literal("blindspot").executes(ModCommands::triggerBlindspot))
            .then(Commands.literal("hijack_pause").executes(ModCommands::triggerHijackPause))
            .then(Commands.literal("help_popup").executes(ModCommands::triggerHelpPopup))
            .then(Commands.literal("memory_vision").executes(ModCommands::triggerMemoryVision))
            .then(Commands.literal("hello_world").executes(ModCommands::triggerHelloWorld))
            .then(Commands.literal("inventory_rot").executes(ctx -> { NullLogic.triggerInventoryRot(ctx.getSource().getPlayer()); return 1; }))
            .then(Commands.literal("false_sun").executes(ctx -> { NullLogic.triggerFalseSun(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            .then(Commands.literal("gravity_glitch").executes(ctx -> { NullLogic.triggerGravityGlitch(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            .then(Commands.literal("mob_mimicry").executes(ctx -> { NullLogic.triggerMobMimicry(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            .then(Commands.literal("chunk_shift").executes(ctx -> { NullLogic.triggerChunkShift(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            .then(Commands.literal("segmentation_fault").executes(ctx -> { NullLogic.removeRandomChunk(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            .then(Commands.literal("nature_error").executes(ctx -> { NullLogic.deleteRandomTree(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
            
            .then(Commands.literal("structure_boom").executes(ctx -> { NullLogic.triggerStructureBoom(ctx.getSource().getPlayer(), ctx.getSource().getLevel()); return 1; }))
        );

        
        builder.then(Commands.literal("spawn")
            .then(Commands.argument("entity", StringArgumentType.word())
                .suggests((ctx, b) -> {
                    b.suggest("watcher"); b.suggest("stalker"); b.suggest("shade");
                    b.suggest("mimic"); b.suggest("horror");
                    b.suggest("witness"); b.suggest("watching");
                    b.suggest("ban"); b.suggest("origin_boss");
                    return b.buildFuture();
                })
                .executes(ModCommands::executeSpawnEntity))
        );

        
        builder.then(Commands.literal("simulate_spawn")
            .then(Commands.argument("entity", StringArgumentType.word())
                .suggests((ctx, b) -> {
                    b.suggest("watcher"); b.suggest("stalker"); b.suggest("shade");
                    b.suggest("mimic"); b.suggest("horror");
                    b.suggest("witness"); b.suggest("watching");
                    b.suggest("ban"); b.suggest("origin_boss");
                    return b.buildFuture();
                })
                .executes(ModCommands::simulateSpawn)
            )
        );

        
        builder.then(Commands.literal("corruption")
            .then(Commands.literal("set")
                .then(Commands.argument("stage", IntegerArgumentType.integer(0, 6))
                    .executes(ctx -> ModCommands.executeSetCorruption(ctx, IntegerArgumentType.getInteger(ctx, "stage")))))
            .then(Commands.literal("spread").executes(ModCommands::executeForceSpread))
            .then(Commands.literal("clean").executes(ModCommands::executeCleanAcne))
        );

        
        builder.then(Commands.literal("day")
            .then(Commands.literal("set")
                .then(Commands.argument("day", IntegerArgumentType.integer(0, 100))
                    .executes(ModCommands::executeSetDay)))
            .then(Commands.literal("get").executes(ModCommands::executeCheckDay))
        );

        
        builder.then(Commands.literal("ban")
            .then(Commands.argument("target", EntityArgument.player())
                .executes(ModCommands::executeBanPlayer))
        );

        
        builder.then(Commands.literal("reset_boss").executes(ModCommands::executeResetBoss));

        dispatcher.register(builder);
    }

    private static int triggerBlindspot(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.NULL_BLINDSPOT, 100, 0, false, false));
            ctx.getSource().sendSuccess(() -> Component.literal("\u00a78The void closes in..."), true);
        }
        return 1;
    }

    private static int triggerHijackPause(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.NULL_BLINDSPOT, 12000, 2, false, false));
            ctx.getSource().sendSuccess(() -> Component.literal("The next pause menu will be hijacked."), true);
        }
        return 1;
    }

    private static int triggerHelpPopup(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.NULL_BLINDSPOT, 100, 3, false, false));
            ctx.getSource().sendSuccess(() -> Component.literal("The help popup will appear shortly."), true);
        }
        return 1;
    }

    private static int triggerMemoryVision(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.NULL_BLINDSPOT, 40, 1, false, false));
            ctx.getSource().sendSuccess(() -> Component.literal("Recalling..."), true);
        }
        return 1;
    }

    private static int triggerHelloWorld(CommandContext<CommandSourceStack> ctx) {
        ctx.getSource().getServer().getPlayerList().getPlayers().forEach(p -> {
            p.getPersistentData().putBoolean("NullMod_Day40Triggered", false);
        });
        CorruptionStages.setDay(40, ctx.getSource().getLevel().getDayTime());
        ctx.getSource().sendSuccess(() -> Component.literal("Triggered Day 40 Event."), true);
        return 1;
    }

    private static int executeCleanAcne(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            ServerLevel level = player.serverLevel();
            BlockPos pos = player.blockPosition();
            int radius = 64;
            int count = 0;
            for (BlockPos p : BlockPos.betweenClosed(pos.offset(-radius, -20, -radius), pos.offset(radius, 20, radius))) {
                if (level.getBlockState(p).is(ModBlocks.CORRUPT_BLOCK.get())) {
                    level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
                    count++;
                }
            }
            final int finalCount = count;
            ctx.getSource().sendSuccess(() -> Component.literal("Cleaned " + finalCount + " blocks of acne."), true);
        }
        return 1;
    }

    private static int executeSetCorruption(CommandContext<CommandSourceStack> ctx, int stage) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            CorruptionStages.setStage(player, stage);
            ctx.getSource().sendSuccess(() -> Component.literal("Set corruption stage to " + stage), true);
        }
        return 1;
    }

    private static int executeSetDay(CommandContext<CommandSourceStack> ctx) {
        int day = IntegerArgumentType.getInteger(ctx, "day");
        CorruptionStages.setDay(day, ctx.getSource().getLevel().getDayTime());
        ctx.getSource().sendSuccess(() -> Component.literal("Set day to " + day), true);
        return 1;
    }

    private static int executeCheckDay(CommandContext<CommandSourceStack> ctx) {
        int day = CorruptionStages.getCurrentDay();
        ctx.getSource().sendSuccess(() -> Component.literal("Current Day: " + day), false);
        return 1;
    }

    private static int executeBanPlayer(CommandContext<CommandSourceStack> ctx) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(ctx, "target");
        NullBanEntity ban = new NullBanEntity(ModEntities.NULL_BAN.get(), target.serverLevel());
        ban.setPos(target.getX(), target.getY() + 3, target.getZ());
        target.serverLevel().addFreshEntity(ban);
        ctx.getSource().sendSuccess(() -> Component.literal("Summoned BAN on " + target.getName().getString()), true);
        return 1;
    }

    private static int executeForceSpread(CommandContext<CommandSourceStack> ctx) {
        ServerPlayer player = ctx.getSource().getPlayer();
        if (player != null) {
            WorldCorruption.forceSpreadAroundPlayer(player, CorruptionStages.getStage(player.getUUID()));
            ctx.getSource().sendSuccess(() -> Component.literal("Corruption spread around you!"), true);
        }
        return 1;
    }

    private static int executeSpawnEntity(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayer();
        if (player != null) {
            String entityType = StringArgumentType.getString(context, "entity");
            double angle = player.serverLevel().random.nextDouble() * Math.PI * 2.0;
            double dist = 8.0 + player.serverLevel().random.nextDouble() * 4.0;
            double x = player.getX() + Math.cos(angle) * dist;
            double y = player.getY();
            double z = player.getZ() + Math.sin(angle) * dist;
            spawnEntity(entityType, x, y, z, player.serverLevel());
            source.sendSuccess(() -> Component.literal("Spawned " + entityType + " near you."), true);
        }
        return 1;
    }

    public static void spawnEntity(String type, double x, double y, double z, ServerLevel level) {
        switch (type.toLowerCase()) {
            case "watcher":
                NullWatcherEntity watcher = new NullWatcherEntity(ModEntities.NULL_WATCHER.get(), level);
                watcher.setPos(x, y, z);
                level.addFreshEntity(watcher);
                break;
            case "stalker":
                NullStalkerEntity stalker = new NullStalkerEntity(ModEntities.NULL_STALKER.get(), level);
                stalker.setPos(x, y, z);
                level.addFreshEntity(stalker);
                break;
            case "shade":
                NullShadeEntity shade = new NullShadeEntity(ModEntities.NULL_SHADE.get(), level);
                shade.setPos(x, y, z);
                level.addFreshEntity(shade);
                break;
            case "watching":
                NullWatchingEntity watching = new NullWatchingEntity(ModEntities.NULL_WATCHING.get(), level);
                watching.setPos(x, y, z);
                level.addFreshEntity(watching);
                break;
            case "mimic":
                
                NullMimicCamouflageEntity camMimic = new NullMimicCamouflageEntity(ModEntities.NULL_MIMIC_CAMOUFLAGE.get(), level);
                camMimic.setPos(x, y, z);
                level.addFreshEntity(camMimic);
                break;
            case "mimic_camouflage":
                NullMimicCamouflageEntity cam = new NullMimicCamouflageEntity(ModEntities.NULL_MIMIC_CAMOUFLAGE.get(), level);
                cam.setPos(x, y, z);
                level.addFreshEntity(cam);
                break;
            case "horror":
                NullHorrorEntity horror = new NullHorrorEntity(ModEntities.NULL_HORROR.get(), level);
                horror.setPos(x, y, z);
                level.addFreshEntity(horror);
                break;
            case "black":
                NullBlackEntity black = new NullBlackEntity(ModEntities.NULL_BLACK.get(), level);
                black.setPos(x, y, z);
                level.addFreshEntity(black);
                break;
            case "copycat":
                NullCopycatEntity copycat = new NullCopycatEntity(ModEntities.NULL_COPYCAT.get(), level);
                copycat.setPos(x, y, z);
                level.addFreshEntity(copycat);
                break;
            case "witness":
                NullWitnessEntity witness = new NullWitnessEntity(ModEntities.NULL_WITNESS.get(), level);
                witness.setPos(x, y, z);
                level.addFreshEntity(witness);
                break;
            case "ban":
                NullBanEntity ban = new NullBanEntity(ModEntities.NULL_BAN.get(), level);
                ban.setPos(x, y + 3, z);
                level.addFreshEntity(ban);
                break;
            case "origin_boss":
                NullOriginBoss boss = new NullOriginBoss(ModEntities.NULL_ORIGIN_BOSS.get(), level);
                boss.setPos(x, y, z);
                level.addFreshEntity(boss);
                break;
        }
    }

    private static int simulateSpawn(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayer();
        if (player != null) {
            String entityType = StringArgumentType.getString(context, "entity");
            ServerLevel level = player.serverLevel();
            
            
            net.minecraft.world.phys.Vec3 look = player.getLookAngle();
            BlockPos spawnPos = player.blockPosition().offset((int)(look.x * 10), 0, (int)(look.z * 10));
            
            
            NullLogic.triggerSpawnWarning(level, spawnPos, 100, entityType);
            
            if ("origin_boss".equals(entityType)) {
                OriginMusicScheduler.startPhase1Loop(level);
                NullLogic.setOriginBossfightActive(true);
            }
        }
        return 1;
    }

    private static int executeResetBoss(CommandContext<CommandSourceStack> ctx) {
        ServerLevel originLevel = ctx.getSource().getServer().getLevel(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY);
        
        
        CorruptionStages.setRitualTriggered(false);
        NullLogic.setOriginBossfightActive(false);
        NullLogic.setBanActive(false);
        NullLogic.setModDeactivated(false);
        NullWorldData.markDirty();

        
        for (ServerLevel level : ctx.getSource().getServer().getAllLevels()) {
            com.v0id.vomod.origin.OriginMusicScheduler.stopLoop(level);
        }

        
        for (ServerPlayer player : ctx.getSource().getServer().getPlayerList().getPlayers()) {
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_MUSIC.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_POEM_AUDIO.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_PHASE3_MONOLOGUE.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_THEME_PHASE2.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
            player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_MOCK.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
        }

        
        java.util.List<Entity> toDiscard = new java.util.ArrayList<>();
        for (ServerLevel level : ctx.getSource().getServer().getAllLevels()) {
            toDiscard.clear();
            for (Entity entity : level.getAllEntities()) {
                if (entity instanceof NullOriginBoss ||
                    entity instanceof NullBanEntity ||
                    entity instanceof com.v0id.vomod.entity.OriginMinion1Entity ||
                    entity instanceof com.v0id.vomod.entity.OriginMinion2Entity ||
                    entity instanceof com.v0id.vomod.entity.OriginMinion3Entity ||
                    entity instanceof com.v0id.vomod.entity.OriginShadeEntity ||
                    entity instanceof com.v0id.vomod.entity.NullOriginProjectile ||
                    entity instanceof com.v0id.vomod.entity.NullOriginShockwave ||
                    (level.dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY) && !(entity instanceof net.minecraft.world.entity.player.Player))) {
                    toDiscard.add(entity);
                }
            }
            for (Entity entity : toDiscard) {
                entity.discard();
            }
        }

        
        if (originLevel != null) {
            int radius = 50;
            int baseY = 150;
            int wallHeight = 30;
            
            for (int x = -radius - 10; x <= radius + 10; ++x) {
                for (int z = -radius - 10; z <= radius + 10; ++z) {
                    for (int y = baseY - 5; y <= baseY + wallHeight + 10; ++y) {
                        originLevel.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                    }
                }
            }
            
            for (int z = radius; z <= 160; ++z) {
                for (int x = -10; x <= 10; ++x) {
                    for (int y = baseY - 5; y <= baseY + 15; ++y) {
                        originLevel.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }

        ctx.getSource().sendSuccess(() -> Component.literal("\u00a7aOrigin bossfight reset successfully. Ritual re-enabled, arena deleted, boss/bans cleared."), true);
        return 1;
    }
}
