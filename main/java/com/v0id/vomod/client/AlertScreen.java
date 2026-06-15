/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 */
package com.v0id.vomod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AlertScreen
extends Screen {
    private final String message;
    private long openTime;
    private static final long DISPLAY_DURATION = 5000L;

    public AlertScreen(String message) {
        super((Component)Component.literal((String)"System32"));
        this.message = message;
    }

    protected void init() {
        super.init();
        this.openTime = System.currentTimeMillis();
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        long elapsed = System.currentTimeMillis() - this.openTime;
        float alpha = 1.0f;
        if (elapsed < 500L) {
            alpha = (float)elapsed / 500.0f;
        } else if (elapsed > 4500L) {
            alpha = (float)(5000L - elapsed) / 500.0f;
        }
        int a = (int)(alpha * 255.0f);
        guiGraphics.fill(0, 0, this.width, this.height, a / 2 << 24);
        guiGraphics.fill(10, 10, this.width - 10, this.height - 10, a / 3 << 24 | 0xFF0000);
        guiGraphics.drawCenteredString(this.font, "System32", this.width / 2, this.height / 2 - 60, 0xFFFFFFFF | a << 24);
        String fullMessage = "print(\".--. .-. .. -. - / ... . . / -.-- --- ..- .-. / ..-. .- - . / .--. .-. .. -. -./ -.-- --- ..- .-. / ..-. .- - . / ... . . / .--. .-. .. -. -./ -.-- --- ..- .-. / ..-. .- - . / .--. .-. .. -.\")";
        int y = this.height / 2 - 30;
        int maxWidth = this.width - 100;
        String[] words = fullMessage.split(" ");
        StringBuilder line = new StringBuilder();
        for (String word : words) {
            if (this.font.width(line.toString() + word) > maxWidth) {
                guiGraphics.drawCenteredString(this.font, line.toString(), this.width / 2, y, 0xFFFF0000 | a << 24);
                y += 15;
                line = new StringBuilder(word + " ");
                continue;
            }
            line.append(word).append(" ");
        }
        if (line.length() > 0) {
            guiGraphics.drawCenteredString(this.font, line.toString(), this.width / 2, y, 0xFFFF0000 | a << 24);
        }
        guiGraphics.drawCenteredString(this.font, "Ok", this.width / 2, this.height - 50, 0xFF888888 | a << 24);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        if (elapsed > 5000L) {
            this.onClose();
        }
    }
}

