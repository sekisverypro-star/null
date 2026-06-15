package com.v0id.vomod.entity;

import com.v0id.vomod.BossfightSequence;
import com.v0id.vomod.ModEntities;
import com.v0id.vomod.ModSounds;
import com.v0id.vomod.NullLogic;
import com.v0id.vomod.entity.NullHorrorEntity;
import com.v0id.vomod.entity.NullStalkerEntity;
import com.v0id.vomod.entity.NullWatcherEntity;
import com.v0id.vomod.entity.NullWitnessEntity;
import java.util.Random;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.Mob;

import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullOriginBoss extends Mob implements GeoEntity {

    
    
    
    private static final EntityDataAccessor<Integer> BOSS_STATE =
            SynchedEntityData.defineId(NullOriginBoss.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Boolean> MONOLOGUE_PLAYING =
            SynchedEntityData.defineId(NullOriginBoss.class, EntityDataSerializers.BOOLEAN);

    public enum AttackState {
        IDLE, SLAM, MELEE, PROJECTILE, BARRAGE, YOINK, PHASE0, PHASE1_INTRO
    }

    public AttackState getCurrentState() {
        return AttackState.values()[this.entityData.get(BOSS_STATE)];
    }

    public void setCurrentState(AttackState state) {
        this.entityData.set(BOSS_STATE, state.ordinal());
    }

    public boolean isMonologuePlaying() {
        return this.entityData.get(MONOLOGUE_PLAYING);
    }

    public void setMonologuePlaying(boolean playing) {
        this.entityData.set(MONOLOGUE_PLAYING, playing);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(BOSS_STATE, AttackState.PHASE0.ordinal());
        builder.define(MONOLOGUE_PLAYING, false);
    }

    
    
    
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, event -> {
            AttackState state = getCurrentState();
            
            if (state == AttackState.PHASE0) {
                event.getController().setAnimation(RawAnimation.begin().thenLoop("BEFOREphase1idlephase0idle"));
            } else if (state == AttackState.PHASE1_INTRO) {
                event.getController().setAnimation(RawAnimation.begin().thenPlayAndHold("phase1intro"));
            } else if (state == AttackState.SLAM) {
                event.getController().setAnimation(RawAnimation.begin().thenPlay("slam"));
            } else if (state == AttackState.MELEE) {
                event.getController().setAnimation(RawAnimation.begin().thenPlay("meelehit"));
            } else if (state == AttackState.BARRAGE) {
                event.getController().setAnimation(RawAnimation.begin().thenPlay("barragehit"));
            } else if (state == AttackState.YOINK) {
                event.getController().setAnimation(RawAnimation.begin().thenPlay("yoink"));
            } else if (event.isMoving() && state == AttackState.IDLE) {
                event.getController().setAnimation(RawAnimation.begin().thenLoop("phase1walk"));
            } else {
                event.getController().setAnimation(RawAnimation.begin().thenLoop("idleloop"));
            }
            return PlayState.CONTINUE;
        }));
    }

    
    
    
    private final Random RANDOM = new Random();
    private final ServerBossEvent bossEvent;
    private ServerPlayer targetedPlayer = null;

    
    private boolean bossfightStarted = false;
    private boolean phaseTwo = false;
    private boolean phaseThree = false;
    private boolean phase3MonologuePlaying = false;
    private int phase3MonologueTimer = 0;
    private boolean phase3FloodDone = false;
    private boolean midPhaseShadesSpawned = false;

    
    private int activeAttackTimer = 0;
    private int slamCooldown = 60;
    private int meleeCooldown = 20;
    private int projectileCooldown = 40;
    private int barrageCooldown = 120;
    private int gravityWellCooldown = 200;

    
    private int teleportCooldown = 0;
    private int lightningCooldown = 60;
    private int lightningStrikeTimer = 0;
    private int minionSpawnCooldown = 150;

    
    private int introTimer = 0;

    
    
    
    public NullOriginBoss(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
        this.bossEvent = new ServerBossEvent(
                Component.literal("Origin"),
                BossEvent.BossBarColor.PURPLE,
                BossEvent.BossBarOverlay.PROGRESS);
        this.bossEvent.setDarkenScreen(true);
        this.setNoGravity(true);
        this.setPersistenceRequired(); 
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 500.0)
                .add(Attributes.MOVEMENT_SPEED, 0.55)
                .add(Attributes.FOLLOW_RANGE, 512.0);
    }

    @Override
    protected AABB makeBoundingBox() {
        return new AABB(
                this.getX() - 2.0, this.getY(), this.getZ() - 2.0,
                this.getX() + 2.0, this.getY() + 6.0, this.getZ() + 2.0);
    }

    
    
    
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    
    
    
    @Override
    public void tick() {
        super.tick();

        
        if (this.level().isClientSide) {
            this.spawnParticles();
            return;
        }

        

        
        if (!bossfightStarted && this.getCurrentState() == AttackState.PHASE0) {
            this.setDeltaMovement(0, 0, 0);
            this.teleportTo(0.5, 151.0, 0.5);
            this.setYRot(180.0f); 

            if (this.tickCount > 100) {
                ServerPlayer nearest = this.getNearestPlayer();
                if (nearest != null && nearest.getZ() < 50.0) {
                    
                    this.setCurrentState(AttackState.PHASE1_INTRO);
                    this.introTimer = 0;
                    this.playSound(ModSounds.ORIGIN_POEM_AUDIO.get(), 3.0F, 1.0F);
                }
            }
            return;
        }

        
        if (!bossfightStarted && this.getCurrentState() == AttackState.PHASE1_INTRO) {
            this.setDeltaMovement(0, 0, 0);
            this.teleportTo(0.5, 151.0, 0.5);

            introTimer++;
            
            this.targetedPlayer = this.getNearestPlayer();
            if (this.targetedPlayer != null) {
                this.targetedPlayer.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 2, 255, false, false, false));
                this.targetedPlayer.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.JUMP, 2, 250, false, false, false));
                
                
                float targetYaw = (float) (Math.atan2(this.targetedPlayer.getZ() - this.getZ(), this.targetedPlayer.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
                float currentYaw = this.getYRot();
                this.setYRot(currentYaw + net.minecraft.util.Mth.wrapDegrees(targetYaw - currentYaw) * 0.02f);
            }
            
            if (introTimer > 720) {
                bossfightStarted = true;
                this.setCurrentState(AttackState.IDLE);
                ServerLevel serverLevel = (ServerLevel) this.level();
                com.v0id.vomod.origin.OriginMusicScheduler.startPhase1Loop(serverLevel);

                
                for (int x = -3; x <= 3; x++) {
                    for (int y = 151; y <= 155; y++) {
                        serverLevel.setBlockAndUpdate(new net.minecraft.core.BlockPos(x, y, 50), net.minecraft.world.level.block.Blocks.OBSIDIAN.defaultBlockState());
                    }
                }
            }
            return;
        }

        
        ServerLevel serverLevel = (ServerLevel) this.level();

        
        this.targetedPlayer = this.getNearestPlayer();
        if (this.targetedPlayer == null) return;

        
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

        
        if (this.tickCount % 5 == 0) {
            net.minecraft.world.entity.AreaEffectCloud trail = new net.minecraft.world.entity.AreaEffectCloud(
                    this.level(), this.getX(), this.getY(), this.getZ());
            trail.setOwner(this);
            trail.setRadius(1.5f);
            trail.setDuration(100);
            trail.setWaitTime(0);
            trail.setRadiusPerTick(0);
            trail.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
            trail.setParticle(ParticleTypes.SQUID_INK);
            this.level().addFreshEntity(trail);
        }

        
        double dist = this.distanceTo((Entity) this.targetedPlayer);
        float targetYaw = (float) (Math.atan2(
                this.targetedPlayer.getZ() - this.getZ(),
                this.targetedPlayer.getX() - this.getX()) * 180.0 / Math.PI) - 90.0f;
        float lerpedYaw = this.getYRot() + net.minecraft.util.Mth.wrapDegrees(targetYaw - this.getYRot()) * 0.15f;
        this.setYRot(lerpedYaw);
        this.yRotO = lerpedYaw;
        this.yBodyRot = lerpedYaw;
        this.yHeadRot = lerpedYaw;

        
        if (!phaseTwo && this.getHealth() <= this.getMaxHealth() * 0.5f) {
            phaseTwo = true;
        }

        if (!phaseThree && this.getHealth() <= this.getMaxHealth() * 0.15f) {
            phaseThree = true;
            
            for (ServerPlayer player : serverLevel.players()) {
                player.connection.send(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ModSounds.ORIGIN_MUSIC.getId(), net.minecraft.sounds.SoundSource.HOSTILE));
            }

            phase3MonologuePlaying = true;
            this.setMonologuePlaying(true);
            phase3MonologueTimer = 0;
            this.setCurrentState(AttackState.IDLE);
            this.activeAttackTimer = 0;
            
            this.playSound(ModSounds.ORIGIN_PHASE3_MONOLOGUE.get(), 3.0F, 1.0F);
        }

        
        if (phaseThree && phase3MonologuePlaying) {
            phase3MonologueTimer++;
            if (phase3MonologueTimer > 160) {
                phase3MonologuePlaying = false;
                this.setMonologuePlaying(false);
                com.v0id.vomod.origin.OriginMusicScheduler.startPhase2Loop(serverLevel);
                if (!phase3FloodDone) {
                    this.spawnPhaseThreeFlood(serverLevel);
                    phase3FloodDone = true;
                }
            }
            return;
        }

        
        if (phaseTwo && !midPhaseShadesSpawned) {
            this.spawnMidPhaseShades(serverLevel);
            midPhaseShadesSpawned = true;
        }

        
        if (teleportCooldown <= 0) {
            this.teleportBehindPlayer(serverLevel);
            teleportCooldown = phaseThree ? 15 + RANDOM.nextInt(15) : (phaseTwo ? 40 + RANDOM.nextInt(20) : 180 + RANDOM.nextInt(60));
        } else {
            teleportCooldown--;
        }

        
        if (lightningCooldown <= 0) {
            lightningStrikeTimer = 4;
            lightningCooldown = phaseThree ? 12 + RANDOM.nextInt(12) : (phaseTwo ? 30 + RANDOM.nextInt(20) : 100 + RANDOM.nextInt(60));
        } else {
            lightningCooldown--;
        }
        if (lightningStrikeTimer > 0) {
            lightningStrikeTimer--;
            if (lightningStrikeTimer == 0) {
                this.executeLightningStrike(serverLevel);
            }
        }

        
        if (minionSpawnCooldown <= 0) {
            this.spawnMinions(serverLevel);
            minionSpawnCooldown = phaseThree ? 80 : (phaseTwo ? 200 : 300);
        } else {
            minionSpawnCooldown--;
        }

        
        if (phaseThree && this.tickCount % 10 == 0) {
            this.corruptRandomFloorTiles(serverLevel);
        }

        
        if (phaseThree && this.tickCount % 80 == 0 && this.targetedPlayer != null) {
            double px = this.targetedPlayer.getX() + (RANDOM.nextDouble() - 0.5) * 4.0;
            double pz = this.targetedPlayer.getZ() + (RANDOM.nextDouble() - 0.5) * 4.0;
            if (px * px + pz * pz < 48 * 48) {
                this.targetedPlayer.teleportTo(px, this.targetedPlayer.getY(), pz);
                this.targetedPlayer.playNotifySound(net.minecraft.sounds.SoundEvents.CHORUS_FRUIT_TELEPORT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }

        
        if (this.getCurrentState() != AttackState.IDLE) {
            activeAttackTimer--;
            
            if (activeAttackTimer == 0) {
                AttackState cur = this.getCurrentState();
                if (cur == AttackState.SLAM)       this.resolveSlam(serverLevel);
                else if (cur == AttackState.MELEE)      this.resolveMelee(serverLevel);
                else if (cur == AttackState.PROJECTILE) this.resolveProjectile(serverLevel);
                else if (cur == AttackState.BARRAGE)    this.resolveBarrage(serverLevel);
                else if (cur == AttackState.YOINK)      this.executeGravityWell(serverLevel);
                this.setCurrentState(AttackState.IDLE);
            }
            
            this.setDeltaMovement(new Vec3(0.0, this.getDeltaMovement().y, 0.0));
            return;
        }

        
        slamCooldown--;
        meleeCooldown--;
        projectileCooldown--;
        gravityWellCooldown--;
        if (phaseTwo) barrageCooldown--;

        
        if (slamCooldown <= 0 && dist < 16.0) {
            this.setCurrentState(AttackState.SLAM);
            activeAttackTimer = 40;
            this.playSound(net.minecraft.sounds.SoundEvents.WARDEN_ROAR, 2.0f, 0.5f);
            slamCooldown = 180 + RANDOM.nextInt(80);
        } else if (meleeCooldown <= 0 && dist < 10.0) {
            this.setCurrentState(AttackState.MELEE);
            activeAttackTimer = 20;
            this.playSound(net.minecraft.sounds.SoundEvents.PLAYER_ATTACK_SWEEP, 1.5f, 0.8f);
            meleeCooldown = 60 + RANDOM.nextInt(40);
        } else if (projectileCooldown <= 0) {
            this.setCurrentState(AttackState.PROJECTILE);
            activeAttackTimer = 40;
            this.playSound(net.minecraft.sounds.SoundEvents.EVOKER_CAST_SPELL, 1.5f, 1.0f);
            projectileCooldown = 120 + RANDOM.nextInt(80);
        } else if (phaseTwo && barrageCooldown <= 0 && dist < 20.0) {
            this.setCurrentState(AttackState.BARRAGE);
            activeAttackTimer = 30;
            this.playSound(net.minecraft.sounds.SoundEvents.WITHER_SHOOT, 2.0f, 0.5f);
            barrageCooldown = 250 + RANDOM.nextInt(100);
        } else if (phaseTwo && gravityWellCooldown <= 0) {
            this.setCurrentState(AttackState.YOINK);
            activeAttackTimer = 40;
            this.playSound(net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL, 2.0f, 0.8f);
            gravityWellCooldown = 400 + RANDOM.nextInt(200);
        }

        
        if (dist > 8.0) {
            Vec3 dir = new Vec3(
                    this.targetedPlayer.getX() - this.getX(), 0.0,
                    this.targetedPlayer.getZ() - this.getZ())
                    .normalize().scale(0.15);
            this.setDeltaMovement(new Vec3(dir.x, this.getDeltaMovement().y, dir.z));
            this.move(MoverType.SELF, this.getDeltaMovement());
        } else {
            this.setDeltaMovement(new Vec3(0.0, this.getDeltaMovement().y, 0.0));
        }
    }

    private void performTickLogic() {     }

    
    
    
    private void resolveSlam(ServerLevel level) {
        if (targetedPlayer == null) return;
        level.sendParticles(ParticleTypes.EXPLOSION, this.getX(), this.getY(), this.getZ(), 8, 2, 0, 2, 0.05);
        NullOriginShockwave wave = new NullOriginShockwave(level, this.getX(), this.getY(), this.getZ());
        level.addFreshEntity(wave);

        
        net.minecraft.core.BlockPos slamCenter = new net.minecraft.core.BlockPos((int)Math.floor(this.getX()), 150, (int)Math.floor(this.getZ()));
        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -5; dz <= 5; dz++) {
                if (dx * dx + dz * dz <= 25) {
                    net.minecraft.core.BlockPos pos = slamCenter.offset(dx, 0, dz);
                    if (level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.POLISHED_BLACKSTONE_BRICKS) ||
                        level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS) ||
                        level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.MAGMA_BLOCK) ||
                        level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRYING_OBSIDIAN) ||
                        level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.SOUL_SAND)) {
                        
                        level.setBlockAndUpdate(pos, com.v0id.vomod.ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                    }
                }
            }
        }
    }

    private void resolveMelee(ServerLevel level) {
        if (targetedPlayer == null) return;
        if (this.distanceTo(targetedPlayer) < 10.0) {
            targetedPlayer.hurt(level.damageSources().mobAttack(this), 14.0f);
            Vec3 kb = new Vec3(
                    targetedPlayer.getX() - this.getX(), 0.3,
                    targetedPlayer.getZ() - this.getZ()).normalize().scale(1.2);
            targetedPlayer.setDeltaMovement(kb);
            targetedPlayer.hurtMarked = true;
        }
    }

    private void resolveProjectile(ServerLevel level) {
        if (targetedPlayer == null) return;
        int count = phaseThree ? 12 : (phaseTwo ? 8 : 4);
        for (int i = 0; i < count; i++) {
            double spread = (i - count / 2.0) * (phaseThree ? 0.18 : 0.12);
            Vec3 dir = new Vec3(
                    targetedPlayer.getX() - this.getX() + spread,
                    targetedPlayer.getEyeY() - this.getEyeY(),
                    targetedPlayer.getZ() - this.getZ() + spread).normalize().scale(phaseThree ? 1.1 : 0.8);
            NullOriginProjectile proj = new NullOriginProjectile(level, this, dir);
            level.addFreshEntity(proj);
        }
        level.sendParticles(ParticleTypes.PORTAL, this.getX(), this.getEyeY(), this.getZ(), 20, 1, 1, 1, 0.2);
    }

    private void resolveBarrage(ServerLevel level) {
        int shots = 8;
        for (int i = 0; i < shots; i++) {
            double angle = (Math.PI * 2.0 / shots) * i;
            Vec3 dir = new Vec3(Math.cos(angle) * 0.8, 0.1, Math.sin(angle) * 0.8);
            NullOriginProjectile proj = new NullOriginProjectile(level, this, dir);
            level.addFreshEntity(proj);
        }
    }

    private void executeGravityWell(ServerLevel level) {
        if (targetedPlayer == null) return;
        targetedPlayer.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 100, 4));
        targetedPlayer.setDeltaMovement(targetedPlayer.getDeltaMovement().add(0, -1.0, 0));
        level.sendParticles(ParticleTypes.REVERSE_PORTAL,
                targetedPlayer.getX(), targetedPlayer.getY(), targetedPlayer.getZ(),
                100, 2, 2, 2, 0.1);
    }

    
    
    
    private void spawnMinions(ServerLevel level) {
        int count = phaseTwo ? 4 : 2;
        for (int i = 0; i < count; ++i) {
            int r = RANDOM.nextInt(3);
            spawnEntity(r == 0 ? "minion1" : r == 1 ? "minion2" : "minion3",
                    this.getX() + Math.cos(RANDOM.nextDouble() * Math.PI * 2) * (3.0 + RANDOM.nextDouble() * 3),
                    this.getY(),
                    this.getZ() + Math.sin(RANDOM.nextDouble() * Math.PI * 2) * (3.0 + RANDOM.nextDouble() * 3),
                    level);
        }
    }

    private void spawnEntity(String type, double x, double y, double z, ServerLevel level) {
        switch (type) {
            case "minion1" -> { OriginMinion1Entity e = new OriginMinion1Entity(ModEntities.ORIGIN_MINION_1.get(), level); e.setPos(x, y, z); level.addFreshEntity(e); }
            case "minion2" -> { OriginMinion2Entity e = new OriginMinion2Entity(ModEntities.ORIGIN_MINION_2.get(), level); e.setPos(x, y, z); level.addFreshEntity(e); }
            case "minion3" -> { OriginMinion3Entity e = new OriginMinion3Entity(ModEntities.ORIGIN_MINION_3.get(), level); e.setPos(x, y, z); level.addFreshEntity(e); }
        }
    }

    private void spawnMidPhaseShades(ServerLevel level) {
        for (int i = 0; i < 3; ++i) {
            double angle = RANDOM.nextDouble() * Math.PI * 2.0;
            OriginShadeEntity shade = new OriginShadeEntity(ModEntities.ORIGIN_SHADE.get(), level);
            shade.setPos(this.getX() + Math.cos(angle) * 10, this.getY(), this.getZ() + Math.sin(angle) * 10);
            level.addFreshEntity(shade);
        }
    }

    private void spawnPhaseThreeFlood(ServerLevel level) {
        String[] types = {"minion1","minion2","minion3","shade","watcher","shade","horror","witness"};
        for (String type : types) {
            for (int i = 0; i < 3; i++) {
                double angle = RANDOM.nextDouble() * Math.PI * 2.0;
                double dist = 6.0 + RANDOM.nextDouble() * 8.0;
                double x = this.getX() + Math.cos(angle) * dist;
                double z = this.getZ() + Math.sin(angle) * dist;
                switch (type) {
                    case "minion1" -> { OriginMinion1Entity e = new OriginMinion1Entity(ModEntities.ORIGIN_MINION_1.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "minion2" -> { OriginMinion2Entity e = new OriginMinion2Entity(ModEntities.ORIGIN_MINION_2.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "minion3" -> { OriginMinion3Entity e = new OriginMinion3Entity(ModEntities.ORIGIN_MINION_3.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "shade"   -> { OriginShadeEntity e = new OriginShadeEntity(ModEntities.ORIGIN_SHADE.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "watcher" -> { NullWatcherEntity e = new NullWatcherEntity(ModEntities.NULL_WATCHER.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "stalker" -> { NullStalkerEntity e = new NullStalkerEntity(ModEntities.NULL_STALKER.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "horror"  -> { NullHorrorEntity e = new NullHorrorEntity(ModEntities.NULL_HORROR.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                    case "witness" -> { NullWitnessEntity e = new NullWitnessEntity(ModEntities.NULL_WITNESS.get(), level); e.setPos(x, this.getY(), z); level.addFreshEntity(e); }
                }
            }
        }
        
        for (int i = 0; i < 8; i++) {
            double angle = (Math.PI * 2.0 / 8) * i;
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
            if (bolt != null) {
                bolt.setPos(this.getX() + Math.cos(angle) * 10, this.getY(), this.getZ() + Math.sin(angle) * 10);
                level.addFreshEntity(bolt);
            }
        }
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, this.getX(), this.getY() + 3, this.getZ(), 3, 2, 1, 2, 0.1);
    }

    
    
    
    private void teleportBehindPlayer(ServerLevel level) {
        if (targetedPlayer == null) return;
        Vec3 look = targetedPlayer.getViewVector(1.0f).normalize();
        this.teleportTo(targetedPlayer.getX() - look.x * 5, targetedPlayer.getY(), targetedPlayer.getZ() - look.z * 5);
        level.sendParticles((ParticleOptions) ParticleTypes.PORTAL, this.getX(), this.getY() + 3.0, this.getZ(), 50, 1, 1, 1, 0.5);
    }

    private void executeLightningStrike(ServerLevel level) {
        if (targetedPlayer == null) return;
        int bolts = phaseThree ? 3 : (phaseTwo ? 2 : 1);
        for (int i = 0; i < bolts; i++) {
            double offsetX = (RANDOM.nextDouble() - 0.5) * 6.0;
            double offsetZ = (RANDOM.nextDouble() - 0.5) * 6.0;
            double targetX = targetedPlayer.getX() + offsetX;
            double targetZ = targetedPlayer.getZ() + offsetZ;
            LightningBolt lightning = EntityType.LIGHTNING_BOLT.create((Level) level);
            if (lightning != null) {
                lightning.setPos(targetX, targetedPlayer.getY(), targetZ);
                level.addFreshEntity((Entity) lightning);
            }
            
            
            net.minecraft.core.BlockPos strikePos = new net.minecraft.core.BlockPos((int)Math.floor(targetX), 150, (int)Math.floor(targetZ));
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    if (dx * dx + dz * dz <= 4) {
                        net.minecraft.core.BlockPos pos = strikePos.offset(dx, 0, dz);
                        if (level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.POLISHED_BLACKSTONE_BRICKS) ||
                            level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS) ||
                            level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.MAGMA_BLOCK) ||
                            level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRYING_OBSIDIAN) ||
                            level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.SOUL_SAND)) {
                            
                            level.setBlockAndUpdate(pos, com.v0id.vomod.ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                        }
                    }
                }
            }
        }
        targetedPlayer.hurt(level.damageSources().lightningBolt(), targetedPlayer.isBlocking() ? 2.0f : 5.0f);
    }

    private void corruptRandomFloorTiles(ServerLevel level) {
        for (int i = 0; i < 3; i++) {
            double angle = RANDOM.nextDouble() * Math.PI * 2.0;
            double dist = RANDOM.nextDouble() * 45.0;
            int cx = (int) Math.floor(this.getX() + Math.cos(angle) * dist);
            int cz = (int) Math.floor(this.getZ() + Math.sin(angle) * dist);
            
            if (cx * cx + cz * cz <= 48 * 48) {
                net.minecraft.core.BlockPos pos = new net.minecraft.core.BlockPos(cx, 150, cz);
                if (level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.POLISHED_BLACKSTONE_BRICKS) ||
                    level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS) ||
                    level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.MAGMA_BLOCK) ||
                    level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.CRYING_OBSIDIAN) ||
                    level.getBlockState(pos).is(net.minecraft.world.level.block.Blocks.SOUL_SAND)) {
                    
                    level.setBlockAndUpdate(pos, com.v0id.vomod.ModBlocks.CORRUPT_BLOCK.get().defaultBlockState());
                }
            }
        }
    }

    
    
    
    private void spawnParticles() {
        for (int i = 0; i < 12; ++i) {
            double angle = this.random.nextDouble() * Math.PI * 2.0;
            double radius = 1.5 + this.random.nextDouble() * 2.0;
            this.level().addParticle((ParticleOptions) ParticleTypes.SMOKE,
                    this.getX() + Math.cos(angle) * radius,
                    this.getY() + this.random.nextDouble() * 5.0,
                    this.getZ() + Math.sin(angle) * radius,
                    0.0, 0.02, 0.0);
        }
        if (this.random.nextInt(3) == 0) {
            this.level().addParticle((ParticleOptions) ParticleTypes.SOUL,
                    this.getX() + (this.random.nextDouble() - 0.5) * 3.0,
                    this.getY() + 1.0 + this.random.nextDouble() * 4.0,
                    this.getZ() + (this.random.nextDouble() - 0.5) * 3.0,
                    0.0, 0.05, 0.0);
        }
    }

    
    
    
    private ServerPlayer getNearestPlayer() {
        ServerPlayer nearest = null;
        double nearestDist = Double.MAX_VALUE;
        for (Player p : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(512.0))) {
            double d = this.distanceToSqr((Entity) p);
            if (d < nearestDist) {
                nearestDist = d;
                nearest = (ServerPlayer) p;
            }
        }
        return nearest;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!NullLogic.isDamageAllowed(source)) return false;
        boolean result = super.hurt(source, amount);
        if (this.getHealth() <= 0.0f && targetedPlayer != null) {
            BossfightSequence.onOriginBossDefeated(targetedPlayer);
        }
        return result;
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
