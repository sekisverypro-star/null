/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.player.Player
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package com.v0id.vomod;

import com.v0id.vomod.util.LookHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class AggroEngine {
    public static final double AGGRO_RANGE = 20.0;
    private static final boolean DEBUG = true;
    private static final Logger LOGGER = LogManager.getLogger(AggroEngine.class);

    private AggroEngine() {
    }

    public static boolean shouldChase(Mob chaser, Player player) {
        if (player == null || chaser == null) {
            return false;
        }
        double dist = chaser.distanceTo((Entity)player);
        boolean looking = AggroEngine.isLookingAtMe(player, chaser);
        if (looking) {
            LOGGER.info("Aggro: LOOK-AT detected. Chaser {} looks at player {} dist={}", (Object)chaser.getName().getString(), (Object)player.getName().getString(), (Object)dist);
            return true;
        }
        LOGGER.info("Aggro: chaser {} distance to player {} = {} (within range? {})", (Object)chaser.getName().getString(), (Object)player.getName().getString(), (Object)dist, (Object)(dist <= 20.0 ? 1 : 0));
        return dist <= 20.0;
    }

    private static boolean isLookingAtMe(Player player, Mob mob) {
        boolean looks = LookHelper.isLookingAtMe(player, mob);
        if (looks) {
            LOGGER.info("Aggro: LOOK-AT detected. Chaser {} looks at player {}", (Object)mob.getName().getString(), (Object)player.getName().getString());
        }
        return looks;
    }
}

