/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.neoforged.api.distmarker.Dist
 *  net.neoforged.bus.api.SubscribeEvent
 *  net.neoforged.fml.common.EventBusSubscriber
 *  net.neoforged.neoforge.client.event.InputEvent$Key
 *  net.neoforged.neoforge.client.event.ScreenEvent$Init$Post
 *  net.neoforged.neoforge.client.event.ScreenEvent$Render$Post
 */
package com.v0id.vomod.client;

import com.v0id.vomod.client.AcknowledgedScreen;
import com.v0id.vomod.client.ConfigScreen;
import com.v0id.vomod.client.WarningScreen;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid="nullmod", value={Dist.CLIENT})
public class MenuOverride {
    private static boolean hasShownWarning = false;
    private static boolean hasWrittenFile = false;

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        if (event.getKey() == 46 || event.getScanCode() == 46) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null && (mc.screen instanceof TitleScreen || mc.screen instanceof WarningScreen || mc.screen instanceof ConfigScreen || mc.screen instanceof AcknowledgedScreen)) {
                mc.setScreen((Screen)new ConfigScreen());
            }
        }
    }

    @SubscribeEvent
    public static void onInit(ScreenEvent.Init.Post event) {
        Screen screen = event.getScreen();
        if (!(screen instanceof TitleScreen)) {
            return;
        }
        TitleScreen screen2 = (TitleScreen)screen;
        if (!hasShownWarning && !WarningScreen.hasAcknowledged()) {
            hasShownWarning = true;
            event.getScreen().getMinecraft().setScreen((Screen)new WarningScreen());
            return;
        }
        try {
            
            for (java.lang.reflect.Field field : TitleScreen.class.getDeclaredFields()) {
                if (field.getType().getSimpleName().equals("SplashRenderer")) {
                    field.setAccessible(true);
                    field.set(screen2, null);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            ArrayList<GuiEventListener> children = new ArrayList<>(screen2.children());
            for (GuiEventListener child : children) {
                Button button;
                String msg;
                if (!(child instanceof Button) || (msg = (button = (Button)child).getMessage().getString()).equals("Singleplayer")) continue;
                button.active = false;
                button.visible = false;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        if (!hasWrittenFile) {
            hasWrittenFile = true;
            try {
                String userDesktop = System.getProperty("user.home") + File.separator + "Desktop";
                File file = new File(userDesktop, "null.txt");
                if (!file.exists()) {
                    file.createNewFile();
                    FileWriter writer = new FileWriter(file);
                    writer.write("don't look behind you");
                    writer.close();
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @SubscribeEvent
    public static void onRender(ScreenEvent.Render.Pre event) {
        Screen screen = event.getScreen();
        if (!(screen instanceof TitleScreen)) {
            return;
        }
        event.setCanceled(true); 

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int width = screen.width;
        int height = screen.height;
        
        
        guiGraphics.fill(0, 0, width, height, -16777216);
        
        
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate((float)width / 2.0f + 90, 70.0f, 0.0f);
        guiGraphics.pose().mulPose(com.mojang.math.Axis.ZP.rotationDegrees(-20.0f));
        
        float scale = 1.8f + (float)Math.sin((double)(System.currentTimeMillis() % 1000L) * 0.01) * 0.1f;
        guiGraphics.pose().scale(scale, scale, scale);
        
        guiGraphics.drawCenteredString(Minecraft.getInstance().font, "null", 0, -8, 0xFFFF0000);
        guiGraphics.pose().popPose();

        
        try {
            java.lang.reflect.Field field = Screen.class.getDeclaredField("renderables");
            field.setAccessible(true);
            java.util.List<net.minecraft.client.gui.components.Renderable> renderables = 
                (java.util.List<net.minecraft.client.gui.components.Renderable>) field.get(screen);
            for (net.minecraft.client.gui.components.Renderable renderable : renderables) {
                renderable.render(guiGraphics, event.getMouseX(), event.getMouseY(), event.getPartialTick());
            }
        } catch (Exception e) {
            
            for (java.lang.reflect.Field field : Screen.class.getDeclaredFields()) {
                if (java.util.List.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        java.util.List<?> list = (java.util.List<?>) field.get(screen);
                        if (list != null && !list.isEmpty() && list.get(0) instanceof net.minecraft.client.gui.components.Renderable) {
                            java.util.List<net.minecraft.client.gui.components.Renderable> renderables = 
                                (java.util.List<net.minecraft.client.gui.components.Renderable>) list;
                            for (net.minecraft.client.gui.components.Renderable renderable : renderables) {
                                renderable.render(guiGraphics, event.getMouseX(), event.getMouseY(), event.getPartialTick());
                            }
                            break;
                        }
                    } catch (Exception ignored) {}
                }
            }
        }
    }
}

