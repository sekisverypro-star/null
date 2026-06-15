package com.v0id.vomod;

import java.io.*;
import java.util.*;

/**
 * BadMobsConfig — badmobs.toml
 * ============================================================
 * Located at: config/badmobs.toml
 *
 * Set any mob to "enabled = false" to prevent it from naturally
 * spawning in the world. No coding knowledge required.
 * Changes take effect after restarting the world/server.
 * ============================================================
 */
public class BadMobsConfig {

    private static final String CONFIG_PATH = "config/badmobs.toml";
    private static final Map<String, Boolean> MOB_ENABLED = new LinkedHashMap<>();
    private static boolean loaded = false;

    
    
    
    private static void populateDefaults() {
        
        section("HOSTILE MOBS");
        mob("minecraft:zombie",            true);
        mob("minecraft:husk",              true);
        mob("minecraft:drowned",           true);
        mob("minecraft:zombie_villager",   true);
        mob("minecraft:skeleton",          true);
        mob("minecraft:stray",             true);
        mob("minecraft:wither_skeleton",   true);
        mob("minecraft:creeper",           true);
        mob("minecraft:spider",            true);
        mob("minecraft:cave_spider",       true);
        mob("minecraft:enderman",          true);
        mob("minecraft:endermite",         true);
        mob("minecraft:silverfish",        true);
        mob("minecraft:blaze",             true);
        mob("minecraft:ghast",             true);
        mob("minecraft:slime",             true);
        mob("minecraft:magma_cube",        true);
        mob("minecraft:witch",             true);
        mob("minecraft:phantom",           true);
        mob("minecraft:pillager",          true);
        mob("minecraft:vindicator",        true);
        mob("minecraft:evoker",            true);
        mob("minecraft:ravager",           true);
        mob("minecraft:vex",               true);
        mob("minecraft:guardian",          true);
        mob("minecraft:elder_guardian",    true);
        mob("minecraft:shulker",           true);
        mob("minecraft:warden",            true);
        mob("minecraft:breeze",            true);
        mob("minecraft:bogged",            true);
        mob("minecraft:creaking",          true);

        
        section("NEUTRAL MOBS");
        mob("minecraft:wolf",              true);
        mob("minecraft:bee",               true);
        mob("minecraft:dolphin",           true);
        mob("minecraft:panda",             true);
        mob("minecraft:polar_bear",        true);
        mob("minecraft:piglin",            true);
        mob("minecraft:piglin_brute",      true);
        mob("minecraft:hoglin",            true);
        mob("minecraft:zoglin",            true);
        mob("minecraft:zombie_piglin",     true);
        mob("minecraft:llama",             true);
        mob("minecraft:trader_llama",      true);

        
        section("PASSIVE MOBS");
        mob("minecraft:pig",               true);
        mob("minecraft:cow",               true);
        mob("minecraft:mooshroom",         true);
        mob("minecraft:sheep",             true);
        mob("minecraft:chicken",           true);
        mob("minecraft:rabbit",            true);
        mob("minecraft:fox",               true);
        mob("minecraft:bat",               true);
        mob("minecraft:cat",               true);
        mob("minecraft:ocelot",            true);
        mob("minecraft:parrot",            true);
        mob("minecraft:horse",             true);
        mob("minecraft:donkey",            true);
        mob("minecraft:mule",              true);
        mob("minecraft:turtle",            true);
        mob("minecraft:squid",             true);
        mob("minecraft:glow_squid",        true);
        mob("minecraft:cod",               true);
        mob("minecraft:salmon",            true);
        mob("minecraft:tropical_fish",     true);
        mob("minecraft:pufferfish",        true);
        mob("minecraft:axolotl",           true);
        mob("minecraft:frog",              true);
        mob("minecraft:tadpole",           true);
        mob("minecraft:strider",           true);
        mob("minecraft:sniffer",           true);
        mob("minecraft:armadillo",         true);
        mob("minecraft:villager",          true);
        mob("minecraft:wandering_trader",  true);

        
        section("UTILITY / CONSTRUCTS");
        mob("minecraft:iron_golem",        true);
        mob("minecraft:snow_golem",        true);

        
        section("NULLMOD ENTITIES — disable at your own risk");
        mob("nullmod:null_shade",          true);
        mob("nullmod:null_watcher",        true);
        mob("nullmod:null_stalker",        true);
        mob("nullmod:null_print",          true);
        mob("nullmod:null_print_stalk",    true);
        mob("nullmod:null_mimic",          true);
        mob("nullmod:null_mimic_camouflage", true);
        mob("nullmod:null_watching",       true);
        mob("nullmod:null_copycat",        true);
    }

    
    private static void section(String name) {
        
        MOB_ENABLED.put("__section__" + name, true);
    }

    private static void mob(String id, boolean enabled) {
        MOB_ENABLED.put(id, enabled);
    }

    
    
    

    public static boolean isMobEnabled(String resourceLocation) {
        if (!loaded) load();
        return MOB_ENABLED.getOrDefault(resourceLocation, true);
    }

    public static void load() {
        if (loaded) return;
        populateDefaults();
        File file = new File(CONFIG_PATH);
        if (!file.exists()) {
            save();
            System.out.println("[NullMod] badmobs.toml created at " + CONFIG_PATH);
        } else {
            parseToml(file);
            System.out.println("[NullMod] badmobs.toml loaded from " + CONFIG_PATH);
        }
        loaded = true;
    }

    private static void parseToml(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#") || line.startsWith("[")) continue;
                
                int eq = line.indexOf('=');
                if (eq < 0) continue;
                String key   = line.substring(0, eq).trim().toLowerCase();
                String value = line.substring(eq + 1).trim().toLowerCase();
                if (MOB_ENABLED.containsKey(key)) {
                    MOB_ENABLED.put(key, Boolean.parseBoolean(value));
                }
            }
        } catch (IOException e) {
            System.out.println("[NullMod] Failed to read badmobs.toml: " + e.getMessage());
        }
    }

    private static void save() {
        File file = new File(CONFIG_PATH);
        file.getParentFile().mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("# ============================================================");
            writer.println("# NullMod — badmobs.toml");
            writer.println("# ============================================================");
            writer.println("# Set any mob entry to 'false' to prevent it from spawning.");
            writer.println("# This applies to natural spawns only (not commands or spawners).");
            writer.println("# Format:  namespace:mob_id = true/false");
            writer.println("# Changes take effect after restarting the world or server.");
            writer.println("# ============================================================");
            writer.println();

            String currentSection = null;
            for (Map.Entry<String, Boolean> entry : MOB_ENABLED.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith("__section__")) {
                    String sectionName = key.substring("__section__".length());
                    writer.println();
                    writer.println("# ---- " + sectionName + " ----");
                    currentSection = sectionName;
                    continue;
                }
                writer.println(key + " = " + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("[NullMod] Failed to write badmobs.toml: " + e.getMessage());
        }
    }
}
