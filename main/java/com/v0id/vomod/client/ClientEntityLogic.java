package com.v0id.vomod.client;

import com.v0id.vomod.entity.NullWatchingEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = "nullmod", value = Dist.CLIENT)
public class ClientEntityLogic {
    
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof com.v0id.vomod.entity.NullWatchingEntity || event.getEntity() instanceof com.v0id.vomod.entity.NullCorruptWatcherEntity) {
            net.minecraft.world.entity.LivingEntity watching = (net.minecraft.world.entity.LivingEntity) event.getEntity();
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) return;
            
            
            if (watching.level().dimension().location().getPath().equals("corruption")) {
                double dist = watching.distanceTo(player);
                
                
                if (dist < 7.0 && watching.tickCount % 40 == 0) {
                    
                    if (watching.level().random.nextFloat() < 0.1f) {
                        if (watching.level().random.nextBoolean()) {
                            NullAlerts.showWakeUpAlert();
                        } else {
                            NullAlerts.showDreamAlert();
                        }
                    }
                }
            }
        }
        
        
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.level().dimension().location().getPath().equals("corruption")) {
            
            if (player.getRandom().nextFloat() < 0.0001f) {
                if (player.getRandom().nextBoolean()) {
                    NullAlerts.showDreamAlert();
                } else {
                    NullAlerts.showWatcherAlert();
                }
            }
        }
    }
}
