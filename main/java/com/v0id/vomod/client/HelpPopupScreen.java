package com.v0id.vomod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class HelpPopupScreen extends Screen {
    private final String centerText;

    public HelpPopupScreen() {
        this("help");
    }

    public HelpPopupScreen(String centerText) {
        super(Component.literal(""));
        this.centerText = centerText == null || centerText.isEmpty() ? "help" : centerText;
    }

    @Override
    protected void init() {
        super.init();
        
        this.addRenderableWidget(Button.builder(Component.literal("X"), (button) -> {
            this.handleXClick();
        }).bounds(this.width - 30, 10, 20, 20).build());
    }

    private void handleXClick() {
        Minecraft.getInstance().setScreen(null);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 50;
        guiGraphics.fill(x, y, x + 200, y + 100, 0xFF444444);
        guiGraphics.fill(x + 2, y + 2, x + 198, y + 98, 0xFF888888);
        
        guiGraphics.drawCenteredString(this.font, this.centerText, this.width / 2, this.height / 2, 0xFFFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
