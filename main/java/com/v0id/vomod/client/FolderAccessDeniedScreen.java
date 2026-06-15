package com.v0id.vomod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class FolderAccessDeniedScreen extends Screen {
    private boolean glitched = false;
    private int glitchTimer = 0;

    public FolderAccessDeniedScreen() {
        super(Component.literal("Folder Access Denied"));
    }

    @Override
    protected void init() {
        super.init();
        int btnWidth = 100;
        int btnHeight = 20;
        int startX = this.width / 2 - btnWidth - 5;
        int startY = this.height / 2 + 30;

        this.addRenderableWidget(Button.builder(Component.literal("Try again"), button -> {
            this.glitched = true;
            this.glitchTimer = 60; 
        }).bounds(startX, startY, btnWidth, btnHeight).build());

        this.addRenderableWidget(Button.builder(Component.literal("Cancel"), button -> {
            this.minecraft.setScreen(null);
        }).bounds(startX + btnWidth + 10, startY, btnWidth, btnHeight).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (this.glitched) {
            this.glitchTimer--;
            if (this.glitchTimer <= 0) {
                this.minecraft.setScreen(null);
                return;
            }
        }

        
        int frameW = 350;
        int frameH = 150;
        int frameX = (this.width - frameW) / 2;
        int frameY = (this.height - frameH) / 2;
        
        guiGraphics.fill(frameX, frameY, frameX + frameW, frameY + frameH, 0xFFF0F0F0); 
        guiGraphics.fill(frameX, frameY, frameX + frameW, frameY + 25, 0xFFFFFFFF); 
        guiGraphics.fill(frameX, frameY, frameX + frameW, frameY + 1, 0xFF000000); 
        guiGraphics.fill(frameX, frameY + frameH - 1, frameX + frameW, frameY + frameH, 0xFF000000); 
        guiGraphics.fill(frameX, frameY, frameX + 1, frameY + frameH, 0xFF000000); 
        guiGraphics.fill(frameX + frameW - 1, frameY, frameX + frameW, frameY + frameH, 0xFF000000); 

        guiGraphics.drawString(this.font, "Folder Access Denied", frameX + 10, frameY + 8, 0xFF000000, false);

        if (this.glitched) {
            String glitchText = "";
            guiGraphics.drawString(this.font, glitchText, frameX + 10, frameY + 50, 0xFFFF0000, true);
        } else {
            guiGraphics.drawString(this.font, "You need permission to perform this action.", frameX + 10, frameY + 50, 0xFF000000, false);
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
