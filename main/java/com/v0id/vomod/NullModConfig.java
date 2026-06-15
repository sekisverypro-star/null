/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.neoforged.bus.api.IEventBus
 */
package com.v0id.vomod;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

public class NullModConfig {
    public static boolean ENABLE_LOUD_SOUNDS = true;
    public static boolean ENABLE_WORLD_DELETE = true;
    public static boolean ENABLE_POPUP = true;
    public static boolean ENABLE_FLASHING_OVERLAYS = false;
    public static boolean KICK_INSTEAD_OF_CRASH = true;
    public static boolean ENABLE_ORIGIN_ENDING_MSG = true;
    public static boolean ENABLE_ORIGIN_ENDING_PRINT = false;
    private static final String CONFIG_FILE = "config/nullmod.properties";
    private static boolean loaded = false;

    public static void register(IEventBus modBus) {
        modBus.addListener((FMLCommonSetupEvent event) -> {
            NullModConfig.load();
            BadMobsConfig.load();
        });
    }

    public static void load() {
        if (loaded) {
            return;
        }
        Properties props = new Properties();
        File configFile = new File(CONFIG_FILE);
        if (configFile.exists()) {
            try (FileInputStream fis = new FileInputStream(configFile);) {
                props.load(fis);
                ENABLE_LOUD_SOUNDS = Boolean.parseBoolean(props.getProperty("enableLoudSounds", "true"));
                ENABLE_WORLD_DELETE = Boolean.parseBoolean(props.getProperty("enableWorldDelete", "true"));
                ENABLE_POPUP = Boolean.parseBoolean(props.getProperty("enablePopup", "true"));
                ENABLE_FLASHING_OVERLAYS = Boolean.parseBoolean(props.getProperty("enableFlashingOverlays", "false"));
                KICK_INSTEAD_OF_CRASH = Boolean.parseBoolean(props.getProperty("kickInsteadOfCrash", "true"));
                ENABLE_ORIGIN_ENDING_MSG = Boolean.parseBoolean(props.getProperty("enableOriginEndingMsg", "true"));
                ENABLE_ORIGIN_ENDING_PRINT = Boolean
                        .parseBoolean(props.getProperty("enableOriginEndingPrint", "false"));
                System.out.println("[NullMod] Config loaded from config/nullmod.properties");
            } catch (IOException e) {
                System.out.println("[NullMod] Failed to load config: " + e.getMessage());
            }
        } else {
            NullModConfig.save();
            System.out.println("[NullMod] Config created at config/nullmod.properties");
        }
        loaded = true;
    }

    public static void save() {
        Properties props = new Properties();
        props.setProperty("enableLoudSounds", String.valueOf(ENABLE_LOUD_SOUNDS));
        props.setProperty("enableWorldDelete", String.valueOf(ENABLE_WORLD_DELETE));
        props.setProperty("enablePopup", String.valueOf(ENABLE_POPUP));
        props.setProperty("enableFlashingOverlays", String.valueOf(ENABLE_FLASHING_OVERLAYS));
        props.setProperty("kickInsteadOfCrash", String.valueOf(KICK_INSTEAD_OF_CRASH));
        props.setProperty("enableOriginEndingMsg", String.valueOf(ENABLE_ORIGIN_ENDING_MSG));
        props.setProperty("enableOriginEndingPrint", String.valueOf(ENABLE_ORIGIN_ENDING_PRINT));
        try {
            File configFile = new File(CONFIG_FILE);
            configFile.getParentFile().mkdirs();
            try (FileOutputStream fos = new FileOutputStream(configFile);) {
                props.store(fos,
                        "NullMod Configuration\n# ================================================================================\n# enableOriginEndingMsg - Console messages when Origin is defeated.\n# enableOriginEndingPrint - PRINTS to your printer! WARNING: Enabled by_default!\n# ================================================================================");
            }
        } catch (IOException e) {
            System.out.println("[NullMod] Failed to save config: " + e.getMessage());
        }
    }

    public static void reload() {
        loaded = false;
        NullModConfig.load();
    }

    public static boolean shouldRunDay25() {
        return ENABLE_WORLD_DELETE;
    }

    public static boolean shouldRunDay20Popup() {
        return ENABLE_POPUP;
    }
}
