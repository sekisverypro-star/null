/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundSource
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.event.tick.ServerTickEvent$Post
 */
package com.v0id.vomod.origin;

import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullModConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid="nullmod")
public class OriginMusicScheduler {
    private static final long PHASE1_PERIOD_NS = 49750000000L; 
    private static final long PHASE2_PERIOD_NS = 16000000000L; 

    private static final Map<ServerLevel, Long> NEXT_PLAY_PHASE1 = new ConcurrentHashMap<>();
    private static final Map<ServerLevel, Long> NEXT_PLAY_PHASE2 = new ConcurrentHashMap<>();

    public static void startPhase1Loop(ServerLevel level) {
        if (level == null) return;
        long now = System.nanoTime();
        NEXT_PLAY_PHASE1.put(level, now + PHASE1_PERIOD_NS);
        playMusic(level, true);
    }

    public static void startPhase2Loop(ServerLevel level) {
        if (level == null) return;
        NEXT_PLAY_PHASE1.remove(level);
        long now = System.nanoTime();
        NEXT_PLAY_PHASE2.put(level, now + PHASE2_PERIOD_NS);
        playMusic(level, false);
    }

    public static void stopLoop(ServerLevel level) {
        NEXT_PLAY_PHASE1.remove(level);
        NEXT_PLAY_PHASE2.remove(level);
    }

    private static void playMusic(ServerLevel level, boolean phase1) {
        
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer() == null) return;
        
        for (ServerLevel level : event.getServer().getAllLevels()) {
            long now = System.nanoTime();
            if (NEXT_PLAY_PHASE1.containsKey(level) && now >= NEXT_PLAY_PHASE1.get(level)) {
                NEXT_PLAY_PHASE1.put(level, now + PHASE1_PERIOD_NS);
                playMusic(level, true);
            }
            if (NEXT_PLAY_PHASE2.containsKey(level) && now >= NEXT_PLAY_PHASE2.get(level)) {
                NEXT_PLAY_PHASE2.put(level, now + PHASE2_PERIOD_NS);
                playMusic(level, false);
            }
        }
    }
}
