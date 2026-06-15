/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.network.chat.Component
 */
package com.v0id.vomod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;

public class AcknowledgedScreen
extends Screen {
    private long screenOpenTime = 0L;

    public AcknowledgedScreen() {
        super((Component)Component.literal((String)""));
    }

    protected void init() {
        this.screenOpenTime = System.currentTimeMillis();
        this.clearWidgets();
        this.addRenderableWidget(Button.builder((Component)Component.literal((String)""), btn -> {}).bounds(0, 0, 0, 0).build());
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        long elapsed = System.currentTimeMillis() - this.screenOpenTime;
        guiGraphics.fill(0, 0, this.width, this.height, -16777216);
        int centerX = this.width / 2;
        int centerY = this.height / 2;
        if (elapsed < 2000L) {
            guiGraphics.drawCenteredString(this.font, (Component)Component.literal((String)"\u00a77Enjoy the experience, then!"), centerX, centerY, -1);
        } else {
            this.minecraft.setScreen((Screen)new TitleScreen());
        }
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
    }
}

