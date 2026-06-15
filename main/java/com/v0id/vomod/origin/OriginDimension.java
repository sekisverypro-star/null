/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.portal.DimensionTransition
 *  net.minecraft.world.phys.Vec3
 *  net.neoforged.bus.api.IEventBus
 */
package com.v0id.vomod.origin;

import com.v0id.vomod.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;

public class OriginDimension {
    public static final ResourceKey<Level> ORIGIN_LEVEL_KEY = ResourceKey.create((ResourceKey)Registries.DIMENSION, (ResourceLocation)ResourceLocation.fromNamespaceAndPath((String)"nullmod", (String)"origin"));

    public static void register(IEventBus bus) {
    }

    public static void forceSetupArena(ServerLevel level) {
        int radius = 50;
        int baseY = 150;
        int wallHeight = 30;

        
        for (int x = -radius - 5; x <= radius + 5; ++x) {
            for (int z = -radius - 5; z <= radius + 5; ++z) {
                for (int y = baseY - 5; y <= baseY + wallHeight + 5; ++y) {
                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                }
            }
        }

        
        for (int z = radius; z <= 155; ++z) {
            for (int x = -5; x <= 5; ++x) {
                for (int y = baseY - 3; y <= baseY + 8; ++y) {
                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                }
            }
        }

        
        for (int x = -radius - 1; x <= radius + 1; ++x) {
            for (int z = -radius - 1; z <= radius + 1; ++z) {
                double distSq = (double)x * x + (double)z * z;

                
                if (distSq <= (radius + 2) * (radius + 2)) {
                    level.setBlockAndUpdate(new BlockPos(x, baseY - 3, z), Blocks.BEDROCK.defaultBlockState());
                }

                if (distSq <= radius * radius) {
                    
                    for (int y = baseY - 2; y < baseY; ++y) {
                        if (distSq > (radius - 2) * (radius - 2)) {
                            level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.WHITE_CONCRETE.defaultBlockState());
                        }
                    }

                    
                    if (distSq > (radius - 2) * (radius - 2)) {
                        
                        level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                    } else if (distSq <= 9) {
                        
                        if (x == 0 && z == 0) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.CHISELED_QUARTZ_BLOCK.defaultBlockState());
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        }
                    } else if (distSq < 25) {
                        
                        if (level.random.nextFloat() < 0.55f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        }
                    } else if (distSq < 100) {
                        
                        int hash = Math.abs(x * 31 + z * 17);
                        if (hash % 9 < 2) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        } else if ((x + z) % 3 == 0) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                        }
                    } else {
                        
                        float r = level.random.nextFloat();
                        if ((x + z) % 8 == 0 || (x - z) % 8 == 0) {
                            
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), r < 0.4f
                                    ? ModBlocks.CORRUPT_BLOCK.get().defaultBlockState()
                                    : Blocks.BLACK_CONCRETE.defaultBlockState());
                        } else if (r < 0.38f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                        } else if (r < 0.55f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.QUARTZ_BRICKS.defaultBlockState());
                        } else if (r < 0.68f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.CALCITE.defaultBlockState());
                        } else if (r < 0.78f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        } else if (r < 0.88f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.BONE_BLOCK.defaultBlockState());
                        } else if (r < 0.95f) {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                            
                            if (level.random.nextFloat() < 0.15f) {
                                level.setBlockAndUpdate(new BlockPos(x, baseY + 1, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                            }
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.BLACK_CONCRETE.defaultBlockState());
                        }
                    }

                    
                    level.setBlockAndUpdate(new BlockPos(x, baseY + wallHeight + 1, z), Blocks.BARRIER.defaultBlockState());

                } else if (distSq <= (radius + 2) * (radius + 2) && distSq > radius * radius) {
                    
                    for (int y = baseY - 2; y <= baseY + wallHeight; ++y) {
                        if (y <= baseY + 8) {
                            if (y < baseY) {
                                level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                            } else {
                                if ((x + z) % 5 == 0) {
                                    level.setBlockAndUpdate(new BlockPos(x, y, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                                } else if (y == baseY + 8) {
                                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.BLACK_CONCRETE.defaultBlockState());
                                } else if ((x + z) % 7 == 0) {
                                    level.setBlockAndUpdate(new BlockPos(x, y, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                                } else {
                                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                                }
                            }
                        } else {
                            level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.BARRIER.defaultBlockState());
                        }
                    }
                }
            }
        }

        
        int[] diagCoords = {-22, 22};
        for (int px : diagCoords) {
            for (int pz : diagCoords) {
                
                for (int dx = -1; dx <= 1; ++dx) {
                    for (int dz = -1; dz <= 1; ++dz) {
                        level.setBlockAndUpdate(new BlockPos(px + dx, baseY + 1, pz + dz), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                    }
                }
                
                for (int y = baseY + 2; y <= baseY + 15; ++y) {
                    for (int dx = -1; dx <= 1; ++dx) {
                        for (int dz = -1; dz <= 1; ++dz) {
                            BlockPos pos = new BlockPos(px + dx, y, pz + dz);
                            if (dx == 0 && dz == 0) {
                                level.setBlockAndUpdate(pos, Blocks.BONE_BLOCK.defaultBlockState());
                            } else if (Math.abs(dx) + Math.abs(dz) == 1) {
                                if (y == baseY + 5 || y == baseY + 10) {
                                    level.setBlockAndUpdate(pos, ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                                } else if (level.random.nextFloat() < 0.2f) {
                                    level.setBlockAndUpdate(pos, ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                                } else {
                                    level.setBlockAndUpdate(pos, Blocks.SMOOTH_QUARTZ.defaultBlockState());
                                }
                            } else {
                                
                                if (y >= baseY + 4 && y <= baseY + 13) {
                                    level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                                } else {
                                    level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                                }
                            }
                        }
                    }
                }
                
                for (int dx = -1; dx <= 1; ++dx) {
                    for (int dz = -1; dz <= 1; ++dz) {
                        level.setBlockAndUpdate(new BlockPos(px + dx, baseY + 16, pz + dz),
                                dx == 0 && dz == 0
                                        ? ModBlocks.CORRUPT_BLOCK.get().defaultBlockState()
                                        : ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                    }
                }
            }
        }

        
        int[][] cardinalPillars = {{0, 30}, {-30, 0}, {30, 0}};
        for (int[] coord : cardinalPillars) {
            int px = coord[0], pz = coord[1];
            for (int dx = -1; dx <= 1; ++dx)
                for (int dz = -1; dz <= 1; ++dz)
                    for (int y = baseY + 1; y <= baseY + 15; ++y)
                        level.setBlockAndUpdate(new BlockPos(px + dx, y, pz + dz), Blocks.AIR.defaultBlockState());

            for (int dx = -1; dx <= 1; ++dx)
                for (int dz = -1; dz <= 1; ++dz)
                    level.setBlockAndUpdate(new BlockPos(px + dx, baseY + 1, pz + dz), Blocks.SMOOTH_QUARTZ.defaultBlockState());

            for (int y = baseY + 2; y <= baseY + 12; ++y) {
                for (int dx = -1; dx <= 1; ++dx) {
                    for (int dz = -1; dz <= 1; ++dz) {
                        BlockPos pos = new BlockPos(px + dx, y, pz + dz);
                        if (dx == 0 && dz == 0) {
                            level.setBlockAndUpdate(pos, ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        } else {
                            level.setBlockAndUpdate(pos, level.random.nextFloat() < 0.4f
                                    ? ModBlocks.CORRUPT_BLOCK.get().defaultBlockState()
                                    : Blocks.BONE_BLOCK.defaultBlockState());
                        }
                    }
                }
            }
            level.setBlockAndUpdate(new BlockPos(px, baseY + 13, pz), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
            level.setBlockAndUpdate(new BlockPos(px, baseY + 14, pz), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
            for (int dx = -1; dx <= 1; ++dx)
                for (int dz = -1; dz <= 1; ++dz)
                    if (dx != 0 || dz != 0)
                        level.setBlockAndUpdate(new BlockPos(px + dx, baseY + 13, pz + dz), Blocks.BONE_BLOCK.defaultBlockState());
        }

        
        for (int i = 0; i < 18; i++) {
            double angle = level.random.nextDouble() * Math.PI * 2.0;
            double dist  = 8.0 + level.random.nextDouble() * 32.0;
            int bx = (int) Math.floor(Math.cos(angle) * dist);
            int bz = (int) Math.floor(Math.sin(angle) * dist);
            int by = baseY + level.random.nextInt(2);
            int r  = 2 + level.random.nextInt(3);
            for (int dx = -r; dx <= r; ++dx) {
                for (int dy = -r; dy <= r; ++dy) {
                    for (int dz = -r; dz <= r; ++dz) {
                        if (dx * dx + dy * dy + dz * dz <= r * r) {
                            int tx = bx + dx, ty = by + dy, tz = bz + dz;
                            double cSq = (double)tx * tx + (double)tz * tz;
                            if (cSq < (radius - 2) * (radius - 2) && ty >= baseY) {
                                level.setBlockAndUpdate(new BlockPos(tx, ty, tz), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                            }
                        }
                    }
                }
            }
        }

        
        for (int z = radius; z <= 150; ++z) {
            for (int x = -3; x <= 3; ++x) {
                for (int y = baseY - 2; y < baseY; ++y) {
                    level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                }
                
                if (x == 0) {
                    level.setBlockAndUpdate(new BlockPos(x, baseY, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                } else if (Math.abs(x) == 1) {
                    level.setBlockAndUpdate(new BlockPos(x, baseY, z), z % 4 == 0
                            ? ModBlocks.CORRUPT_BLOCK.get().defaultBlockState()
                            : Blocks.SMOOTH_QUARTZ.defaultBlockState());
                } else {
                    level.setBlockAndUpdate(new BlockPos(x, baseY, z), Blocks.QUARTZ_BRICKS.defaultBlockState());
                }
                level.setBlockAndUpdate(new BlockPos(x, baseY + 5, z), Blocks.BARRIER.defaultBlockState());
                
                if (x == -3 || x == 3) {
                    for (int y = baseY + 1; y <= baseY + 4; ++y) {
                        if (z % 5 == 0) {
                            level.setBlockAndUpdate(new BlockPos(x, y, z), y == baseY + 2
                                    ? ModBlocks.CORRUPT_BLOCK.get().defaultBlockState()
                                    : Blocks.SMOOTH_QUARTZ.defaultBlockState());
                        } else {
                            if (y == baseY + 2 && z % 10 == 0) {
                                level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                            } else if (level.random.nextFloat() < 0.08f) {
                                level.setBlockAndUpdate(new BlockPos(x, y, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                            } else {
                                level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                            }
                        }
                    }
                } else {
                    for (int y = baseY + 1; y <= baseY + 4; ++y) {
                        level.setBlockAndUpdate(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState());
                    }
                    if (z % 5 == 0 && Math.abs(x) == 2) {
                        level.setBlockAndUpdate(new BlockPos(x, baseY + 4, z), ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                    }
                    if (x == 0 && z % 8 == 4) {
                        level.setBlockAndUpdate(new BlockPos(x, baseY + 4, z), Blocks.AIR.defaultBlockState());
                        level.setBlockAndUpdate(new BlockPos(x, baseY + 3, z), Blocks.AIR.defaultBlockState());
                        level.setBlockAndUpdate(new BlockPos(x, baseY + 2, z), Blocks.AIR.defaultBlockState());
                    }
                    level.setBlockAndUpdate(new BlockPos(x, baseY - 3, z), Blocks.BEDROCK.defaultBlockState());
                }
            }
        }

        
        for (int x = -3; x <= 3; ++x) {
            for (int y = baseY - 3; y <= baseY + 5; ++y) {
                level.setBlockAndUpdate(new BlockPos(x, y, 151), Blocks.SMOOTH_QUARTZ.defaultBlockState());
                level.setBlockAndUpdate(new BlockPos(x, y, 152), Blocks.BARRIER.defaultBlockState());
            }
        }

        level.getWorldBorder().setCenter(0.5, 0.5);
        level.getWorldBorder().setSize((double)(radius * 2));

        
        for (int cy = 151; cy <= 158; cy++) {
            level.setBlockAndUpdate(new BlockPos(0, cy, 0), Blocks.AIR.defaultBlockState());
        }
    }


    public static void teleportToOrigin(ServerPlayer player) {
        if (player == null || player.getServer() == null) {
            return;
        }
        MinecraftServer server = player.getServer();
        ServerLevel targetLevel = server.getLevel(ORIGIN_LEVEL_KEY);
        if (targetLevel == null) {
            player.sendSystemMessage((Component)Component.literal((String)"\u00a7cFailed to access Origin dimension!"));
            System.out.println("[OriginDimension] Origin dimension not found! Key: " + String.valueOf(ORIGIN_LEVEL_KEY));
            return;
        }
        player.changeDimension(new DimensionTransition(targetLevel, new Vec3(0.5, 151.0, 145.0), Vec3.ZERO, 180.0f, player.getXRot(), DimensionTransition.DO_NOTHING));
    }

    public static ServerLevel getOriginLevel(MinecraftServer server) {
        if (server == null) {
            return null;
        }
        return server.getLevel(ORIGIN_LEVEL_KEY);
    }
}

