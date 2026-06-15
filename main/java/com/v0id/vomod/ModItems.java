/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package com.v0id.vomod;

import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.VoidstoneMultitool;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create((Registry)BuiltInRegistries.ITEM, (String)"nullmod");
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create((Registry)BuiltInRegistries.CREATIVE_MODE_TAB, (String)"nullmod");
    public static final Supplier<Item> VOIDSTONE_PICKAXE = ITEMS.register("voidstone_pickaxe", () -> new VoidstoneMultitool());
    public static final Supplier<Item> FRACTURED_BLADE = ITEMS.register("fractured_blade", () -> new FracturedBladeItem());
    public static final List<Supplier<Item>> ALL_ITEMS = List.of(VOIDSTONE_PICKAXE, FRACTURED_BLADE);
    public static final Supplier<CreativeModeTab> VOID_TAB = CREATIVE_TABS.register("void_tab", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"itemGroup.nullmod.void_tab")).icon(() -> new ItemStack((ItemLike)VOIDSTONE_PICKAXE.get())).displayItems((parameters, output) -> ITEMS.getEntries().forEach(holder -> output.accept(holder.get()))).build());
}

