package com.v0id.vomod.client;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public class RetroColorHandler {

    
    public static final int ALPHA_GRASS_COLOR = 0x8DFF6E;
    public static final int ALPHA_FOLIAGE_COLOR = 0x8DFF6E;

    public static void register(IEventBus modBus) {
        modBus.addListener(RetroColorHandler::onBlockColors);
        modBus.addListener(RetroColorHandler::onItemColors);
    }

    @SubscribeEvent
    public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
        
        event.register((state, level, pos, tintIndex) -> ALPHA_GRASS_COLOR,
                Blocks.GRASS_BLOCK, Blocks.SHORT_GRASS, Blocks.TALL_GRASS, Blocks.FERN, Blocks.LARGE_FERN,
                Blocks.VINE, Blocks.MOSS_BLOCK, Blocks.MOSS_CARPET, Blocks.SUGAR_CANE, Blocks.LILY_PAD);

        
        event.register((state, level, pos, tintIndex) -> ALPHA_FOLIAGE_COLOR,
                Blocks.OAK_LEAVES, Blocks.JUNGLE_LEAVES, Blocks.ACACIA_LEAVES, Blocks.DARK_OAK_LEAVES,
                Blocks.MANGROVE_LEAVES, Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES,
                Blocks.CHERRY_LEAVES, Blocks.BIRCH_LEAVES, Blocks.SPRUCE_LEAVES,
                Blocks.AZALEA, Blocks.FLOWERING_AZALEA, Blocks.MANGROVE_PROPAGULE);
    }

    @SubscribeEvent
    public static void onItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> ALPHA_GRASS_COLOR,
                Blocks.GRASS_BLOCK, Blocks.SHORT_GRASS, Blocks.TALL_GRASS, Blocks.FERN, Blocks.LARGE_FERN,
                Blocks.VINE, Blocks.MOSS_BLOCK, Blocks.MOSS_CARPET, Blocks.SUGAR_CANE, Blocks.LILY_PAD);
        
        event.register((stack, tintIndex) -> ALPHA_FOLIAGE_COLOR,
                Blocks.OAK_LEAVES, Blocks.JUNGLE_LEAVES, Blocks.ACACIA_LEAVES, Blocks.DARK_OAK_LEAVES,
                Blocks.MANGROVE_LEAVES, Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES,
                Blocks.CHERRY_LEAVES, Blocks.BIRCH_LEAVES, Blocks.SPRUCE_LEAVES,
                Blocks.AZALEA, Blocks.FLOWERING_AZALEA, Blocks.MANGROVE_PROPAGULE);
    }
}
