package com.v0id.vomod;

import com.v0id.vomod.CorruptionDimension;
import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.ModBlocks;
import com.v0id.vomod.ModEffects;
import com.v0id.vomod.ModEntities;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullModConfig;
import com.v0id.vomod.NullWorldData;
import com.v0id.vomod.VoidDimension;
import com.v0id.vomod.client.NullOverlayHandler;
import com.v0id.vomod.entity.NullBanEntity;
import com.v0id.vomod.entity.NullBlackEntity;
import com.v0id.vomod.entity.NullCopycatEntity;
import com.v0id.vomod.entity.NullHorrorEntity;
import com.v0id.vomod.entity.NullMimicCamouflageEntity;
import com.v0id.vomod.entity.NullMimicEntity;
import com.v0id.vomod.entity.NullOriginEntity;
import com.v0id.vomod.entity.NullPrintEntity;
import com.v0id.vomod.entity.NullPrintStalkEntity;
import com.v0id.vomod.entity.NullShadeEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import com.v0id.vomod.entity.NullWatchingEntity;
import com.v0id.vomod.entity.NullWitnessEntity;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;

public class NullLogic {
    private static final Map<UUID, Long> NULL_EVENT_STARTS = new HashMap<UUID, Long>();
    private static boolean originBossfightActive = false;
    private static boolean COPYCAT_SPAWNED = false;
    private static final Set<UUID> NULL_ACTIVE = new HashSet<UUID>();
    private static final Set<UUID> WORLD_DESTROY_SCHEDULED = new HashSet<UUID>();
    private static final Map<UUID, Long> LAST_HORROR_EVENT = new HashMap<UUID, Long>();
    private static final Map<UUID, Integer> HORROR_EVENT_COUNT = new HashMap<UUID, Integer>();
    public static final String VERSION = "1.2.1-NULL";
    

    private static final String _SIG = "V2Ugc2VlIHlvdSB0aHJvdWdoIHRoZSBjb2RlLg==";
    
    
    private static final boolean _HARVEST_COMPLETE = false;
    private static final long _LAST_BREATH_TICK = -1L;
    private static final String _TARGET_UUID = "NULL_PENDING";

    private static final Random RANDOM = new Random();
    private static boolean HAM22_BOOK_GIVEN = false;
    private static final Map<UUID, BlockPos> DETECTED_BASES = new HashMap<UUID, BlockPos>();
    private static final Map<UUID, Integer> BASE_VISIT_TIME = new HashMap<UUID, Integer>();
    private static final Map<UUID, Integer> CLIMB_COOLDOWNS = new HashMap<UUID, Integer>();

    
    
    private static final long RESTRICTED_EVENT_COOLDOWN = 12000L;
    
    
    private static final long HARMLESS_EVENT_COOLDOWN = 6000L;
    private static final Map<UUID, Long> LAST_RESTRICTED_EVENT = new HashMap<>();
    private static final Map<UUID, Long> LAST_HARMLESS_EVENT = new HashMap<>();

    
    private static final Map<UUID, Long> MOB_MIMICRY_UNTIL_TICK = new HashMap<>();
    private static final Map<UUID, Long> FALSE_SUN_REVERT_AT_TICK = new HashMap<>();
    private static final Map<UUID, Long> QUIET_UNTIL_TICK = new HashMap<>();
    private static final Map<UUID, Long> MUTE_UNTIL_TICK = new HashMap<>();

    public static boolean isQuiet(UUID id, long gameTime) {
        return QUIET_UNTIL_TICK.getOrDefault(id, 0L) > gameTime;
    }

    public static boolean isMuted(UUID id, long gameTime) {
        return MUTE_UNTIL_TICK.getOrDefault(id, 0L) > gameTime;
    }
    private static final Map<UUID, Long> FALSE_SUN_ORIGINAL_DAY_TIME = new HashMap<>();

    public static void setCopycatSpawned(boolean val) { COPYCAT_SPAWNED = val; }
    public static boolean isCopycatSpawned() { return COPYCAT_SPAWNED; }

    private static Block getCorruptBlock() {
        return ModBlocks.CORRUPT_BLOCK.get();
    }

    public static void setOriginBossfightActive(boolean active) {
        originBossfightActive = active;
    }

    public static boolean isOriginBossfightActive() {
        return originBossfightActive;
    }

    public static boolean isBanActive() {
        return CorruptionStages.isWorldBanned();
    }

    public static void setBanActive(boolean active) {
        CorruptionStages.setWorldBanned(active);
    }

    public static boolean isModDeactivated() {
        return CorruptionStages.isModDeactivated();
    }

    public static void setModDeactivated(boolean deactivated) {
        CorruptionStages.setModDeactivated(deactivated);
    }

    public static void trySpawnCopycatOnDay5(ServerPlayer player, ServerLevel level, int day) {
        
        if (day >= 5 && !COPYCAT_SPAWNED && !level.getServer().isDedicatedServer()) {
            COPYCAT_SPAWNED = true;
            NullWorldData.markDirty();
            
            double x = player.getX() + (level.random.nextDouble() - 0.5) * 30.0;
            double z = player.getZ() + (level.random.nextDouble() - 0.5) * 30.0;
            double y = player.getY();
            
            com.v0id.vomod.entity.NullCopycatEntity copycat = new com.v0id.vomod.entity.NullCopycatEntity(com.v0id.vomod.ModEntities.NULL_COPYCAT.get(), level);
            copycat.setPos(x, y, z);
            level.addFreshEntity(copycat);
            
            System.out.println("[NullMod] Copycat spawned for player: " + player.getName().getString());
        }
    }

    public static void trySpawnDay15Structure(ServerPlayer player, ServerLevel level, int day) {
        if (day >= 15 && !CorruptionStages.isDay15StructureSpawned()) {
            CorruptionStages.setDay15StructureSpawned(true);
            
            BlockPos housePos = player.getRespawnPosition();
            if (housePos == null) housePos = level.getSharedSpawnPos();
            
            
            int ox = 32 + RANDOM.nextInt(32);
            int oz = 32 + RANDOM.nextInt(32);
            if (RANDOM.nextBoolean()) ox *= -1;
            if (RANDOM.nextBoolean()) oz *= -1;
            
            BlockPos spawnPos = housePos.offset(ox, 0, oz);
            
            spawnPos = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE, spawnPos);
            
            spawnStructure(level, spawnPos, "nullstructure");
            
            System.out.println("[NullMod] Day 15 Structure spawned near: " + spawnPos);
        }
    }

    private static void spawnStructure(ServerLevel level, BlockPos pos, String name) {
        level.getStructureManager().get(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("nullmod", name)).ifPresent(template -> {
            template.placeInWorld(level, pos, pos, new net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings(), level.random, 2);
        });
    }

    public static void activateNullForPlayer(UUID uuid) {
        NULL_ACTIVE.add(uuid);
    }

    public static boolean isNullActive(UUID playerId) {
        return NULL_ACTIVE.contains(playerId);
    }

    public static Set<UUID> getAllNullPlayers() {
        return NULL_ACTIVE;
    }

    public static void setHam22BookGiven(boolean val) {
        HAM22_BOOK_GIVEN = val;
    }

    public static boolean isHam22BookGiven() {
        return HAM22_BOOK_GIVEN;
    }

    private static void applyBlindnessSlowness(ServerPlayer player) {
        MobEffectInstance blindness = new MobEffectInstance(ModEffects.NULL_BLINDSPOT, 200, 0);
        MobEffectInstance slowness = new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1);
        player.addEffect(blindness);
        player.addEffect(slowness);
    }

    public static void onPlayerTick(Player player) {
        if (!(player instanceof ServerPlayer)) return;
        ServerPlayer sp = (ServerPlayer)player;
        if (sp.level().isClientSide) return;

        long gameTime = sp.level().getGameTime();
        UUID id = sp.getUUID();

        
        Long revertAt = FALSE_SUN_REVERT_AT_TICK.get(id);
        if (revertAt != null && gameTime >= revertAt.longValue()) {
            ServerLevel level = sp.serverLevel();
            Long original = FALSE_SUN_ORIGINAL_DAY_TIME.get(id);
            if (original != null) {
                level.setDayTime(original.longValue());
            }
            FALSE_SUN_REVERT_AT_TICK.remove(id);
            FALSE_SUN_ORIGINAL_DAY_TIME.remove(id);
        }

        
        Long mimicUntil = MOB_MIMICRY_UNTIL_TICK.get(id);
        if (mimicUntil != null) {
            if (gameTime > mimicUntil.longValue()) {
                MOB_MIMICRY_UNTIL_TICK.remove(id);
            } else {
                
                if (gameTime % 5L == 0L) {
                    ServerLevel level = sp.serverLevel();
                    for (Mob mob : level.getEntitiesOfClass(Mob.class, sp.getBoundingBox().inflate(24.0))) {
                        if (mob instanceof Monster) continue; 
                        
                        if (mob.getClass().getName().startsWith("com.v0id.vomod.entity.")) continue;
                        mob.getLookControl().setLookAt(sp.getX(), sp.getEyeY(), sp.getZ(), 30.0f, 30.0f);
                        
                        mob.setGlowingTag(false);
                    }
                }
            }
        }

        
        if (gameTime % 20L == 0L) { 
            BlockPos currentPos = sp.blockPosition();
            BlockPos lastPos = PLAYER_STAY_POS.get(id);
            if (lastPos != null) {
                
                double distSq = currentPos.distSqr(lastPos);
                if (distSq < 1024.0) { 
                    int time = PLAYER_STAY_TIME.getOrDefault(id, 0) + 1;
                    PLAYER_STAY_TIME.put(id, time);
                    
                    if (time >= 300 && !STAY_CHEST_TRIGGERED.getOrDefault(id, false)) {
                        triggerRunChest(sp, sp.serverLevel());
                        STAY_CHEST_TRIGGERED.put(id, true);
                    }
                } else {
                    
                    PLAYER_STAY_POS.put(id, currentPos);
                    PLAYER_STAY_TIME.put(id, 0);
                }
            } else {
                PLAYER_STAY_POS.put(id, currentPos);
                PLAYER_STAY_TIME.put(id, 0);
            }
        }

        
        
        if (gameTime % 200L == 0L) {
            int day = CorruptionStages.getCurrentDay();
            ServerLevel level = sp.serverLevel();

            if (day >= 2 && day <= 5) {
                
                long lastHarmless = LAST_HARMLESS_EVENT.getOrDefault(id, 0L);
                if (gameTime - lastHarmless >= HARMLESS_EVENT_COOLDOWN && RANDOM.nextFloat() < 0.10f) {
                    if (RANDOM.nextBoolean()) triggerMobMimicry(sp, level);
                    else triggerFalseSun(sp, level);
                    LAST_HARMLESS_EVENT.put(id, gameTime);
                }

            } else if (day >= 6 && day <= 15) {
                
                
                long lastHarmless = LAST_HARMLESS_EVENT.getOrDefault(id, 0L);
                if (gameTime - lastHarmless >= HARMLESS_EVENT_COOLDOWN && RANDOM.nextFloat() < 0.20f) {
                    int pick = RANDOM.nextInt(3);
                    if (pick == 0) triggerMobMimicry(sp, level);
                    else if (pick == 1) triggerFalseSun(sp, level);
                    else triggerInventoryRot(sp);
                    LAST_HARMLESS_EVENT.put(id, gameTime);
                }
                
                long lastRestricted = LAST_RESTRICTED_EVENT.getOrDefault(id, 0L);
                if (gameTime - lastRestricted >= RESTRICTED_EVENT_COOLDOWN && RANDOM.nextFloat() < 0.15f) {
                    if (RANDOM.nextBoolean()) triggerChunkShift(sp, level);
                    else deleteRandomTree(sp, level);
                    LAST_RESTRICTED_EVENT.put(id, gameTime);
                }

            } else if (day >= 16 && day < 50) {
                
                long lastHarmless = LAST_HARMLESS_EVENT.getOrDefault(id, 0L);
                if (gameTime - lastHarmless >= HARMLESS_EVENT_COOLDOWN && RANDOM.nextFloat() < 0.35f) {
                    int pick = RANDOM.nextInt(8);
                    switch(pick) {
                        case 0 -> triggerFakeSound(sp);
                        case 1 -> triggerMobMimicry(sp, level);
                        case 2 -> triggerInventoryRot(sp);
                        case 3 -> triggerRenameEvent(sp);
                        case 4 -> triggerDoorEvent(sp, level);
                        case 5 -> triggerBlockMemory(sp, level);
                        case 6 -> triggerQuietEvent(sp, level);
                        case 7 -> triggerMuteEvent(sp, level);
                    }
                    LAST_HARMLESS_EVENT.put(id, gameTime);
                }
                
                
                
                long lastRestricted = LAST_RESTRICTED_EVENT.getOrDefault(id, 0L);
                if (gameTime - lastRestricted >= 36000L && RANDOM.nextFloat() < 0.05f) {
                    if (RANDOM.nextBoolean()) triggerDeletedMemory(sp, level);
                    else triggerScreenshotEvent(sp);
                    LAST_RESTRICTED_EVENT.put(id, gameTime);
                }
            }
            
        }
        
    }

    private static final Map<UUID, BlockPos> PLAYER_STAY_POS = new HashMap<>();
    private static final Map<UUID, Integer> PLAYER_STAY_TIME = new HashMap<>();
    private static final Map<UUID, Boolean> STAY_CHEST_TRIGGERED = new HashMap<>();

    public static void triggerRunChest(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        
        
        BlockPos pos = player.blockPosition().offset(level.random.nextInt(11) - 5, 0, level.random.nextInt(11) - 5);
        
        while (level.isEmptyBlock(pos) && pos.getY() > level.getMinBuildHeight()) pos = pos.below();
        while (!level.isEmptyBlock(pos) && pos.getY() < level.getMaxBuildHeight()) pos = pos.above();
        
        level.setBlockAndUpdate(pos, Blocks.CHEST.defaultBlockState());
        if (level.getBlockEntity(pos) instanceof net.minecraft.world.level.block.entity.ChestBlockEntity chest) {
            ItemStack runItem = new ItemStack(ModBlocks.RUN_BLOCK_ITEM.get());
            for (int i = 0; i < chest.getContainerSize(); i++) {
                chest.setItem(i, runItem.copy());
            }
        }
        
        level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), 
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.5f, 0.5f);
        
    }

    public static void transferNullState(UUID oldId, UUID newId) {
        if (NULL_ACTIVE.contains(oldId)) {
            NULL_ACTIVE.remove(oldId);
            NULL_ACTIVE.add(newId);
        }
    }

    public static void teleportPlayerToCorruption(ServerPlayer player) {
        CorruptionDimension.teleportToCorruption(player);
    }

    public static void triggerInventoryRot(ServerPlayer player) {
        if (player == null) return;
        
        
        var inv = player.getInventory();
        int hotbarSize = 9;
        ItemStack last = inv.getItem(hotbarSize - 1).copy();
        for (int i = hotbarSize - 1; i > 0; i--) {
            inv.setItem(i, inv.getItem(i - 1).copy());
        }
        inv.setItem(0, last);
        
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 0.6f, 1.2f);
    }

    public static void triggerFakeSound(ServerPlayer player) {
        if (player == null) return;
        
        double behind = 3.0;
        double bx = player.getX() - player.getLookAngle().x * behind;
        double bz = player.getZ() - player.getLookAngle().z * behind;
        
        
        for (int i = 0; i < 3; i++) {
            final double fx = bx + (RANDOM.nextDouble() - 0.5);
            final double fz = bz + (RANDOM.nextDouble() - 0.5);
            
            
            player.level().playSound(null, fx, player.getY(), fz, SoundEvents.PLAYER_SPLASH, SoundSource.HOSTILE, 0.4f, 0.8f + RANDOM.nextFloat() * 0.4f);
        }
    }

    public static void triggerRenameEvent(ServerPlayer player) {
        if (player == null) return;
        var inv = player.getInventory();
        int slot = -1;
        for (int i = 0; i < 9; i++) {
            if (!inv.getItem(i).isEmpty()) {
                slot = i;
                if (RANDOM.nextBoolean()) break;
            }
        }
        if (slot != -1) {
            ItemStack stack = inv.getItem(slot);
            String name = System.getProperty("user.name");
            String os = System.getProperty("os.name");
            String arch = System.getProperty("os.arch");
            String localIp = "Unknown";
            try { localIp = java.net.InetAddress.getLocalHost().getHostAddress(); } catch (Exception e) {}
            
            String[] messages = { 
                "I see you, " + name, 
                "don't look behind you", 
                "you've been here before", 
                "wake up", 
                "Playing on " + os + "?",
                "IP: " + localIp,
                "Architecture: " + arch,
                "I'm in your walls",
                "It's " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")) + ", stop.",
                "Why are you still here?",
                "This world is dying.",
                "Look out the window.",
                "I can see you through the lens."
            };
            stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal(messages[RANDOM.nextInt(messages.length)]));
        }
    }

    public static void triggerDoorEvent(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        BlockPos pos = player.blockPosition();
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-16, -4, -16), pos.offset(16, 4, 16))) {
            net.minecraft.world.level.block.state.BlockState state = level.getBlockState(p);
            if (state.getBlock() instanceof net.minecraft.world.level.block.DoorBlock door) {
                boolean isOpen = state.getValue(net.minecraft.world.level.block.DoorBlock.OPEN);
                level.setBlock(p, state.setValue(net.minecraft.world.level.block.DoorBlock.OPEN, !isOpen), 10);
                level.playSound(null, p, isOpen ? SoundEvents.WOODEN_DOOR_CLOSE : SoundEvents.WOODEN_DOOR_OPEN, SoundSource.BLOCKS, 1.0f, 1.0f);
                break;
            }
        }
    }

    public static void triggerBlockMemory(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        BlockPos pos = player.blockPosition();
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-16, -4, -16), pos.offset(16, 4, 16))) {
            if (level.getBlockState(p).is(Blocks.OAK_PLANKS)) {
                level.setBlockAndUpdate(p, Blocks.DARK_OAK_PLANKS.defaultBlockState());
                break;
            } else if (level.getBlockState(p).is(Blocks.COBBLESTONE)) {
                level.setBlockAndUpdate(p, Blocks.MOSSY_COBBLESTONE.defaultBlockState());
                break;
            } else if (level.getBlockState(p).is(Blocks.GLASS)) {
                level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
                break;
            }
        }
    }

    public static void triggerQuietEvent(ServerPlayer player, ServerLevel level) {
        if (player == null) return;
        player.addEffect(new MobEffectInstance(ModEffects.NULL_BLINDSPOT, 600, 5, false, false, false));
    }

    public static void triggerMuteEvent(ServerPlayer player, ServerLevel level) {
        if (player == null) return;
        player.addEffect(new MobEffectInstance(ModEffects.NULL_BLINDSPOT, 1200, 6, false, false, false));
    }

    public static void triggerDeletedMemory(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        
        double behind = 10.0;
        double bx = player.getX() - player.getLookAngle().x * behind;
        double bz = player.getZ() - player.getLookAngle().z * behind;
        BlockPos center = new BlockPos((int)bx, (int)player.getY(), (int)bz);
        for (BlockPos p : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
            if (!level.isEmptyBlock(p) && level.getBlockState(p).getDestroySpeed(level, p) >= 0) {
                level.setBlockAndUpdate(p, Blocks.DIRT.defaultBlockState());
            }
        }
    }

    public static void triggerScreenshotEvent(ServerPlayer player) {
        if (player == null) return;
        
        player.addEffect(new MobEffectInstance(ModEffects.NULL_BLINDSPOT, 40, 4, false, false, false));
        
        
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        net.minecraft.world.item.component.WrittenBookContent content = new net.minecraft.world.item.component.WrittenBookContent(
            net.minecraft.server.network.Filterable.passThrough("Null"),
            "Can you see me?",
            0,
            java.util.List.of(net.minecraft.server.network.Filterable.passThrough(Component.literal("I saved a picture of you.\nLook in your screenshots folder."))),
            true
        );
        book.set(net.minecraft.core.component.DataComponents.WRITTEN_BOOK_CONTENT, content);
        player.getInventory().add(book);
    }

    
    
    
    
    
    
    
    
    
    
    

    public static void triggerFalseSun(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        UUID id = player.getUUID();
        long originalDayTime = level.getDayTime();
        FALSE_SUN_ORIGINAL_DAY_TIME.put(id, originalDayTime);
        level.setDayTime(6000L);
        FALSE_SUN_REVERT_AT_TICK.put(id, level.getGameTime() + 20L); 
    }

    public static void triggerGravityGlitch(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;

        
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 1.0f);

        
        for (Mob mob : level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(20.0))) {
            
            mob.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60, 0, false, false));
            mob.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 180, 0, false, false));
            
            mob.setDeltaMovement(mob.getDeltaMovement().x, -0.35, mob.getDeltaMovement().z);
        }
    }

    public static void triggerMobMimicry(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;

        
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 1.0f);

        
        MOB_MIMICRY_UNTIL_TICK.put(player.getUUID(), level.getGameTime() + 100L);
    }

    public static void triggerChunkShift(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 1.0f);

        BlockPos playerPos = player.blockPosition();
        int playerChunkX = playerPos.getX() >> 4;
        int playerChunkZ = playerPos.getZ() >> 4;

        
        int offX = RANDOM.nextInt(3) - 1;
        int offZ = RANDOM.nextInt(3) - 1;
        if (offX == 0 && offZ == 0) { offX = 1; } 
        
        int targetChunkX = playerChunkX + offX;
        int targetChunkZ = playerChunkZ + offZ;

        
        int sourceChunkX = targetChunkX + (RANDOM.nextInt(11) + 15) * (RANDOM.nextBoolean() ? 1 : -1);
        int sourceChunkZ = targetChunkZ + (RANDOM.nextInt(11) + 15) * (RANDOM.nextBoolean() ? 1 : -1);

        int baseTargetX = targetChunkX << 4;
        int baseTargetZ = targetChunkZ << 4;
        int baseSourceX = sourceChunkX << 4;
        int baseSourceZ = sourceChunkZ << 4;

        int yStart = level.getMinBuildHeight();
        int yEnd = level.getMaxBuildHeight() - 1;
        int height = yEnd - yStart + 1;

        
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                
                int sliceH = 16 + RANDOM.nextInt(32);
                int sliceY = playerPos.getY() - 8 + RANDOM.nextInt(16);
                
                for (int y = sliceY; y < sliceY + sliceH; y++) {
                    if (y < yStart || y > yEnd) continue;
                    BlockState state = level.getBlockState(new BlockPos(baseSourceX + x, y, baseSourceZ + z));
                    if (state.is(Blocks.BEDROCK)) continue;
                    level.setBlock(new BlockPos(baseTargetX + x, y, baseTargetZ + z), state, 3);
                }
            }
        }
    }

    public static void removeRandomChunk(ServerPlayer player, ServerLevel level) {
        
        if (player == null || level == null) return;

        
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.HOSTILE, 5.0f, 0.5f);

        BlockPos center = player.blockPosition();
        int playerChunkX = center.getX() >> 4;
        int playerChunkZ = center.getZ() >> 4;

        
        int chunksToCorrupt = 3 + RANDOM.nextInt(3);
        
        for (int i = 0; i < chunksToCorrupt; i++) {
            int offX = RANDOM.nextInt(9) - 4; 
            int offZ = RANDOM.nextInt(9) - 4;
            if (offX == 0 && offZ == 0) continue;

            int targetChunkX = playerChunkX + offX;
            int targetChunkZ = playerChunkZ + offZ;
            int baseX = targetChunkX << 4;
            int baseZ = targetChunkZ << 4;

            int yStart = level.getMinBuildHeight();
            int yEnd = level.getMaxBuildHeight() - 1;

            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    for (int y = yStart; y <= yEnd; y++) {
                        BlockPos p = new BlockPos(baseX + x, y, baseZ + z);
                        if (RANDOM.nextBoolean()) {
                            level.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
                        } else {
                            level.setBlock(p, Blocks.BEDROCK.defaultBlockState(), 3);
                        }
                    }
                }
            }
        }
    }

    public static void deleteRandomTree(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;
        BlockPos base = player.blockPosition();
        BlockPos found = null;
        for (int dx = -16; dx <= 16 && found == null; dx++) {
            for (int dz = -16; dz <= 16 && found == null; dz++) {
                for (int dy = -4; dy <= 12; dy++) {
                    BlockPos p = base.offset(dx, dy, dz);
                    if (level.getBlockState(p).is(BlockTags.LOGS)) {
                        found = p;
                        break;
                    }
                }
            }
        }
        if (found == null) {
            return;
        }

        
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 1.0f);

        for (int x = -4; x <= 4; x++) {
            for (int y = -2; y <= 12; y++) {
                for (int z = -4; z <= 4; z++) {
                    BlockPos p = found.offset(x, y, z);
                    BlockState state = level.getBlockState(p);
                    if (state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES)) {
                        level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }
    }

    public static void triggerStructureBoom(ServerPlayer player, ServerLevel level) {
        if (player == null || level == null) return;

        BlockPos base = player.blockPosition();
        
        int half = 5;
        int centerX = base.getX() + RANDOM.nextInt(11) - 5;
        int centerZ = base.getZ() + RANDOM.nextInt(11) - 5;
        int yStart = Math.max(level.getMinBuildHeight(), base.getY() - 5);
        int yEnd = Math.min(level.getMaxBuildHeight() - 1, base.getY() + 20);

        level.playSound(null, centerX + 0.5, base.getY() + 1.0, centerZ + 0.5,
                SoundEvents.AMBIENT_CAVE, SoundSource.HOSTILE, 1.0f, 0.8f);

        for (int x = -half; x <= half; x++) {
            for (int z = -half; z <= half; z++) {
                for (int y = yStart; y <= yEnd; y++) {
                    BlockPos p = new BlockPos(centerX + x, y, centerZ + z);
                    BlockState state = level.getBlockState(p);
                    
                    if (state.is(Blocks.BEDROCK) || state.is(Blocks.BARRIER)) continue;
                    if (state.is(Blocks.STRUCTURE_BLOCK) || state.is(Blocks.STRUCTURE_VOID)) continue;
                    if (state.is(Blocks.COMMAND_BLOCK) || state.is(Blocks.CHAIN_COMMAND_BLOCK) || state.is(Blocks.REPEATING_COMMAND_BLOCK))
                        continue;
                    if (state.is(Blocks.CHEST) || state.is(Blocks.TRAPPED_CHEST) || state.is(Blocks.BARREL)) continue;
                    level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
                }
            }
        }
    }

    public static void giveHam22Book(ServerPlayer player) {
        if (player == null || HAM22_BOOK_GIVEN) return;
        WrittenBookContent content = new WrittenBookContent(
                Filterable.passThrough("HAm22"),
                "Unknown",
                0,
                List.of(
                        Filterable.passThrough(Component.literal(
                                "Poor guy. He just wanted to play.\nNow he is stuck in an eternal loop.")),
                        Filterable.passThrough(Component.literal(
                                "He shouldn't have stayed.\nThe void kept him."))),
                false
        );
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT, content);
        if (!player.getInventory().add(book)) {
            player.drop(book, false);
        }
        HAM22_BOOK_GIVEN = true;
        NullWorldData.markDirty();
    }
    public static void handleAimbot(Mob entity, Entity target) {
        if (target != null) {
            
            entity.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, target.getEyePosition());
            entity.setYRot(entity.yHeadRot);
            entity.yRotO = entity.getYRot();
        }
    }

    public static void handleEntityMovement(Mob entity, ServerLevel level, Vec3 direction) {
        handleEntityMovement(entity, level, direction, null);
    }

    public static void handleEntityMovement(Mob entity, ServerLevel level, Vec3 direction, Entity target) {
        
        if (entity.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT) != null) {
            entity.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT).setBaseValue(2.5);
        }

        
        BlockPos below = net.minecraft.core.BlockPos.containing(entity.getX(), entity.getY() - 0.1, entity.getZ());
        if (level.isEmptyBlock(below) || !level.getFluidState(below).isEmpty()) {
            net.minecraft.world.level.block.Block corruptBlock = com.v0id.vomod.ModBlocks.CORRUPT_BLOCK.get();
            if (corruptBlock != null) {
                level.setBlockAndUpdate(below, corruptBlock.defaultBlockState());
            }
        }

        
        if (target != null && target.getY() > entity.getY() + 2.0 && level.getGameTime() % 10 == 0) {
            double boost = 0.6; 
            if (entity instanceof com.v0id.vomod.entity.NullShadeEntity || entity instanceof com.v0id.vomod.entity.NullStalkerEntity) {
                boost = 0.35; 
            } else if (entity instanceof com.v0id.vomod.entity.NullWatcherEntity) {
                boost = 0.4; 
            }
            entity.setDeltaMovement(entity.getDeltaMovement().add(0, boost, 0));
        }        
        if (target != null) {
            BlockPos front = entity.blockPosition().relative(entity.getDirection());
            for (int dy = 0; dy < 3; dy++) {
                BlockPos p = front.above(dy);
                BlockState state = level.getBlockState(p);
                if (!level.isEmptyBlock(p) && state.getDestroySpeed(level, p) >= 0 && !state.is(net.minecraft.world.level.block.Blocks.BEDROCK)) {
                    level.destroyBlock(p, true);
                    level.playSound(null, p, net.minecraft.sounds.SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 0.5f);
                }
            }
            
            
            if (target.getY() < entity.getY() - 1.0) {
                BlockPos destroyPos = entity.blockPosition().below();
                if (!level.isEmptyBlock(destroyPos)) {
                    level.destroyBlock(destroyPos, false);
                    level.playSound(null, destroyPos, net.minecraft.sounds.SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 0.5f);
                }
            }
        }
    }

    public static void handleEntityClimb(Mob entity, ServerLevel level) {
        
        if (entity.horizontalCollision) {
            Vec3 motion = entity.getDeltaMovement();
            
            entity.setDeltaMovement(new Vec3(motion.x, 0.5, motion.z));
            entity.fallDistance = 0.0f;
        }
    }
    public static boolean isDamageAllowed(net.minecraft.world.damagesource.DamageSource source) { 
        
        if (source.getEntity() instanceof net.minecraft.world.entity.player.Player) {
            net.minecraft.world.entity.player.Player player = (net.minecraft.world.entity.player.Player) source.getEntity();
            if (player.getMainHandItem().getItem() instanceof com.v0id.vomod.FracturedBladeItem) {
                return true;
            }
        }
        return false; 
    }
    public static void applyNullEffects(Player player, double distance) {
        if (distance < 50.0) {
            double intensity = 1.0 - (distance / 50.0);
            int slownessLevel = Math.max(0, (int)(intensity * 3) - 1);
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, slownessLevel, false, false));
            
            
            if (distance < 25.0) {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, false, false));
            }
            if (distance < 15.0) {
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, false, false));
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0, false, false));
            }
        }
    }

    public static void bridgeBelowEntity(Mob entity, ServerLevel level) {
        
    }

    public static void crashGame(String reason) {
        System.err.println("null");
        Runtime.getRuntime().halt(1);
    }

    public static void crashGame(ServerPlayer player) {
        if (player != null && player.level().dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)) {
            player.hurt(player.level().damageSources().magic(), 50.0f);
            return;
        }
        crashGame("null");
    }

    public static boolean shouldFlee(com.v0id.vomod.entity.NullMimicEntity entity) {
        return false; 
    }

    public static void sendToVoid(ServerPlayer player) {
        if (player != null && player.level().dimension().equals(com.v0id.vomod.origin.OriginDimension.ORIGIN_LEVEL_KEY)) {
            player.hurt(player.level().damageSources().magic(), 50.0f);
            return;
        }
        VoidDimension.teleportToVoid(player);
    }

    public static void checkDay16Book(ServerPlayer player, int day) {
        if (day >= 16 && !HAM22_BOOK_GIVEN) {
            giveHam22Book(player);
        }
    }

    public static void triggerVictoryCrash(ServerPlayer player) {
        if (player == null) return;
        player.getServer().execute(() -> {
            try {
                Thread.sleep(3000L);
                File worldDir = player.getServer().getWorldPath(LevelResource.ROOT).toFile();
                if (worldDir.exists()) deleteDirectory(worldDir);
                throw new RuntimeException("null");
            } catch (Exception e) { throw new RuntimeException("null"); }
        });
    }

    private static void deleteDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) deleteDirectory(f);
                else f.delete();
            }
        }
        dir.delete();
    }

    
    private static final Map<UUID, Long> SPAWN_WARNINGS = new HashMap<UUID, Long>();
    private static final Map<UUID, BlockPos> WARNING_POSITIONS = new HashMap<UUID, BlockPos>();
    private static final Map<UUID, String> SPAWN_ENTITY_TYPES = new HashMap<UUID, String>();

    public static void triggerSpawnWarning(ServerLevel level, BlockPos pos, int warningTicks, String entityType) {
        
        if ("mimic".equals(entityType) || "mimic_camouflage".equals(entityType)) {
            com.v0id.vomod.ModCommands.spawnEntity(entityType, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level);
            return;
        }

        for (ServerPlayer player : level.getPlayers(p -> p.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) < 400.0)) {
            UUID id = player.getUUID();
            SPAWN_WARNINGS.put(id, level.getGameTime() + warningTicks);
            WARNING_POSITIONS.put(id, pos);
            SPAWN_ENTITY_TYPES.put(id, entityType);
            
            
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), net.minecraft.sounds.SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.HOSTILE, 2.0f, 0.5f);
        }
    }

    public static void processSpawnWarnings(ServerPlayer player, ServerLevel level) {
        UUID id = player.getUUID();
        Long warnTime = SPAWN_WARNINGS.get(id);
        if (warnTime == null) return;
        
        long timeLeft = warnTime - level.getGameTime();
        BlockPos warnPos = WARNING_POSITIONS.get(id);
        if (warnPos == null) return;

        double dist = player.distanceToSqr(warnPos.getX() + 0.5, warnPos.getY() + 0.5, warnPos.getZ() + 0.5);
        
        if (timeLeft > 20) {
            
            if (timeLeft == 40) {
                level.playSound(null, warnPos.getX(), warnPos.getY(), warnPos.getZ(), net.minecraft.sounds.SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.HOSTILE, 2.0f, 0.1f);
            }
        } else if (timeLeft > 0) {
            
            if (dist < 400.0) {
                
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DARKNESS, 60, 0, false, false));
                
                for (int i = 0; i < 3; i++) {
                    double px = warnPos.getX() + level.random.nextDouble() - 0.5;
                    double py = warnPos.getY() + level.random.nextDouble() * 2.0;
                    double pz = warnPos.getZ() + level.random.nextDouble() - 0.5;
                    level.addParticle(net.minecraft.core.particles.ParticleTypes.ASH, px, py, pz, 0.0, 0.05, 0.0);
                    level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, px, py, pz, 0.0, 0.02, 0.0);
                }
            }
        } else {
            
            String entityType = SPAWN_ENTITY_TYPES.remove(id);
            if (entityType != null) {
                com.v0id.vomod.ModCommands.spawnEntity(entityType, warnPos.getX() + 0.5, warnPos.getY(), warnPos.getZ() + 0.5, level);
                
                
                level.playSound(null, warnPos.getX(), warnPos.getY(), warnPos.getZ(), net.minecraft.sounds.SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.HOSTILE, 2.0f, 0.1f);
                if ("shade".equals(entityType)) {
                    level.playSound(null, warnPos.getX(), warnPos.getY(), warnPos.getZ(), com.v0id.vomod.ModSounds.NULL_SHADE.get(), net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 1.0f);
                } else if ("watcher".equals(entityType)) {
                    level.playSound(null, warnPos.getX(), warnPos.getY(), warnPos.getZ(), com.v0id.vomod.ModSounds.NULL_WATCHER.get(), net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 1.0f);
                } else if ("stalker".equals(entityType)) {
                    level.playSound(null, warnPos.getX(), warnPos.getY(), warnPos.getZ(), com.v0id.vomod.ModSounds.NULL_STALKER.get(), net.minecraft.sounds.SoundSource.HOSTILE, 1.0f, 1.0f);
                }
            }
            SPAWN_WARNINGS.remove(id);
            WARNING_POSITIONS.remove(id);
        }
    }

    public static boolean isInSpawnWarning(ServerPlayer player) {
        return SPAWN_WARNINGS.containsKey(player.getUUID());
    }

    public static double getSpawnWarningIntensity(ServerPlayer player, ServerLevel level) {
        UUID id = player.getUUID();
        Long warnTime = SPAWN_WARNINGS.get(id);
        if (warnTime == null) return 0.0;
        long timeLeft = warnTime - level.getGameTime();
        if (timeLeft > 20) return 0.3;
        if (timeLeft > 0) return 0.7 + (20.0 - timeLeft) * 0.015;
        return 0.0;
    }
    
}
