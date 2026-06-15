/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  org.slf4j.Logger
 */
package com.v0id.vomod.client;

import com.mojang.logging.LogUtils;
import com.v0id.vomod.client.AcknowledgedScreen;
import com.v0id.vomod.client.ConfigScreen;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;

public class WarningScreen
        extends Screen {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String WARNING_ACK_FILE = "vomod_acknowledged.txt";
    private boolean acknowledged = false;
    private long screenOpenTime;

    public WarningScreen() {
        super(Component.literal(""));
    }

    protected void init() {
        this.screenOpenTime = System.currentTimeMillis();
        this.clearWidgets();
        int buttonWidth = 320;
        int buttonHeight = 20;
        int buttonX = (this.width - buttonWidth) / 2;
        int buttonY = this.height - 40;
        this.addRenderableWidget(
                Button.builder(Component.literal("I have read this warning, and acknowledge what it says."), btn -> {
                    this.acknowledged = true;
                    this.writeAckFile();
                    this.minecraft.setScreen(new AcknowledgedScreen());
                }).bounds(buttonX, buttonY, buttonWidth, buttonHeight).build());
        this.addRenderableWidget(
                Button.builder(Component.literal("Config"), btn -> this.minecraft.setScreen(new ConfigScreen()))
                        .bounds(buttonX, buttonY - 30, buttonWidth, buttonHeight).build());
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        guiGraphics.fill(0, 0, this.width, this.height, -16777216);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        int centerX = this.width / 2;
        int textY = 30;
        guiGraphics.drawCenteredString(this.font,
                Component.literal("\u26a0 WARNING \u26a0").withStyle(ChatFormatting.DARK_RED, ChatFormatting.BOLD),
                centerX, textY, -1);
        textY += 30;
        Component[] lines = new Component[] {
                Component.literal("This mod can ")
                        .append(Component.literal("BAN YOU FROM YOUR OWN WORLD").withStyle(ChatFormatting.RED,
                                ChatFormatting.BOLD)),
                Component.literal("It contains loud sounds. A lot of them.").withStyle(ChatFormatting.RED),
                Component.empty(),
                Component.literal("If you are going to play it, PLEASE make a new world,")
                        .withStyle(ChatFormatting.RED),
                Component.literal("as this mod has chunk-deletion and other griefing events.")
                        .withStyle(ChatFormatting.RED),
                Component.literal("IF YOU ARE EPILEPTIC, DO NOT PLAY THIS MOD!!").withStyle(ChatFormatting.RED,
                        ChatFormatting.BOLD),
                Component.literal("By proceeding, you accept all risks.").withStyle(ChatFormatting.GRAY),
                Component.empty(),
                Component.literal("Press ").withStyle(ChatFormatting.YELLOW)
                        .append(Component.literal("C").withStyle(ChatFormatting.GOLD))
                        .append(Component.literal(" to open Config to disable loud sounds.")
                                .withStyle(ChatFormatting.YELLOW))
        };
        for (Component line : lines) {
            guiGraphics.drawCenteredString(this.font, line, centerX, textY, -1);
            textY += 16;
        }
    }

    private void writeAckFile() {
        try {
            File ackFile = new File(Minecraft.getInstance().gameDirectory, WARNING_ACK_FILE);
            Files.writeString(ackFile.toPath(), "acknowledged", StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.error("Failed to write acknowledgement file", e);
        }
    }

    public static boolean hasAcknowledged() {
        File ackFile = new File(Minecraft.getInstance().gameDirectory, WARNING_ACK_FILE);
        return ackFile.exists();
    }
}
