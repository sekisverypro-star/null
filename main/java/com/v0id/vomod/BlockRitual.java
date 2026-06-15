/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package com.v0id.vomod;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BlockRitual
extends Block {
    public BlockRitual() {
        super(BlockBehaviour.Properties.of().strength(-1.0f, 3600000.0f).lightLevel(state -> 15));
    }
}

