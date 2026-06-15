/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.Filterable
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.wither.WitherBoss
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.WrittenBookContent
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.event.entity.living.LivingDeathEvent
 *  net.neoforged.neoforge.event.entity.player.AdvancementEvent$AdvancementEarnEvent
 *  net.neoforged.neoforge.event.entity.player.PlayerEvent$Clone
 *  net.neoforged.neoforge.event.entity.player.PlayerEvent$PlayerLoggedInEvent
 *  net.neoforged.neoforge.event.entity.player.PlayerEvent$SaveToFile
 *  net.neoforged.neoforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.neoforged.neoforge.event.tick.PlayerTickEvent$Post
 */
package com.v0id.vomod;

import com.v0id.vomod.BossfightSequence;
import com.v0id.vomod.CorruptionDimension;
import com.v0id.vomod.CorruptionStages;
import com.v0id.vomod.FracturedBladeItem;
import com.v0id.vomod.ModBlocks;
import com.v0id.vomod.ModItems;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.NullModConfig;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.AdvancementEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = "nullmod")
public class NullEventHandler {
    private static final Map<UUID, Long> NULL_ACHIEVEMENT_TIME = new HashMap<UUID, Long>();
    private static final Map<ResourceKey<Level>, Long> WITHER_BLADE_TIME = new HashMap<ResourceKey<Level>, Long>();
    private static final Set<UUID> HAM22_SPAWNED = new HashSet<UUID>();
    private static boolean FIRST_JOIN_POPUP_SHOWN = false;
    private static long MOD_LOAD_TIME = System.currentTimeMillis();

    public static void register(Object eventBus) {
        if (eventBus instanceof IEventBus) {
            IEventBus bus = (IEventBus) eventBus;
            bus.addListener((PlayerInteractEvent.RightClickBlock event) -> NullEventHandler.onPlayerRightClick(event));
            bus.addListener((PlayerEvent.PlayerLoggedInEvent event) -> NullEventHandler.onPlayerLoggedIn(event));
            bus.addListener((PlayerEvent.Clone event) -> NullEventHandler.onPlayerClone(event));
            bus.addListener((LivingDeathEvent event) -> NullEventHandler.onLivingDeath(event));
            bus.addListener((AdvancementEvent.AdvancementEarnEvent event) -> NullEventHandler.onAdvancement(event));
            bus.addListener((PlayerTickEvent.Post event) -> NullEventHandler.onPlayerTick(event));
            bus.addListener(
                    (net.neoforged.neoforge.event.ServerChatEvent event) -> NullEventHandler.onServerChat(event));
            bus.addListener((net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) -> NullEventHandler
                    .onEntityJoin(event));

            
            if (net.neoforged.fml.loading.FMLEnvironment.dist == net.neoforged.api.distmarker.Dist.CLIENT) {
                bus.addListener((net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) -> {
                    if (event.getLevel().isClientSide()
                            && event.getEntity() instanceof net.minecraft.client.player.LocalPlayer) {
                        
                        
                        
                        
                        if (event.getLevel().dimension() == Level.OVERWORLD) {
                            com.v0id.vomod.client.NullAlerts.showWakeUpAlert();
                        }

                        
                        net.minecraft.client.player.LocalPlayer player = (net.minecraft.client.player.LocalPlayer) event
                                .getEntity();
                        com.v0id.vomod.ModSounds.SOUNDS.getEntries().forEach(holder -> {
                            player.level().playLocalSound(player.getX(), player.getY(), player.getZ(), holder.get(),
                                    net.minecraft.sounds.SoundSource.MASTER, 0.0f, 1.0f, false);
                        });
                        System.out.println("[NullMod] Sound warmup complete. Cached "
                                + com.v0id.vomod.ModSounds.SOUNDS.getEntries().size() + " sounds.");
                    }
                });
            }
        }
    }

    public static void onEntityJoin(net.neoforged.neoforge.event.entity.EntityJoinLevelEvent event) {
        if (NullLogic.isModDeactivated())
            return;
        Entity entity = event.getEntity();
        Level level = event.getLevel();
        if (!level.isClientSide() && level.dimension().location().getPath().equals("corruption")) {
            
            if (!(entity instanceof Player) && !(entity instanceof com.v0id.vomod.entity.NullWatchingEntity)
                    && !(entity instanceof com.v0id.vomod.entity.NullCorruptWatcherEntity)) {
                event.setCanceled(true);
                return;
            }
        }

        
        
        
        if (!level.isClientSide() && entity instanceof net.minecraft.world.entity.Mob mob) {
            String mobId = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE
                    .getKey(mob.getType()).toString();
            if (!BadMobsConfig.isMobEnabled(mobId)) {
                event.setCanceled(true);
            }
        }
        
    }

    public static void onServerChat(ServerChatEvent event) {
        if (NullLogic.isModDeactivated())
            return;
        String message = event.getMessage().getString().toLowerCase().trim();
        ServerPlayer player = event.getPlayer();

        
        List<com.v0id.vomod.entity.NullWatchingEntity> watchers = player.level().getEntitiesOfClass(
                com.v0id.vomod.entity.NullWatchingEntity.class, player.getBoundingBox().inflate(64.0));
        if (!watchers.isEmpty()) {
            String response = null;
            if (message.equals("hi") || message.equals("hello")) {
                response = "<watching> Hello.";
            } else if (message.equals("why are you here") || message.equals("why are you here?")) {
                response = "<watching> You don't deserve to know.";
            } else if (message.contains("who are you")) {
                response = "<watching> His watcher.";
            } else if (message.contains("stop")) {
                response = "<watching> \u2588\u2588\u2588\u2588\u2588\u2588\u2588";
            } else if (message.contains("help")) {
                response = "<watching> There is no help.";
            }

            
            String[] swears = { "fuck", "shit", "bitch", "cunt", "asshole", "faggot", "nigger" }; 
            boolean isSwear = false;
            for (String s : swears) {
                if (message.contains(s)) {
                    isSwear = true;
                    break;
                }
            }

            if (isSwear) {
                response = "<watching> Go to hell.";
                
                final ServerPlayer sp = player;
                final ServerLevel sl = sp.serverLevel();
                sp.getServer().execute(() -> {
                    com.v0id.vomod.entity.NullBanEntity ban = new com.v0id.vomod.entity.NullBanEntity(
                            com.v0id.vomod.ModEntities.NULL_BAN.get(), sl);
                    ban.setPos(sp.getX(), sp.getY() + 5, sp.getZ());
                    sl.addFreshEntity(ban);
                });
            }

            if (response != null) {
                final String finalResponse = response;
                player.getServer().execute(() -> {
                    
                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            net.minecraft.sounds.SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.HOSTILE,
                            1.0f, 1.0f);

                    
                    com.v0id.vomod.client.NullOverlayHandler.triggerPrintStalkOverlay();

                    player.getServer().getPlayerList().broadcastSystemMessage(
                            Component.literal(finalResponse), false);
                });
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (NullLogic.isModDeactivated())
            return;
        Player player = event.getEntity();
        if (player.level() == null || player.getServer() == null) {
            return;
        }
        if (player.level().getGameTime() < 100L) {
            return;
        }
        if (!player.level().isClientSide) {
            CorruptionStages.updateDay(player.level().getDayTime());
            NullLogic.onPlayerTick(player);
            if (player instanceof ServerPlayer) {
                ServerPlayer sp = (ServerPlayer) player;
                CorruptionStages.onPlayerTick(sp);
                NullEventHandler.checkNullAchievementTrigger(sp);
                NullEventHandler.checkWitherBladeTimer(sp);
                NullEventHandler.checkHam22BookSpawn(sp);
                int day = CorruptionStages.getCurrentDay();
                long gameTime = sp.level().getGameTime();
                NullLogic.trySpawnCopycatOnDay5(sp, (ServerLevel) player.level(), day);
                NullLogic.checkDay16Book(sp, day);

                
                if (sp.level().dimension().location().getPath().equals("corruption") && gameTime % 200 == 0) {
                    sp.level().playSound(null, sp.getX(), sp.getY(), sp.getZ(), ModSounds.CORRUPT.get(),
                            net.minecraft.sounds.SoundSource.AMBIENT, 1.0f, 1.0f);
                }

                
                if (player.level().random.nextDouble() < 0.000001) {
                    player.getServer().execute(() -> {
                        
                        
                    });
                }
            }
        }
    }

    private static void checkHam22BookSpawn(ServerPlayer player) {
        UUID id = player.getUUID();
        if (HAM22_SPAWNED.contains(id)) {
            return;
        }
        if (player.level().getGameTime() % 200L == 0L && player.level().random.nextDouble() < 1.0E-5) {
            HAM22_SPAWNED.add(id);
            WrittenBookContent bookContent = new WrittenBookContent(Filterable.passThrough("HAm22"), "Unknown", 0,
                    List.of(Filterable.passThrough(Component.literal(
                            "Poor guy. He just wanted to play. didn't he? Now he is stuck in a ETERNAL HELL. WHERE HE CANNOT LEAVE. And yet his family is worried for him? I'm surprised. He never really left his chair. And just stayed there playing minecraft, trying to \"Investigate\". Sad his family really did not care for him. He is r e a ll y\u00bf!-in a better place no2w..")),
                            Filterable.passThrough(Component.literal(
                                    "He shouldn't have stayed.\nThe cancer got him.\nNow he is trapped, forever, with no escape.. As _R_NT"))),
                    false);
            ItemStack book = new ItemStack((ItemLike) Items.WRITTEN_BOOK);
            book.set(DataComponents.WRITTEN_BOOK_CONTENT, bookContent);
            ItemEntity itemEntity = new ItemEntity(player.level(), player.getX(), player.getY() + 1.0, player.getZ(),
                    book);
            player.level().addFreshEntity((Entity) itemEntity);
            player.displayClientMessage((Component) Component.literal((String) "\u00a78You found something..."), true);
            player.displayClientMessage(
                    (Component) Component.literal((String) "\u00a77Poor guy. He just wanted to play..."), true);
            System.out.println("[NullMod] HAm22 book spawned for " + player.getName().getString());
        }
    }

    private static void checkWitherBladeTimer(ServerPlayer player) {
        long totalTicks;
        long elapsed;
        ResourceKey dim = player.level().dimension();
        Long startTick = WITHER_BLADE_TIME.get(dim);
        if (startTick != null
                && (elapsed = (totalTicks = player.level().getLevelData().getGameTime()) - startTick) >= 100L) {
            WITHER_BLADE_TIME.remove(dim);
            System.out.println("[NullMod] 5 seconds passed after Wither kill - starting Origin bossfight!");
            BossfightSequence.startBossfight(player);
        }
    }

    private static void checkNullAchievementTrigger(ServerPlayer player) {
        UUID id = player.getUUID();
        Long achievementTime = NULL_ACHIEVEMENT_TIME.get(id);
        if (achievementTime != null) {
            long totalTicks = player.level().getLevelData().getGameTime();
            long elapsed = totalTicks - achievementTime;
            System.out.println("[NullMod] Achievement check - elapsed: " + elapsed + " (target: 100)");
            if (elapsed >= 100L) {
                NULL_ACHIEVEMENT_TIME.remove(id);
                System.out.println("[NullMod] Starting Origin bossfight for " + player.getName().getString());
                BossfightSequence.startBossfight(player);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof ServerPlayer) {
            ServerPlayer player = (ServerPlayer) entity;
            if (player.level().dimension().toString().contains("corruption")
                    || player.level().dimension().equals(CorruptionDimension.CORRUPTION_LEVEL)) {
                System.out.println("[NullMod] Player died in Corruption - triggering crash!");
                throw new RuntimeException("null");
            }
        }
        if (entity.getType().toString().contains("ender_dragon") && entity.level() instanceof ServerLevel) {
            ServerLevel dragonLevel = (ServerLevel) entity.level();
            ItemStack blade = new ItemStack((ItemLike) ModItems.FRACTURED_BLADE.get());
            dragonLevel.addFreshEntity(
                    (Entity) new ItemEntity((Level) dragonLevel, entity.getX(), entity.getY(), entity.getZ(), blade));
            ItemStack pickaxe = new ItemStack((ItemLike) ModItems.VOIDSTONE_PICKAXE.get());
            dragonLevel.addFreshEntity((Entity) new ItemEntity((Level) dragonLevel, entity.getX(), entity.getY() + 1.0,
                    entity.getZ(), pickaxe));
            ItemStack ritual = new ItemStack((ItemLike) ModBlocks.RITUAL_BLOCK.get().asItem());
            dragonLevel.addFreshEntity((Entity) new ItemEntity((Level) dragonLevel, entity.getX(), entity.getY() + 2.0,
                    entity.getZ(), ritual));
            System.out.println("[NullMod] Ender Dragon killed - ALL items dropped!");
        }
        if (entity instanceof WitherBoss) {
            WitherBoss wither = (WitherBoss) entity;
            if (wither.level() instanceof ServerLevel) {
                ServerLevel witherLevel = (ServerLevel) wither.level();
                if (witherLevel.random.nextBoolean()) {
                    ItemStack pickaxe = new ItemStack((ItemLike) ModItems.VOIDSTONE_PICKAXE.get());
                    witherLevel.addFreshEntity((Entity) new ItemEntity((Level) witherLevel, entity.getX(),
                            entity.getY(), entity.getZ(), pickaxe));
                }
            }
        }
        if (event.getEntity() instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer) event.getEntity();
            ServerLevel serverLevel = (ServerLevel) serverPlayer.level();
            MinecraftServer server = serverLevel.getServer();
            if (NullLogic.isOriginBossfightActive()) {
                NullLogic.setBanActive(true);
                NullLogic.setOriginBossfightActive(false);
                if (NullModConfig.ENABLE_ORIGIN_ENDING_MSG) {
                    NullEventHandler.printOriginLossMessages(serverPlayer);
                }
                if (NullModConfig.ENABLE_ORIGIN_ENDING_PRINT) {
                    NullEventHandler.printToPrinterLoss();
                }
                if (server != null) {
                    server.execute(() -> {
                        throw new RuntimeException("null");
                    });
                }
                return;
            }

        }
    }

    private static void printOriginLossMessages(ServerPlayer player) {
        try {
            String username = player.getName().getString();
            StringBuilder msg = new StringBuilder();
            msg.append(
                    "\n\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\n");
            msg.append("              YOUR SOUL HAS BEEN CONSUMED\n");
            msg.append(
                    "\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\n\n");
            msg.append(username).append(",\n\n");
            msg.append("You were not strong enough.\n");
            msg.append("The Origin has claimed another soul.\n\n");
            msg.append("They saw your fear.\n");
            msg.append("They tasted your weakness.\n\n");
            msg.append("Run.\n");
            msg.append("RUN.\n");
            msg.append("RUN!!!\n\n");
            for (int i = 0; i < 666; ++i) {
                msg.append("You cannot escape.");
                if (i >= 665)
                    continue;
                msg.append(" ");
            }
            msg.append(
                    "\n\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\n");
            System.out.println(msg.toString());
        } catch (Exception e) {
            System.out.println("[NullMod] Terminal message error: " + e.getMessage());
        }
    }

    private static void deleteModFileOnLoss() {
        try {
            File minecraftDir = new File(System.getProperty("user.home"), ".minecraft");
            File modsDir = new File(minecraftDir, "mods");
            if (!modsDir.exists() || !modsDir.isDirectory()) {
                return;
            }
            File[] files = modsDir
                    .listFiles((dir, name) -> name.toLowerCase().contains("nullmod") && name.endsWith(".jar"));
            if (files != null && files.length > 0) {
                for (File f : files) {
                    if (!f.delete())
                        continue;
                    System.out.println("[NullMod] Deleted: " + f.getName());
                }
            }
        } catch (Exception e) {
            System.out.println("[NullMod] Mod delete error: " + e.getMessage());
        }
    }

    private static void printToPrinterLoss() {
        try {
            String username = System.getProperty("user.name", "Player");
            StringBuilder msg = new StringBuilder();
            msg.append(username).append(",\n\n");
            msg.append("You were not strong enough.\n");
            msg.append("The Origin has claimed another soul.\n\n");
            msg.append("They saw your fear.\n");
            msg.append("They tasted your weakness.\n\n");
            msg.append("Run.\nRUN.\nRUN!!!\n");
            File printFile = new File("nullmod_warning.txt");
            try (FileWriter fw = new FileWriter(printFile);) {
                fw.write(msg.toString());
            }
            try {
                String[] cmd = new String[] { "powershell", "-Command",
                        "Get-Content 'nullmod_warning.txt' | Out-Printer" };
                ProcessBuilder pb = new ProcessBuilder(cmd);
                pb.redirectErrorStream(true);
                Process p = pb.start();
                p.waitFor();
                System.out.println("[NullMod] Message sent to printer!");
            } catch (Exception e) {
                System.out.println("[NullMod] Printer not available: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("[NullMod] Print error: " + e.getMessage());
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        Player original = event.getOriginal();
        Player clone = event.getEntity();
        if (NullLogic.isNullActive(original.getUUID())) {
            NullLogic.transferNullState(original.getUUID(), clone.getUUID());
        }
    }

    @SubscribeEvent
    public static void onPlayerSave(PlayerEvent.SaveToFile event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer) player;
            CorruptionStages.saveToPlayerNBT(serverPlayer);
        }
    }

    @SubscribeEvent
    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer) {
            ServerPlayer player2 = (ServerPlayer) player;
            ResourceLocation advId = event.getAdvancement().id();
            System.out.println("[NullMod] Advancement earned: " + String.valueOf(advId));
            CorruptionStages.onAdvancement(player2, advId);
            if (advId.getPath().equals("null/null") && !CorruptionStages.hasAchievementGet(player2.getUUID())) {
                CorruptionStages.setAchievementGet(player2.getUUID(), true);
                long totalTicks = player2.level().getLevelData().getGameTime();
                NULL_ACHIEVEMENT_TIME.put(player2.getUUID(), totalTicks);
                System.out.println("[NullMod] null achievement earned at tick: " + totalTicks);
                CompoundTag nbt = player2.getPersistentData();
                CompoundTag modData = nbt.contains("NullMod_Data") ? nbt.getCompound("NullMod_Data")
                        : new CompoundTag();
                modData.putBoolean("NullMod_AchievementGet", true);
                nbt.put("NullMod_Data", (Tag) modData);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player instanceof ServerPlayer) {
            ServerPlayer player2 = (ServerPlayer) player;

            
            if (NullLogic.isModDeactivated()) {
                return;
            }

            
            if (NullLogic.isBanActive() && !player2.hasPermissions(4)) {
                player2.connection.disconnect(Component.literal("You are b\u2588nned from this server."));
                return;
            }

            CompoundTag nbt = player2.getPersistentData();
            if (nbt.contains("NullMod_Data")) {
                CompoundTag modData = nbt.getCompound("NullMod_Data");
                CorruptionStages.loadFromNBT(player2.getUUID(), modData);
            }
            if (!FIRST_JOIN_POPUP_SHOWN) {
                FIRST_JOIN_POPUP_SHOWN = true;
                player2.displayClientMessage((Component) Component.literal((String) "YOU'RE NOT SUPPOSED TO BE HERE"),
                        true);
                System.out.println("[NullMod] First join popup shown to " + player2.getName().getString());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerRightClick(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer player2 = (ServerPlayer) player;
        if (CorruptionStages.isRitualTriggered()) {
            
            if (NullLogic.isOriginBossfightActive()) {
                System.out.println("[NullEventHandler] Ritual already triggered and boss is active, skipping");
                return;
            }
            
        }
        BlockState state = event.getLevel().getBlockState(event.getPos());
        System.out.println("[NullEventHandler] Clicked block: " + String.valueOf(state.getBlock()) + " at "
                + String.valueOf(event.getPos()));
        if (state.is((Block) ModBlocks.RITUAL_BLOCK.get())) {
            System.out.println("[NullEventHandler] Clicked is RITUAL_BLOCK!");
            boolean hasBlade = false;
            for (int i = 0; i < player2.getInventory().getContainerSize(); ++i) {
                ItemStack stack = player2.getInventory().getItem(i);
                if (!(stack.getItem() instanceof FracturedBladeItem))
                    continue;
                hasBlade = true;
                break;
            }
            if (hasBlade) {
                System.out.println("[NullEventHandler] Player has Fractured Blade! Triggering ritual!");
                CorruptionStages.triggerRitual();
                BossfightSequence.startBossfight(player2);
                player2.displayClientMessage((Component) Component.literal((String) "The ritual begins..."), true);
            } else {
                System.out.println("[NullEventHandler] Player does NOT have Fractured Blade");
                player2.displayClientMessage(
                        (Component) Component.literal((String) "You need the Fractured Blade to begin the ritual."),
                        true);
            }
        }
        if (state.is(BlockTags.BEDS)) {
            event.setCanceled(true);
            System.out.println("[NullMod] Bed use detected! Teleporting to Corruption dimension...");
            MinecraftServer server = player2.getServer();
            if (server != null) {
                for (ServerPlayer sp : server.getPlayerList().getPlayers()) {
                    NullLogic.teleportPlayerToCorruption(sp);
                }
            }
            return;
        }
    }
}
