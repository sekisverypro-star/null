package com.v0id.vomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class MemoryScreen extends Screen {
    private static final ResourceLocation JUNGLE_HOUSE = ResourceLocation.fromNamespaceAndPath("nullmod", "textures/gui/memory_jungle_house.png");

    public MemoryScreen() {
        super(Component.literal("Memory"));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.fill(0, 0, this.width, this.height, 0xCC000000);
        
        int width = this.width;
        int height = this.height;
        
        
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        guiGraphics.blit(JUNGLE_HOUSE, width / 2 - 128, height / 2 - 96, 0, 0, 256, 150, 256, 150);
        
        
        guiGraphics.drawCenteredString(this.font, "Hello", width / 2, height / 2 + 70, 0xFFFFFFFF);
        
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
