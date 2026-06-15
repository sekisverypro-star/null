/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package com.v0id.vomod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create((Registry)BuiltInRegistries.SOUND_EVENT, (String)"nullmod");
    public static final DeferredHolder<SoundEvent, SoundEvent> WONKT_NODTSUJUOY = SOUNDS.register("wonktnodtsujuoy", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"wonktnodtsujuoy")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_MIMIC = SOUNDS.register("null_mimic", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_mimic")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_STALKER = SOUNDS.register("null_stalker", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_stalker")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_WATCHER = SOUNDS.register("null_watcher", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_watcher")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_WITNESS = SOUNDS.register("null_witness", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_witness")));
    public static final DeferredHolder<SoundEvent, SoundEvent> HAM22 = SOUNDS.register("ham22", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"ham22")));
    public static final DeferredHolder<SoundEvent, SoundEvent> PRINT_IS_HERE = SOUNDS.register("print_is_here", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"print_is_here")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_SHADE = SOUNDS.register("null_shade", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_shade")));
    public static final DeferredHolder<SoundEvent, SoundEvent> A_SONG = SOUNDS.register("a_song", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"a_song")));
    public static final DeferredHolder<SoundEvent, SoundEvent> ORIGIN_MUSIC = SOUNDS.register("origin", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"origin")));
    public static final DeferredHolder<SoundEvent, SoundEvent> DONTYOOKNOW = SOUNDS.register("dontyouknow", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"dontyouknow")));
    public static final DeferredHolder<SoundEvent, SoundEvent> NULL_BLACK = SOUNDS.register("null_black", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"null_black")));
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPT = SOUNDS.register("corrupt", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"corrupt")));
    public static final DeferredHolder<SoundEvent, SoundEvent> CORRUPTION = SOUNDS.register("corruption", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"corruption")));
    public static final DeferredHolder<SoundEvent, SoundEvent> ORIGIN_MOCK = SOUNDS.register("origin_mock", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"origin_mock")));
    public static final DeferredHolder<SoundEvent, SoundEvent> ORIGIN_POEM_AUDIO = SOUNDS.register("originpoemaudio", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"originpoemaudio")));
    public static final DeferredHolder<SoundEvent, SoundEvent> ORIGIN_PHASE3_MONOLOGUE = SOUNDS.register("originphase3monolouge", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"originphase3monolouge")));
    public static final DeferredHolder<SoundEvent, SoundEvent> ORIGIN_THEME_PHASE2 = SOUNDS.register("originthemephase2", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"originthemephase2")));
}

