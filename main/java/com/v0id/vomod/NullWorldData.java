package com.v0id.vomod;

import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.NullLogic;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Properties;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

public class NullWorldData {
    private static boolean loaded = false;
    private static long lastSaveTime = 0L;
    private static final long AUTO_SAVE_INTERVAL_MS = 30000L;
    private static Path worldSavePath = null;

    public static void register(IEventBus modBus) {
        NeoForge.EVENT_BUS.addListener((ServerStartedEvent event) -> NullWorldData.onServerStarted(event));
        NeoForge.EVENT_BUS.addListener((ServerStoppingEvent event) -> NullWorldData.onServerStopping(event));
    }

    public static void onServerStarted(ServerStartedEvent event) {
        MinecraftServer server = event.getServer();
        worldSavePath = server.getWorldPath(LevelResource.ROOT).resolve("nullmod_data.dat");
        loaded = false;
        CorruptionStages.resetRuntimeState();
        File dataFile = worldSavePath.toFile();
        if (dataFile.exists()) {
            Properties props = new Properties();
            try (FileInputStream fis = new FileInputStream(dataFile);){
                props.load(fis);
                int currentDay = Integer.parseInt(props.getProperty("currentDay", "0"));
                long corruptionStart = Long.parseLong(props.getProperty("corruptionStart", "0"));
                boolean day100 = Boolean.parseBoolean(props.getProperty("day100Triggered", "false"));
                boolean ritual = Boolean.parseBoolean(props.getProperty("ritualTriggered", "false"));
                long lastTime = Long.parseLong(props.getProperty("lastTimeOfDay", "-1"));
                boolean sunrise = Boolean.parseBoolean(props.getProperty("seenSunrise", "false"));
                boolean originActive = Boolean.parseBoolean(props.getProperty("originBossActive", "false"));
                boolean banActive = Boolean.parseBoolean(props.getProperty("banActive", "false"));
                CorruptionStages.setCorruptionDayDirect(currentDay);
                CorruptionStages.setWorldCorruptionStart(corruptionStart);
                if (day100) {
                    CorruptionStages.triggerDay100();
                }
                if (ritual) {
                    CorruptionStages.triggerRitual();
                }
                CorruptionStages.setLastTimeOfDay(lastTime);
                CorruptionStages.setSeenSunrise(sunrise);
                NullLogic.setOriginBossfightActive(false); 
                NullLogic.setBanActive(banActive);
                NullLogic.setCopycatSpawned(Boolean.parseBoolean(props.getProperty("copycatSpawned", "false")));
                NullLogic.setHam22BookGiven(Boolean.parseBoolean(props.getProperty("ham22BookGiven", "false")));
                String nullPlayers = props.getProperty("nullActivePlayers", "");
                if (!nullPlayers.isEmpty()) {
                    for (String uuidStr : nullPlayers.split(",")) {
                        try {
                            UUID uuid = UUID.fromString(uuidStr.trim());
                            NullLogic.activateNullForPlayer(uuid);
                        }
                        catch (Exception exception) {
                            
                        }
                    }
                }
            }
            catch (IOException e) {
                System.out.println("[NullMod] Failed to load world data: " + e.getMessage());
            }
        }
        loaded = true;
        lastSaveTime = System.currentTimeMillis();
    }

    public static void onServerStopping(ServerStoppingEvent event) {
        NullWorldData.saveWorldData(true);
        loaded = false;
        worldSavePath = null;
    }

    public static void onServerTick() {
        long now = System.currentTimeMillis();
        if (loaded && now - lastSaveTime >= 30000L) {
            NullWorldData.saveWorldData(false);
            lastSaveTime = now;
        }
    }

    private static void saveWorldData(boolean isShutdown) {
        if (worldSavePath == null) {
            return;
        }
        Properties props = new Properties();
        props.setProperty("currentDay", String.valueOf(CorruptionStages.getCurrentDay()));
        props.setProperty("corruptionStart", String.valueOf(CorruptionStages.getWorldCorruptionStart()));
        props.setProperty("day100Triggered", String.valueOf(CorruptionStages.isDay100Triggered()));
        props.setProperty("ritualTriggered", String.valueOf(CorruptionStages.isRitualTriggered()));
        props.setProperty("lastTimeOfDay", String.valueOf(CorruptionStages.getLastTimeOfDay()));
        props.setProperty("seenSunrise", String.valueOf(CorruptionStages.hasSeenSunrise()));
        props.setProperty("originBossActive", String.valueOf(NullLogic.isOriginBossfightActive()));
        props.setProperty("banActive", String.valueOf(NullLogic.isBanActive()));
        props.setProperty("copycatSpawned", String.valueOf(NullLogic.isCopycatSpawned()));
        props.setProperty("ham22BookGiven", String.valueOf(NullLogic.isHam22BookGiven()));
        StringBuilder nullPlayers = new StringBuilder();
        for (UUID uuid : NullLogic.getAllNullPlayers()) {
            if (nullPlayers.length() > 0) {
                nullPlayers.append(",");
            }
            nullPlayers.append(uuid.toString());
        }
        props.setProperty("nullActivePlayers", nullPlayers.toString());
        try {
            File dataFile = worldSavePath.toFile();
            dataFile.getParentFile().mkdirs();
            try (FileOutputStream fos = new FileOutputStream(dataFile);){
                props.store(fos, "NullMod World Data");
            }
        }
        catch (IOException e) {
            System.out.println("[NullMod] Failed to save world data: " + e.getMessage());
        }
    }

    public static void markDirty() {
        NullWorldData.saveWorldData(false);
    }
}
