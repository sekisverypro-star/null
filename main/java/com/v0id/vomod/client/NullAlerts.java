package com.v0id.vomod.client;

import org.lwjgl.util.tinyfd.TinyFileDialogs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class NullAlerts {
    private static long lastAlertTime = 0;
    private static final long COOLDOWN = 30000; 
    private static boolean wakeUpShown = false;
    private static boolean watcherShown = false;
    private static boolean dreamShown = false;

    public static void showWakeUpAlert() {
        if (wakeUpShown) return;
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastAlertTime < COOLDOWN) return;
        
        lastAlertTime = currentTime;
        wakeUpShown = true;
        
        new Thread(() -> {
            TinyFileDialogs.tinyfd_messageBox("null", "Hello. Please, can you hear me?", "ok", "info", true);
        }).start();
    }

    public static void showWatcherAlert() {
        if (watcherShown) return;
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastAlertTime < COOLDOWN) return;
        
        lastAlertTime = currentTime;
        watcherShown = true;
        
        new Thread(() -> {
            TinyFileDialogs.tinyfd_messageBox("null", "Hello. Please, can you hear me?", "ok", "info", true);
        }).start();
    }

    public static void showDreamAlert() {
        if (dreamShown) return;
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastAlertTime < COOLDOWN) return;
        
        lastAlertTime = currentTime;
        dreamShown = true;
        
        new Thread(() -> {
            TinyFileDialogs.tinyfd_messageBox("null", "It`s just a dream.", "ok", "info", true);
        }).start();
    }
}
