/*
 * Decompiled with CFR 0.152.
 * 
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.fml.common.Mod
 *  net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
 *  net.neoforged.neoforge.common.NeoForge
 *  net.neoforged.neoforge.event.RegisterCommandsEvent
 *  net.neoforged.neoforge.event.tick.PlayerTickEvent$Post
 */
package com.v0id.vomod;

import com.mojang.brigadier.CommandDispatcher;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import com.v0id.vomod.CorruptionDimension;
import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.ModBlocks;
import com.v0id.vomod.ModCommands;
import com.v0id.vomod.ModEntities;
import com.v0id.vomod.ModItems;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullEventHandler;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.NullModConfig;
import com.v0id.vomod.NullWorldData;
import com.v0id.vomod.RitualBlockHandler;
import com.v0id.vomod.VoidDimension;
import com.v0id.vomod.VoidstoneMultitool;
import com.v0id.vomod.WorldCorruption;
import com.v0id.vomod.entity.NullBanEntity;
import com.v0id.vomod.entity.NullBlackEntity;
import com.v0id.vomod.entity.NullCopycatEntity;
import com.v0id.vomod.entity.NullHorrorEntity;
import com.v0id.vomod.entity.NullMimicCamouflageEntity;
import com.v0id.vomod.entity.NullMimicEntity;
import com.v0id.vomod.entity.NullOriginBoss;
import com.v0id.vomod.entity.NullOriginEntity;
import com.v0id.vomod.entity.NullPrintEntity;
import com.v0id.vomod.entity.NullPrintStalkEntity;
import com.v0id.vomod.entity.NullShadeEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import com.v0id.vomod.entity.NullWatchingEntity;
import com.v0id.vomod.entity.NullWitnessEntity;
import com.v0id.vomod.origin.OriginDimensionRegistration;
import com.v0id.vomod.worldgen.CorruptionChunkPopulator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@Mod(value = "nullmod")
public class VoidMod {
    public static final String MOD_ID = "nullmod";
    private static final Random RANDOM = new Random();
    private final Set<UUID> kickScheduled = new HashSet<UUID>();
    private final Map<UUID, Integer> kickTimers = new HashMap<UUID, Integer>();
    private final Map<UUID, Integer> dashCooldown = new HashMap<UUID, Integer>();

    public VoidMod(IEventBus modBus) {
        
        System.out.println("[NullMod] Initializing neural harvesting protocols...");
        
        NullModConfig.register(modBus);
        NullWorldData.register(modBus);
        ModEffects.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModItems.CREATIVE_TABS.register(modBus);
        ModBlocks.register(modBus);
        VoidDimension.register(modBus);
        OriginDimensionRegistration.register(modBus);
        CorruptionDimension.register(modBus);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            com.v0id.vomod.client.RetroColorHandler.register(modBus);
        }
        NullEventHandler.register(NeoForge.EVENT_BUS);
        NeoForge.EVENT_BUS.register(NullEventHandler.class);
        RitualBlockHandler.register(NeoForge.EVENT_BUS);
        modBus.addListener(this::commonSetup);
        modBus.addListener(this::registerAttributes);
        NeoForge.EVENT_BUS.addListener(this::registerCommands);
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
        NeoForge.EVENT_BUS.addListener((ChunkEvent.Load e) -> {
            LevelAccessor patt0$temp = e.getLevel();
            if (patt0$temp instanceof ServerLevel) {
                ServerLevel sl = (ServerLevel) patt0$temp;
                ChunkAccess patt1$temp = e.getChunk();
                if (patt1$temp instanceof LevelChunk) {
                    LevelChunk lc = (LevelChunk) patt1$temp;
                    if (sl.dimension().equals(CorruptionDimension.CORRUPTION_LEVEL)) {
                        CorruptionChunkPopulator.onChunkLoad(e);
                    }
                    WorldCorruption.onChunkLoad(sl, lc);
                }
            }
        });
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post e) -> {
            if (e.getServer() != null && !NullLogic.isModDeactivated()) {
                for (ServerLevel level : e.getServer().getAllLevels()) {
                    WorldCorruption.tickCorruption(level);

                    
                    if (level.dimension().equals(CorruptionDimension.CORRUPTION_LEVEL)
                            && level.getGameTime() % 600L == 0L
                            && RANDOM.nextFloat() < 0.20f) {
                        List<ServerPlayer> cPlayers = level.getPlayers(p -> true);
                        if (!cPlayers.isEmpty()) {
                            ServerPlayer cTarget = cPlayers.get(level.random.nextInt(cPlayers.size()));
                            double cAngle = RANDOM.nextDouble() * Math.PI * 2.0;
                            double cDist  = 10.0 + RANDOM.nextDouble() * 15.0; 
                            com.v0id.vomod.entity.NullCorruptWatcherEntity cw =
                                new com.v0id.vomod.entity.NullCorruptWatcherEntity(ModEntities.NULL_CORRUPT_WATCHER.get(), level);
                            cw.setPos(
                                cTarget.getX() + Math.cos(cAngle) * cDist,
                                cTarget.getY(),
                                cTarget.getZ() + Math.sin(cAngle) * cDist
                            );
                            level.addFreshEntity(cw);
                            System.out.println("[NullMod] CorruptWatcher spawned in Corruption for " + cTarget.getName().getString());
                        }
                    }
                    

                    if (NullLogic.isBanActive() && level.getGameTime() % 200L == 0L) {
                        boolean hasBanEntity = false;
                        for (Entity entity : level.getAllEntities()) {
                            if (!(entity instanceof NullBanEntity))
                                continue;
                            hasBanEntity = true;
                            break;
                        }
                        if (!hasBanEntity) {
                            NullBanEntity banEntity = new NullBanEntity(ModEntities.NULL_BAN.get(), (Level) level);
                            banEntity.setPos(0.0, -1000.0, 0.0);
                            banEntity.setInvulnerable(true);
                            level.addFreshEntity((Entity) banEntity);
                        }
                    }
                    
                    
                    
                    
                    
                    
                    int currentDay = CorruptionStages.getCurrentDay();
                    int spawnInterval = CorruptionStages.getEntitySpawnInterval();
                    if (currentDay >= 2 && level.getGameTime() % spawnInterval == 0L) {
                        float spawnChance = CorruptionStages.getEntitySpawnChance();
                        if (RANDOM.nextFloat() < spawnChance) {
                            
                            java.util.List<String> pool = new java.util.ArrayList<>();
                            
                            pool.add("shade");
                            
                            if (currentDay >= 4) {
                                pool.add("watcher");
                                pool.add("stalker");
                            }
                            
                            
                            if (currentDay >= 20) {
                                pool.add("mimic");
                            }

                            List<ServerPlayer> players = level.getPlayers(p -> true);
                            if (!players.isEmpty()) {
                                ServerPlayer target = players.get(level.random.nextInt(players.size()));
                                String toSpawn = pool.get(RANDOM.nextInt(pool.size()));
                                
                                double spawnAngle = RANDOM.nextDouble() * Math.PI * 2.0;
                                double spawnDist  = 25.0 + RANDOM.nextDouble() * 5.0;
                                BlockPos spawnPos = target.blockPosition().offset(
                                    (int)(Math.cos(spawnAngle) * spawnDist),
                                    0,
                                    (int)(Math.sin(spawnAngle) * spawnDist)
                                );
                                
                                while (level.isEmptyBlock(spawnPos) && spawnPos.getY() > level.getMinBuildHeight()) spawnPos = spawnPos.below();
                                while (!level.isEmptyBlock(spawnPos) && spawnPos.getY() < level.getMaxBuildHeight()) spawnPos = spawnPos.above();

                                NullLogic.triggerSpawnWarning(level, spawnPos, 100, toSpawn);
                                System.out.println("[NullMod] Day " + currentDay + " natural spawn: " + toSpawn + " for " + target.getName().getString());
                            }
                        }
                    }
                    

                    
                    
                    if (level.dimension() == net.minecraft.world.level.Level.OVERWORLD
                            && level.getGameTime() % 2400L == 0L  
                            && RANDOM.nextFloat() < 0.008f) {      
                        List<ServerPlayer> watchPlayers = level.getPlayers(p -> true);
                        if (!watchPlayers.isEmpty()) {
                            ServerPlayer watchTarget = watchPlayers.get(level.random.nextInt(watchPlayers.size()));
                            double angle = RANDOM.nextDouble() * Math.PI * 2.0;
                            double distance = 30.0 + RANDOM.nextDouble() * 10.0; 
                            BlockPos watchPos = watchTarget.blockPosition().offset(
                                (int)(Math.cos(angle) * distance),
                                0,
                                (int)(Math.sin(angle) * distance)
                            );
                            while (level.isEmptyBlock(watchPos) && watchPos.getY() > level.getMinBuildHeight()) watchPos = watchPos.below();
                            while (!level.isEmptyBlock(watchPos) && watchPos.getY() < level.getMaxBuildHeight()) watchPos = watchPos.above();

                            com.v0id.vomod.entity.NullWatchingEntity watching =
                                new com.v0id.vomod.entity.NullWatchingEntity(com.v0id.vomod.ModEntities.NULL_WATCHING.get(), level);
                            watching.setPos(watchPos.getX() + 0.5, watchPos.getY(), watchPos.getZ() + 0.5);
                            level.addFreshEntity(watching);
                            System.out.println("[NullMod] Watching silently appeared for " + watchTarget.getName().getString());
                        }
                    }
                    

                    
                    if (level.dimension() == net.minecraft.world.level.Level.OVERWORLD
                            && level.getGameTime() % 2400L == 0L  
                            && RANDOM.nextFloat() < 0.05f) {      
                        List<ServerPlayer> os245Players = level.getPlayers(p -> true);
                        if (!os245Players.isEmpty()) {
                            ServerPlayer target = os245Players.get(level.random.nextInt(os245Players.size()));
                            double angle = RANDOM.nextDouble() * Math.PI * 2.0;
                            double distance = 80.0 + RANDOM.nextDouble() * 20.0; 
                            BlockPos spawnPos = target.blockPosition().offset(
                                (int)(Math.cos(angle) * distance),
                                0,
                                (int)(Math.sin(angle) * distance)
                            );
                            while (level.isEmptyBlock(spawnPos) && spawnPos.getY() > level.getMinBuildHeight()) spawnPos = spawnPos.below();
                            while (!level.isEmptyBlock(spawnPos) && spawnPos.getY() < level.getMaxBuildHeight()) spawnPos = spawnPos.above();

                            com.v0id.vomod.entity.OS245WatchEntity os245 = new com.v0id.vomod.entity.OS245WatchEntity(com.v0id.vomod.ModEntities.OS245_WATCH.get(), level);
                            os245.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
                            level.addFreshEntity(os245);
                            System.out.println("[NullMod] OS245 spawned at " + distance + " blocks for " + target.getName().getString());
                        }
                    }
                    
                }
            }
        });
        if (FMLEnvironment.dist == Dist.CLIENT) {
            modBus.register(com.v0id.vomod.client.ModEntityRenderers.class);
        }
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.NULL_WATCHER.get(), NullWatcherEntity.createAttributes().build());
        event.put(ModEntities.NULL_STALKER.get(), NullStalkerEntity.createAttributes().build());
        event.put(ModEntities.NULL_SHADE.get(), NullShadeEntity.createAttributes().build());
        event.put(ModEntities.NULL_MIMIC.get(), NullMimicEntity.createAttributes().build());
        event.put(ModEntities.NULL_MIMIC_CAMOUFLAGE.get(), NullMimicCamouflageEntity.createAttributes().build());
        event.put(ModEntities.NULL_HORROR.get(), NullHorrorEntity.createAttributes().build());
        event.put(ModEntities.NULL_BLACK.get(), NullBlackEntity.createAttributes().build());
        event.put(ModEntities.NULL_PRINT.get(), NullPrintEntity.createAttributes().build());
        event.put(ModEntities.NULL_PRINT_STALK.get(), NullPrintStalkEntity.createAttributes().build());
        event.put(ModEntities.NULL_COPYCAT.get(), NullCopycatEntity.createAttributes().build());
        event.put(ModEntities.NULL_ORIGIN.get(), NullOriginEntity.createAttributes().build());
        event.put(ModEntities.NULL_WITNESS.get(), NullWitnessEntity.createAttributes().build());
        event.put(ModEntities.NULL_ORIGIN_BOSS.get(), NullOriginBoss.createAttributes().build());
        event.put(ModEntities.OS245_WATCH.get(), com.v0id.vomod.entity.OS245WatchEntity.createAttributes().build());
        event.put(ModEntities.OS245_INTERACT.get(), com.v0id.vomod.entity.OS245InteractEntity.createAttributes().build());
        event.put(ModEntities.NULL_WATCHING.get(), NullWatchingEntity.createAttributes().build());
        event.put(ModEntities.NULL_CORRUPT_WATCHER.get(), com.v0id.vomod.entity.NullCorruptWatcherEntity.createAttributes().build());
        event.put(ModEntities.ORIGIN_MINION_1.get(), com.v0id.vomod.entity.OriginMinion1Entity.createAttributes().build());
        event.put(ModEntities.ORIGIN_MINION_2.get(), com.v0id.vomod.entity.OriginMinion2Entity.createAttributes().build());
        event.put(ModEntities.ORIGIN_MINION_3.get(), com.v0id.vomod.entity.OriginMinion3Entity.createAttributes().build());
        event.put(ModEntities.ORIGIN_SHADE.get(), com.v0id.vomod.entity.OriginShadeEntity.createAttributes().build());
    }

    private void registerCommands(RegisterCommandsEvent event) {
        ModCommands.register((CommandDispatcher<CommandSourceStack>) event.getDispatcher());
    }

    private void spawnPrintStalk(ServerLevel level) {
        List players = level.getPlayers(p -> true);
        if (players.isEmpty()) {
            return;
        }
        ServerPlayer randomPlayer = (ServerPlayer) players.get(level.random.nextInt(players.size()));
        double angle = level.random.nextDouble() * Math.PI * 2.0;
        double distance = 8.0 + level.random.nextDouble() * 24.0;
        double x = randomPlayer.getX() + Math.cos(angle) * distance;
        double z = randomPlayer.getZ() + Math.sin(angle) * distance;
        double y = randomPlayer.getY();
        NullPrintStalkEntity stalk = new NullPrintStalkEntity(ModEntities.NULL_PRINT_STALK.get(), (Level) level);
        stalk.setPos(x + 0.5, randomPlayer.getY() + 10.0, z + 0.5);
        stalk.setCustomName((Component) Component.literal((String) "HA-- ..--- ..---"));
        stalk.setCustomNameVisible(true);
        level.addFreshEntity((Entity) stalk);
        
    }

    public void onPlayerTick(PlayerTickEvent.Post event) {
        if (NullLogic.isModDeactivated()) return;
        boolean isMovingForward;
        Player player = event.getEntity();
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer player2 = (ServerPlayer) player;
        if (player2.level().isClientSide) {
            return;
        }
        UUID id = player2.getUUID();
        int cooldown = this.dashCooldown.getOrDefault(id, 0);
        if (cooldown > 0) {
            this.dashCooldown.put(id, cooldown - 1);
        }
        boolean hasBlade = player2.getMainHandItem().getItem() instanceof FracturedBladeItem
                || player2.getOffhandItem().getItem() instanceof FracturedBladeItem;
        boolean hasPickaxe = player2.getMainHandItem().getItem() instanceof VoidstoneMultitool
                || player2.getOffhandItem().getItem() instanceof VoidstoneMultitool;
        boolean ctrlDown = player2.isCrouching();
        boolean isJumping = player2.getDeltaMovement().y > 0.1 || player2.onGround();
        boolean bl = isMovingForward = player2.zza > 0.0f;
        if ((hasBlade || hasPickaxe) && ctrlDown && isMovingForward && cooldown <= 0) {
            Vec3 look = player2.getLookAngle().normalize();
            player2.setDeltaMovement(look.x * 2.5, 0.5, look.z * 2.5);
            this.dashCooldown.put(id, 20);
        }
        if (player2.getY() < -500.0) {
            if (!player2.hasEffect(MobEffects.SLOW_FALLING)) {
                player2.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, Integer.MAX_VALUE, 0, false, false));
            }
            if (player2.level().getGameTime() % 100L == 0L && RANDOM.nextDouble() < 0.1) {
                player2.teleportTo(player2.getX(), 64.0, player2.getZ());
                player2.removeEffect(MobEffects.SLOW_FALLING);
                this.kickScheduled.remove(player2.getUUID());
                this.kickTimers.remove(player2.getUUID());
            }
            if (player2.getY() < -2000.0) {
                int timer;
                if (!this.kickScheduled.contains(player2.getUUID())) {
                    this.kickScheduled.add(player2.getUUID());
                    this.kickTimers.put(player2.getUUID(), 10);
                }
                if ((timer = this.kickTimers.getOrDefault(player2.getUUID(), 0).intValue()) > 0) {
                    this.kickTimers.put(player2.getUUID(), timer - 1);
                } else if (this.kickScheduled.contains(player2.getUUID())) {
                    player2.connection.disconnect((Component) Component.literal(
                            (String) "... .. -. -.-. . / .-- .... . -. / .-- . .-. . / -.-- --- ..- / - .... . / --- -. . / .. -. / -.-. --- -. - .-. --- .-.. / --- ..-. / - .... .. ... / .-- --- .-. .-.. -.. ..--.."));
                }
            } else {
                this.kickScheduled.remove(player2.getUUID());
                this.kickTimers.remove(player2.getUUID());
            }
        }

        
        NullLogic.processSpawnWarnings(player2, player2.serverLevel());
    }
}
