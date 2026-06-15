/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 */
package com.v0id.vomod;

import com.v0id.vomod.BossfightSequence;
import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.ModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public class RitualBlockHandler {
    public static void register(Object eventBus) {
        if (eventBus instanceof IEventBus) {
            IEventBus bus = (IEventBus)eventBus;
            bus.addListener((PlayerInteractEvent.RightClickBlock event) -> RitualBlockHandler.onRightClickBlock(event));
        }
    }

    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer player2 = (ServerPlayer)player;
        if (player2.level().isClientSide()) {
            return;
        }
        if (player2.level().dimension() != Level.OVERWORLD) {
            return;
        }
        if (CorruptionStages.isRitualTriggered()) {
            System.out.println("[RitualBlockHandler] Ritual already triggered, skipping");
            return;
        }
        BlockState state = event.getLevel().getBlockState(event.getPos());
        System.out.println("[RitualBlockHandler] Clicked block: " + String.valueOf(state.getBlock()) + " at " + String.valueOf(event.getPos()));
        if (state.is((Block)ModBlocks.RITUAL_BLOCK.get())) {
            System.out.println("[RitualBlockHandler] Clicked is RITUAL_BLOCK!");
            boolean hasBlade = false;
            for (int i = 0; i < player2.getInventory().getContainerSize(); ++i) {
                ItemStack stack = player2.getInventory().getItem(i);
                if (!(stack.getItem() instanceof FracturedBladeItem)) continue;
                hasBlade = true;
                break;
            }
            if (hasBlade) {
                System.out.println("[RitualBlockHandler] Player has Fractured Blade! Triggering ritual!");
                CorruptionStages.triggerRitual();
                BossfightSequence.startBossfight(player2);
                player2.displayClientMessage((Component)Component.literal((String)"The ritual begins..."), true);
                event.setCanceled(true);
            } else {
                System.out.println("[RitualBlockHandler] Player does NOT have Fractured Blade");
                player2.displayClientMessage((Component)Component.literal((String)"You need the Fractured Blade to begin the ritual."), true);
                event.setCanceled(true);
            }
        }
    }
}

