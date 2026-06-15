/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.level.block.Block
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.registries.DeferredRegister
 *  net.neoforged.neoforge.registries.DeferredRegister$Blocks
 */
package com.v0id.vomod;

import com.v0id.vomod.BlockRitual;
import com.v0id.vomod.CorruptBlock;
import com.v0id.vomod.MemoryBlock;
import com.v0id.vomod.ModItems;
import java.util.function.Supplier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks((String)"nullmod");
    public static final Supplier<CorruptBlock> CORRUPT_BLOCK = BLOCKS.register("corrupt_block", CorruptBlock::new);
    public static final Supplier<BlockItem> CORRUPT_BLOCK_ITEM = ModItems.ITEMS.register("corrupt_block", () -> new BlockItem((Block)CORRUPT_BLOCK.get(), new Item.Properties()));
    public static final Supplier<RunBlock> RUN_BLOCK = BLOCKS.register("run", RunBlock::new);
    public static final Supplier<BlockItem> RUN_BLOCK_ITEM = ModItems.ITEMS.register("run", () -> new BlockItem((Block)RUN_BLOCK.get(), new Item.Properties()));
    
    public static final Supplier<Block> NULL_WATER_BLOCK = BLOCKS.register("null_water", () -> new Block(Block.Properties.of().strength(2.0f)));
    public static final Supplier<BlockItem> NULL_WATER_ITEM = ModItems.ITEMS.register("null_water", () -> new BlockItem(NULL_WATER_BLOCK.get(), new Item.Properties()));
    
    public static final Supplier<Block> NULL_GRASS_BLOCK = BLOCKS.register("null_grass", () -> new Block(Block.Properties.of().strength(1.5f)));
    public static final Supplier<BlockItem> NULL_GRASS_ITEM = ModItems.ITEMS.register("null_grass", () -> new BlockItem(NULL_GRASS_BLOCK.get(), new Item.Properties()));

    public static final Supplier<BlockRitual> RITUAL_BLOCK = BLOCKS.register("ritual_block", BlockRitual::new);
    public static final Supplier<BlockItem> RITUAL_BLOCK_ITEM = ModItems.ITEMS.register("ritual_block", () -> new BlockItem((Block)RITUAL_BLOCK.get(), new Item.Properties()));
    
    public static final Supplier<MemoryBlock> MEMORY_BLOCK = BLOCKS.register("memory_block", MemoryBlock::new);
    public static final Supplier<BlockItem> MEMORY_BLOCK_ITEM = ModItems.ITEMS.register("memory_block", () -> new BlockItem((Block)MEMORY_BLOCK.get(), new Item.Properties()));

    public static final Supplier<WakeUpBlock> WAKE_UP_BLOCK = BLOCKS.register("wake_up", WakeUpBlock::new);
    public static final Supplier<BlockItem> WAKE_UP_BLOCK_ITEM = ModItems.ITEMS.register("wake_up", () -> new BlockItem((Block)WAKE_UP_BLOCK.get(), new Item.Properties()));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}

