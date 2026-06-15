/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package com.v0id.vomod.util;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LookHelper {
    private static final Logger LOGGER = LogManager.getLogger(LookHelper.class);

    public static boolean isLookingAtMe(Player observer, Mob mob) {
        if (observer == null || mob == null) {
            return false;
        }
        Vec3 observerView = observer.getViewVector(1.0f).normalize();
        Vec3 toTarget = new Vec3(mob.getX() - observer.getX(), mob.getEyeY() - observer.getEyeY(), mob.getZ() - observer.getZ()).normalize();
        double dot = observerView.dot(toTarget);
        LOGGER.info("LookHelper: observer={} lookingAt={} dot={}", (Object)observer.getName().getString(), (Object)mob.getName().getString(), (Object)dot);
        return dot > 0.0;
    }
}

