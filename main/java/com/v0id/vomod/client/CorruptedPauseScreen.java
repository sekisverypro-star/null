package com.v0id.vomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;

public class CorruptedPauseScreen extends Screen {
    private long startTime;
    private static final long DURATION = 1000L; 
    private boolean soundPlayed = false;

    public CorruptedPauseScreen() {
        super(Component.literal(""));
        this.startTime = System.currentTimeMillis();
    }

    @Override
    protected void init() {
        super.init();
        if (!soundPlayed && Minecraft.getInstance().level != null) {
            Minecraft.getInstance().level.playSound(null, Minecraft.getInstance().player.getX(), Minecraft.getInstance().player.getY(), Minecraft.getInstance().player.getZ(), SoundEvents.AMBIENT_CAVE, net.minecraft.sounds.SoundSource.MASTER, 1.0f, 1.0f);
            soundPlayed = true;
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        
        guiGraphics.fill(0, 0, this.width, this.height, 0xFF000000);
        
        
        String text = "\u2588\u2588\u2588\u2588 \u263B \u2588\u2588\u2588\u2588";
        guiGraphics.drawCenteredString(this.font, text, this.width / 2, this.height / 2, 0xFFFFFFFF);

        if (System.currentTimeMillis() - this.startTime > DURATION) {
            this.onClose();
        }
    }

    @Override
    public void onClose() {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player != null) {
            
            float randomYaw = player.getRandom().nextFloat() * 360.0f;
            player.setYRot(randomYaw);
            player.setXRot(0.0f);
        }
        mc.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
