/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package com.v0id.vomod;

import com.v0id.vomod.entity.NullBanEntity;
import com.v0id.vomod.entity.NullBlackEntity;
import com.v0id.vomod.entity.NullCopycatEntity;
import com.v0id.vomod.entity.NullHorrorEntity;
import com.v0id.vomod.entity.NullMimicCamouflageEntity;
import com.v0id.vomod.entity.NullMimicEntity;
import com.v0id.vomod.entity.NullOriginBoss;
import com.v0id.vomod.entity.NullOriginEntity;
import com.v0id.vomod.entity.NullPrintEntity;
import com.v0id.vomod.entity.NullPrintStalkEntity;
import com.v0id.vomod.entity.NullShadeEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import com.v0id.vomod.entity.NullWatchingEntity;
import com.v0id.vomod.entity.NullWitnessEntity;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create((Registry)BuiltInRegistries.ENTITY_TYPE, (String)"nullmod");
    public static final Supplier<EntityType<NullWatcherEntity>> NULL_WATCHER = ENTITIES.register("null_watcher", () -> EntityType.Builder.of(NullWatcherEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_watcher"));
    public static final Supplier<EntityType<NullStalkerEntity>> NULL_STALKER = ENTITIES.register("null_stalker", () -> EntityType.Builder.of(NullStalkerEntity::new, (MobCategory)MobCategory.MONSTER).sized(1.0f, 2.0f).build("null_stalker"));
    public static final Supplier<EntityType<NullShadeEntity>> NULL_SHADE = ENTITIES.register("null_shade", () -> EntityType.Builder.of(NullShadeEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_shade"));
    public static final Supplier<EntityType<NullMimicEntity>> NULL_MIMIC = ENTITIES.register("null_mimic", () -> EntityType.Builder.of(NullMimicEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.8f, 1.0f).build("null_mimic"));
    public static final Supplier<EntityType<NullMimicCamouflageEntity>> NULL_MIMIC_CAMOUFLAGE = ENTITIES.register("null_mimic_camouflage", () -> EntityType.Builder.of(NullMimicCamouflageEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 2.7f).build("null_mimic_camouflage"));
    public static final Supplier<EntityType<NullHorrorEntity>> NULL_HORROR = ENTITIES.register("null_horror", () -> EntityType.Builder.of(NullHorrorEntity::new, (MobCategory)MobCategory.MONSTER).sized(3.0f, 3.5f).build("null_horror"));
    public static final Supplier<EntityType<NullBlackEntity>> NULL_BLACK = ENTITIES.register("null_black", () -> EntityType.Builder.of(NullBlackEntity::new, (MobCategory)MobCategory.MONSTER).sized(1.2f, 2.2f).build("null_black"));
    public static final Supplier<EntityType<NullPrintEntity>> NULL_PRINT = ENTITIES.register("null_print", () -> EntityType.Builder.of(NullPrintEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_print"));
    public static final Supplier<EntityType<NullOriginEntity>> NULL_ORIGIN = ENTITIES.register("null_origin", () -> EntityType.Builder.of(NullOriginEntity::new, (MobCategory)MobCategory.MONSTER).sized(6.0f, 8.0f).build("null_origin"));
    public static final Supplier<EntityType<NullWitnessEntity>> NULL_WITNESS = ENTITIES.register("null_witness", () -> EntityType.Builder.of(NullWitnessEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_witness"));
    public static final Supplier<EntityType<NullOriginBoss>> NULL_ORIGIN_BOSS = ENTITIES.register("null_origin_boss", () -> EntityType.Builder.of(NullOriginBoss::new, (MobCategory)MobCategory.MONSTER).sized(4.0f, 6.0f).build("null_origin_boss"));
    public static final Supplier<EntityType<NullBanEntity>> NULL_BAN = ENTITIES.register("null_ban", () -> EntityType.Builder.of(NullBanEntity::new, (MobCategory)MobCategory.MISC).sized(0.0f, 0.0f).build("null_ban"));
    public static final Supplier<EntityType<NullWatchingEntity>> NULL_WATCHING = ENTITIES.register("null_watching", () -> EntityType.Builder.of(NullWatchingEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_watching"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.NullCorruptWatcherEntity>> NULL_CORRUPT_WATCHER = ENTITIES.register("null_corrupt_watcher", () -> EntityType.Builder.of(com.v0id.vomod.entity.NullCorruptWatcherEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).build("null_corrupt_watcher"));
    public static final Supplier<EntityType<NullPrintStalkEntity>> NULL_PRINT_STALK = ENTITIES.register("null_print_stalk", () -> EntityType.Builder.of(NullPrintStalkEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).noSave().build("null_print_stalk"));
    public static final Supplier<EntityType<NullCopycatEntity>> NULL_COPYCAT = ENTITIES.register("null_copycat", () -> EntityType.Builder.of(NullCopycatEntity::new, (MobCategory)MobCategory.MONSTER).sized(0.6f, 1.8f).noSave().build("null_copycat"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OriginMinion1Entity>> ORIGIN_MINION_1 = ENTITIES.register("origin_minion_1", () -> EntityType.Builder.of(com.v0id.vomod.entity.OriginMinion1Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("origin_minion_1"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OriginMinion2Entity>> ORIGIN_MINION_2 = ENTITIES.register("origin_minion_2", () -> EntityType.Builder.of(com.v0id.vomod.entity.OriginMinion2Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("origin_minion_2"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OriginMinion3Entity>> ORIGIN_MINION_3 = ENTITIES.register("origin_minion_3", () -> EntityType.Builder.of(com.v0id.vomod.entity.OriginMinion3Entity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("origin_minion_3"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.VoidBoltEntity>> VOID_BOLT = ENTITIES.register("void_bolt", () -> EntityType.Builder.of((EntityType<com.v0id.vomod.entity.VoidBoltEntity> type, net.minecraft.world.level.Level level) -> new com.v0id.vomod.entity.VoidBoltEntity(type, level), MobCategory.MISC).sized(0.3125f, 0.3125f).build("void_bolt"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OriginShadeEntity>> ORIGIN_SHADE = ENTITIES.register("origin_shade", () -> EntityType.Builder.of(com.v0id.vomod.entity.OriginShadeEntity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("origin_shade"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.NullOriginProjectile>> NULL_ORIGIN_PROJECTILE = ENTITIES.register("null_origin_projectile", () -> EntityType.Builder.of((EntityType<com.v0id.vomod.entity.NullOriginProjectile> type, net.minecraft.world.level.Level level) -> new com.v0id.vomod.entity.NullOriginProjectile(type, level), MobCategory.MISC).sized(0.5f, 0.5f).build("null_origin_projectile"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.NullOriginShockwave>> NULL_ORIGIN_SHOCKWAVE = ENTITIES.register("null_origin_shockwave", () -> EntityType.Builder.of((EntityType<com.v0id.vomod.entity.NullOriginShockwave> type, net.minecraft.world.level.Level level) -> new com.v0id.vomod.entity.NullOriginShockwave(type, level), MobCategory.MISC).sized(16.0f, 2.0f).build("null_origin_shockwave"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OS245WatchEntity>> OS245_WATCH = ENTITIES.register("os245_watch", () -> EntityType.Builder.of(com.v0id.vomod.entity.OS245WatchEntity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("os245_watch"));
    public static final Supplier<EntityType<com.v0id.vomod.entity.OS245InteractEntity>> OS245_INTERACT = ENTITIES.register("os245_interact", () -> EntityType.Builder.of(com.v0id.vomod.entity.OS245InteractEntity::new, MobCategory.MONSTER).sized(0.6f, 1.8f).build("os245_interact"));
}

