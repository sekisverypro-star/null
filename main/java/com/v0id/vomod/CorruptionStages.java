/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 */
package com.v0id.vomod;

import com.v0id.vomod.NullWorldData;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public class CorruptionStages {
    private static final String NBT_WORLD_CORRUPTION_START = "NullMod_CorruptionStart";
    private static final String NBT_DAY_100_TRIGGERED = "NullMod_Day100Triggered";
    private static final String NBT_RITUAL_TRIGGERED = "NullMod_RitualTriggered";
    private static final String NBT_DAY_15_STRUCTURE_SPAWNED = "NullMod_Day15StructureSpawned";
    private static final String NBT_WORLD_BANNED = "NullMod_WorldBanned";
    private static final String NBT_MOD_DEACTIVATED = "NullMod_Deactivated";
    
    
    
    
    

    private static final String NBT_CURRENT_DAY = "NullMod_CurrentDay";
    private static final String NBT_SEEN_SUNRISE = "NullMod_SeenSunrise";
    private static final String NBT_LAST_TIME_OF_DAY = "NullMod_LastTimeOfDay";
    private static long WORLD_CORRUPTION_START = 0L;
    private static boolean DAY_100_TRIGGERED = false;
    private static boolean RITUAL_TRIGGERED = false;
    private static boolean DAY_15_STRUCTURE_SPAWNED = false;
    private static boolean WORLD_BANNED = false;
    private static boolean MOD_DEACTIVATED = false;
    private static int CURRENT_DAY = 0;
    private static boolean SEEN_SUNRISE = false;
    private static long LAST_TIME_OF_DAY = -1L;
    private static boolean WAS_SLEEPING = false;
    private static long SLEEP_START_TIME = -1L;
    private static long SLEEP_START_TIMEOFDAY = -1L;
    private static final java.util.Map<UUID, Integer> PLAYER_STAGES = new java.util.HashMap<>();
    private static final java.util.Set<UUID> ACHIEVEMENT_PLAYERS = new java.util.HashSet<>();
    public static final int STAGE_PRISTINE = 0;
    public static final int STAGE_IRON = 1;
    public static final int STAGE_DIAMONDS = 2;
    public static final int STAGE_NETHER = 3;
    public static final int STAGE_END = 4;
    public static final int STAGE_WITHER = 5;
    public static final int STAGE_ORIGIN = 6;

    public static int getStage(UUID playerId) {
        return PLAYER_STAGES.getOrDefault(playerId, 0);
    }

    public static void resetRuntimeState() {
        WORLD_CORRUPTION_START = 0L;
        DAY_100_TRIGGERED = false;
        RITUAL_TRIGGERED = false;
        DAY_15_STRUCTURE_SPAWNED = false;
        WORLD_BANNED = false;
        MOD_DEACTIVATED = false;
        CURRENT_DAY = 0;
        SEEN_SUNRISE = false;
        LAST_TIME_OF_DAY = -1L;
        WAS_SLEEPING = false;
        SLEEP_START_TIME = -1L;
        SLEEP_START_TIMEOFDAY = -1L;
        PLAYER_STAGES.clear();
        ACHIEVEMENT_PLAYERS.clear();
    }

    public static void setStage(ServerPlayer player, int stage) {
        PLAYER_STAGES.put(player.getUUID(), stage);
        NullWorldData.markDirty();
    }

    public static void onPlayerTick(Object player) {
    }

    public static void loadFromWorldNBT(CompoundTag nbt) {
        if (nbt.contains(NBT_WORLD_CORRUPTION_START)) {
            WORLD_CORRUPTION_START = nbt.getLong(NBT_WORLD_CORRUPTION_START);
        }
        DAY_100_TRIGGERED = nbt.getBoolean(NBT_DAY_100_TRIGGERED);
        RITUAL_TRIGGERED = nbt.getBoolean(NBT_RITUAL_TRIGGERED);
        DAY_15_STRUCTURE_SPAWNED = nbt.getBoolean(NBT_DAY_15_STRUCTURE_SPAWNED);
        WORLD_BANNED = nbt.getBoolean(NBT_WORLD_BANNED);
        MOD_DEACTIVATED = nbt.getBoolean(NBT_MOD_DEACTIVATED);
        CURRENT_DAY = nbt.getInt(NBT_CURRENT_DAY);
        SEEN_SUNRISE = nbt.getBoolean(NBT_SEEN_SUNRISE);
        LAST_TIME_OF_DAY = nbt.getLong(NBT_LAST_TIME_OF_DAY);

        CompoundTag stagesNbt = nbt.getCompound("PlayerStages");
        PLAYER_STAGES.clear();
        for (String key : stagesNbt.getAllKeys()) {
            try {
                PLAYER_STAGES.put(UUID.fromString(key), stagesNbt.getInt(key));
            } catch (Exception ignored) {
            }
        }

        CompoundTag achNbt = nbt.getCompound("Achievements");
        ACHIEVEMENT_PLAYERS.clear();
        for (String key : achNbt.getAllKeys()) {
            try {
                ACHIEVEMENT_PLAYERS.add(UUID.fromString(key));
            } catch (Exception ignored) {
            }
        }
    }

    public static void saveToWorldNBT(CompoundTag nbt) {
        nbt.putLong(NBT_WORLD_CORRUPTION_START, WORLD_CORRUPTION_START);
        nbt.putBoolean(NBT_DAY_100_TRIGGERED, DAY_100_TRIGGERED);
        nbt.putBoolean(NBT_RITUAL_TRIGGERED, RITUAL_TRIGGERED);
        nbt.putBoolean(NBT_DAY_15_STRUCTURE_SPAWNED, DAY_15_STRUCTURE_SPAWNED);
        nbt.putBoolean(NBT_WORLD_BANNED, WORLD_BANNED);
        nbt.putBoolean(NBT_MOD_DEACTIVATED, MOD_DEACTIVATED);
        nbt.putInt(NBT_CURRENT_DAY, CURRENT_DAY);
        nbt.putBoolean(NBT_SEEN_SUNRISE, SEEN_SUNRISE);
        nbt.putLong(NBT_LAST_TIME_OF_DAY, LAST_TIME_OF_DAY);

        CompoundTag stagesNbt = new CompoundTag();
        PLAYER_STAGES.forEach((uuid, stage) -> stagesNbt.putInt(uuid.toString(), stage));
        nbt.put("PlayerStages", stagesNbt);

        CompoundTag achNbt = new CompoundTag();
        ACHIEVEMENT_PLAYERS.forEach(uuid -> achNbt.putBoolean(uuid.toString(), true));
        nbt.put("Achievements", achNbt);
    }

    public static void checkSunrise(long timeOfDay) {
        CorruptionStages.checkSunrise(timeOfDay, false);
    }

    public static void checkSunrise(long timeOfDay, boolean isPlayerSleeping) {
        
        
        
        if (isPlayerSleeping && !WAS_SLEEPING) {
            WAS_SLEEPING = true;
            SLEEP_START_TIME = System.currentTimeMillis();
            SLEEP_START_TIMEOFDAY = timeOfDay;
        }
        if (!isPlayerSleeping && WAS_SLEEPING) {
            WAS_SLEEPING = false;
            SLEEP_START_TIME = -1L;
            SLEEP_START_TIMEOFDAY = -1L;
        }
        LAST_TIME_OF_DAY = timeOfDay;
    }

    public static void onPlayerWokeUp() {
        WAS_SLEEPING = false;
        SLEEP_START_TIME = -1L;
        SLEEP_START_TIMEOFDAY = -1L;
    }

    public static boolean isPlayerSleeping() {
        return WAS_SLEEPING;
    }

    public static long getSleepStartTime() {
        return SLEEP_START_TIME;
    }

    public static long getSleepStartTimeOfDay() {
        return SLEEP_START_TIMEOFDAY;
    }

    public static int getCurrentDay() {
        return CURRENT_DAY;
    }

    public static void updateDay(long gameTime) {
        if (WORLD_CORRUPTION_START == 0L) {
            WORLD_CORRUPTION_START = gameTime;
            NullWorldData.markDirty();
        }
        int calculatedDay = (int) ((gameTime - WORLD_CORRUPTION_START) / 24000L);
        if (calculatedDay != CURRENT_DAY) {
            int oldDay = CURRENT_DAY;
            CURRENT_DAY = calculatedDay;
            NullWorldData.markDirty();

            
            String msg = null;
            if (CURRENT_DAY == 5 && oldDay < 5)
                msg = "\u00a78The water... it feels heavy.";
            else if (CURRENT_DAY == 15 && oldDay < 15) {
                msg = "\u00a74The forest is weeping.";
                for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
                    NullLogic.trySpawnDay15Structure(player, player.serverLevel(), CURRENT_DAY);
                }
            }
            else if (CURRENT_DAY == 30 && oldDay < 30)
                msg = "\u00a75The void begins to consume the earth.";
            else if (CURRENT_DAY == 60 && oldDay < 60)
                msg = "\u00a77Color is a memory.";
            else if (CURRENT_DAY == 80 && oldDay < 80)
                msg = "\u00a70\u00a7kERROR\u00a7r \u00a70THE SUN IS GONE.";
            else if (CURRENT_DAY == 99 && oldDay < 99)
                msg = "\u00a74\u00a7lTHERE IS NO ESCAPE.";
            else if (CURRENT_DAY >= 50 && oldDay < 50) {
                
                for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
                    com.v0id.vomod.entity.NullBanEntity ban = new com.v0id.vomod.entity.NullBanEntity(
                        com.v0id.vomod.ModEntities.NULL_BAN.get(), player.serverLevel());
                    ban.setPos(player.getX(), player.getY(), player.getZ());
                    player.serverLevel().addFreshEntity(ban);
                }
            }

            if (msg != null) {
                for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
                    player.sendSystemMessage(Component.literal(msg));
                }
            }
        }
    }

    public static void setDay(int day, long currentTime) {
        WORLD_CORRUPTION_START = currentTime - ((long) day * 24000L);
        CURRENT_DAY = day;
        NullWorldData.markDirty();
    }

    public static long getLastTimeOfDay() {
        return LAST_TIME_OF_DAY;
    }

    public static void setLastTimeOfDay(long time) {
        LAST_TIME_OF_DAY = time;
    }

    public static boolean hasSeenSunrise() {
        return SEEN_SUNRISE;
    }

    public static void setSeenSunrise(boolean seen) {
        SEEN_SUNRISE = seen;
    }

    public static boolean shouldSpreadCorruption() {
        return CURRENT_DAY >= 2;
    }

    public static int getDisplayDay() {
        return Math.max(0, CURRENT_DAY);
    }

    public static int getEntitySpawnInterval() {
        if (CURRENT_DAY < 2)
            return Integer.MAX_VALUE; 
        
        int interval = 48000 - (CURRENT_DAY - 2) * 750;
        return Math.max(12000, interval);
    }

    public static float getEntitySpawnChance() {
        if (CURRENT_DAY < 2)
            return 0.0f; 
        
        float chance = 0.05f + (CURRENT_DAY - 2) * 0.01f;
        return Math.min(0.50f, chance);
    }

    public static int getCorruptionSpreadInterval() {
        int scale = Math.max(0, CURRENT_DAY - 1) / 2;
        int interval = 400 - scale * 10;
        return Math.max(100, interval);
    }

    public static void setWorldCorruptionStart(long time) {
        WORLD_CORRUPTION_START = time;
    }

    public static void setCorruptionDay(int day, long currentGameTime) {
        WORLD_CORRUPTION_START = currentGameTime - (long) day * 24000L;
    }

    public static void setCorruptionDayDirect(int day) {
        CURRENT_DAY = day;
    }

    public static long getWorldCorruptionStart() {
        return WORLD_CORRUPTION_START;
    }

    public static int getCorruptionDays(long gameTime) {
        if (WORLD_CORRUPTION_START == 0L) {
            return 0;
        }
        return (int) ((gameTime - WORLD_CORRUPTION_START) / 24000L);
    }

    public static boolean isDay100Triggered() {
        return DAY_100_TRIGGERED;
    }

    public static void triggerDay100() {
        DAY_100_TRIGGERED = true;
        NullWorldData.markDirty();
    }

    public static boolean isRitualTriggered() {
        return RITUAL_TRIGGERED;
    }

    public static void triggerRitual() {
        RITUAL_TRIGGERED = true;
        NullWorldData.markDirty();
    }

    public static void setRitualTriggered(boolean triggered) {
        RITUAL_TRIGGERED = triggered;
        NullWorldData.markDirty();
    }

    public static void resetRitual() {
        RITUAL_TRIGGERED = false;
    }

    public static boolean isDay15StructureSpawned() {
        return DAY_15_STRUCTURE_SPAWNED;
    }

    public static void setDay15StructureSpawned(boolean spawned) {
        DAY_15_STRUCTURE_SPAWNED = spawned;
        NullWorldData.markDirty();
    }

    public static boolean isWorldBanned() {
        return WORLD_BANNED;
    }

    public static void setWorldBanned(boolean banned) {
        WORLD_BANNED = banned;
        NullWorldData.markDirty();
    }

    public static boolean isModDeactivated() {
        return MOD_DEACTIVATED;
    }

    public static void setModDeactivated(boolean deactivated) {
        MOD_DEACTIVATED = deactivated;
        NullWorldData.markDirty();
    }

    public static String getStageName(int stage) {
        return "Pristine";
    }

    public static void setWorldBrokenStart(long time) {
    }

    public static void setBrokenStageStart(UUID playerId, long time) {
    }

    public static boolean isBrokenTimeoutActive(UUID playerId) {
        return false;
    }

    public static void saveToPlayerNBT(ServerPlayer player) {
    }

    public static void onAdvancement(ServerPlayer player, ResourceLocation advancementId) {
    }

    public static boolean hasAchievementGet(UUID playerId) {
        return ACHIEVEMENT_PLAYERS.contains(playerId);
    }

    public static void setAchievementGet(UUID playerId, boolean value) {
        if (value)
            ACHIEVEMENT_PLAYERS.add(playerId);
        else
            ACHIEVEMENT_PLAYERS.remove(playerId);
        NullWorldData.markDirty();
    }

    public static void loadFromNBT(UUID playerId, CompoundTag nbt) {
    }

    public static boolean shouldSpawnExtraEntity(UUID playerId) {
        return false;
    }

    public static float getSpawnMultiplier(UUID playerId) {
        return 0.5f;
    }
}
