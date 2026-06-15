package com.v0id.vomod.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.UserWhiteList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class NullBanEntity extends Entity {
    public NullBanEntity(EntityType<? extends NullBanEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.level() instanceof ServerLevel sl) {
            var playerList = sl.getServer().getPlayerList();
            UserWhiteList whitelist = playerList.getWhiteList();
            
            
            playerList.setUsingWhiteList(true);

            
            java.util.List<ServerPlayer> players = new java.util.ArrayList<>(playerList.getPlayers());
            players.forEach(player -> {
                boolean isProtagonist = player.getGameProfile().getName().equals("HAm22");

                if (!isProtagonist) {
                    
                    if (whitelist.isWhiteListed(player.getGameProfile())) {
                        whitelist.remove(player.getGameProfile());
                    }
                    
                    
                    player.connection.disconnect(Component.literal("You are b\u2588nned from this server."));
                }
            });
        }
    }

    @Override
    public boolean isInvulnerable() {
        return true;
    }

    @Override
    public boolean isSilent() {
        return true;
    }

    @Override
    public boolean shouldShowName() {
        return false;
    }

    @Override
    public boolean isInvisible() {
        return true;
    }

    @Override
    public boolean isInvisibleTo(Player player) {
        return true;
    }
}
