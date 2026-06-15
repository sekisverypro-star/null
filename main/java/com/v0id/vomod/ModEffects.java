package com.v0id.vomod;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, "nullmod");

    public static final DeferredHolder<MobEffect, MobEffect> NULL_BLINDSPOT = EFFECTS.register("null_blindspot", 
        () -> new MobEffect(MobEffectCategory.HARMFUL, 0) {});

    public static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }
}
