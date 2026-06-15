/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 */
package com.v0id.vomod.client;

import com.v0id.vomod.NullModConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen
        extends Screen {
    public ConfigScreen() {
        super((Component) Component.literal((String) "NullMod Config"));
    }

    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 4;
        this.addRenderableWidget(Button.builder(
                (Component) Component.literal(
                        (String) ("Allow Loud Jumpscares: " + (NullModConfig.ENABLE_LOUD_SOUNDS ? "ON" : "OFF"))),
                btn -> {
                    NullModConfig.ENABLE_LOUD_SOUNDS = !NullModConfig.ENABLE_LOUD_SOUNDS;
                    NullModConfig.save();
                    btn.setMessage((Component) Component.literal(
                            (String) ("Allow Loud Jumpscares: " + (NullModConfig.ENABLE_LOUD_SOUNDS ? "ON" : "OFF"))));
                }).bounds(cx - 100, y, 200, 20).build());
        this.addRenderableWidget(Button.builder((Component) Component.literal(
                (String) ("Allow World Deletion Events: " + (NullModConfig.ENABLE_WORLD_DELETE ? "ON" : "OFF"))),
                btn -> {
                    NullModConfig.ENABLE_WORLD_DELETE = !NullModConfig.ENABLE_WORLD_DELETE;
                    NullModConfig.save();
                    btn.setMessage((Component) Component.literal((String) ("Allow World Deletion Events: "
                            + (NullModConfig.ENABLE_WORLD_DELETE ? "ON" : "OFF"))));
                }).bounds(cx - 100, y + 30, 200, 20).build());
        this.addRenderableWidget(Button.builder(
                (Component) Component
                        .literal((String) ("Allow Screen Popups: " + (NullModConfig.ENABLE_POPUP ? "ON" : "OFF"))),
                btn -> {
                    NullModConfig.ENABLE_POPUP = !NullModConfig.ENABLE_POPUP;
                    NullModConfig.save();
                    btn.setMessage((Component) Component
                            .literal((String) ("Allow Screen Popups: " + (NullModConfig.ENABLE_POPUP ? "ON" : "OFF"))));
                }).bounds(cx - 100, y + 60, 200, 20).build());
        this.addRenderableWidget(Button.builder((Component) Component.literal(
                (String) ("Allow Flashing Overlays: " + (NullModConfig.ENABLE_FLASHING_OVERLAYS ? "ON" : "OFF"))),
                btn -> {
                    NullModConfig.ENABLE_FLASHING_OVERLAYS = !NullModConfig.ENABLE_FLASHING_OVERLAYS;
                    NullModConfig.save();
                    btn.setMessage((Component) Component.literal((String) ("Allow Flashing Overlays: "
                            + (NullModConfig.ENABLE_FLASHING_OVERLAYS ? "ON" : "OFF"))));
                }).bounds(cx - 100, y + 90, 200, 20).build());
        this.addRenderableWidget(
                Button.builder(
                        (Component) Component.literal((String) ("Ban Punishment: "
                                + (NullModConfig.KICK_INSTEAD_OF_CRASH ? "Disconnect/Kick" : "Hard Crash Game"))),
                        btn -> {
                            NullModConfig.KICK_INSTEAD_OF_CRASH = !NullModConfig.KICK_INSTEAD_OF_CRASH;
                            NullModConfig.save();
                            btn.setMessage((Component) Component.literal((String) ("Ban Punishment: "
                                    + (NullModConfig.KICK_INSTEAD_OF_CRASH ? "Disconnect/Kick" : "Hard Crash Game"))));
                        }).bounds(cx - 100, y + 120, 200, 20).build());
        this.addRenderableWidget(Button.builder((Component) Component.literal(
                (String) ("Origin Defeat Console Log: " + (NullModConfig.ENABLE_ORIGIN_ENDING_MSG ? "ON" : "OFF"))),
                btn -> {
                    NullModConfig.ENABLE_ORIGIN_ENDING_MSG = !NullModConfig.ENABLE_ORIGIN_ENDING_MSG;
                    NullModConfig.save();
                    btn.setMessage((Component) Component.literal((String) ("Origin Defeat Console Log: "
                            + (NullModConfig.ENABLE_ORIGIN_ENDING_MSG ? "ON" : "OFF"))));
                }).bounds(cx - 100, y + 150, 200, 20).build());

        this.addRenderableWidget(
                Button.builder((Component) Component.literal((String) "Back"), btn -> this.minecraft.setScreen(null))
                        .bounds(cx - 100, y + 240, 200, 20).build());
    }

    public void render(GuiGraphics g, int mx, int my, float pt) {
        g.fill(0, 0, this.width, this.height, -16777216);
        g.drawCenteredString(this.font, "NullMod Configuration", this.width / 2, this.height / 8, -1);
        super.render(g, mx, my, pt);
    }
}
