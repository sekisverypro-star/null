package com.v0id.vomod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.WitherSkull;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class OriginMinion3Entity extends Monster implements RangedAttackMob {
    public OriginMinion3Entity(EntityType<? extends Monster> type, Level world) {
        super(type, world);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setNoGravity(true);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation flyingpathnavigation = new FlyingPathNavigation(this, level);
        flyingpathnavigation.setCanOpenDoors(false);
        flyingpathnavigation.setCanPassDoors(false);
        return flyingpathnavigation;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new RangedAttackGoal(this, 1.2D, 40, 20.0F));
        this.goalSelector.addGoal(2, new OriginMinion3Entity.RandomFlyGoal(this));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 64.0F, 1.0F));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 15.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FLYING_SPEED, 0.4D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }

    @Override
    public void performRangedAttack(LivingEntity target, float pullProgress) {
        double d0 = target.getX() - this.getX();
        double d1 = target.getY(0.5D) - this.getY(0.5D);
        double d2 = target.getZ() - this.getZ();
        VoidBoltEntity voidbolt = new VoidBoltEntity(this.level(), this, new Vec3(d0, d1, d2));
        voidbolt.setPos(this.getX(), this.getY(0.5D) + 0.5D, this.getZ());
        this.level().addFreshEntity(voidbolt);
    }

    @Override
    public void tick() {
        super.tick();
        this.setDeltaMovement(this.getDeltaMovement().add(0, Math.sin(this.tickCount * 0.1) * 0.02, 0));
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    static class RandomFlyGoal extends Goal {
        private final OriginMinion3Entity parentEntity;

        public RandomFlyGoal(OriginMinion3Entity parentEntity) {
            this.parentEntity = parentEntity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return !this.parentEntity.getMoveControl().hasWanted() && this.parentEntity.random.nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void start() {
            Vec3 vec3 = this.findRandomTarget();
            if (vec3 != null) {
                this.parentEntity.getMoveControl().setWantedPosition(vec3.x, vec3.y, vec3.z, 1.0D);
            }
        }

        private Vec3 findRandomTarget() {
            return this.parentEntity.position().add(
                (this.parentEntity.random.nextDouble() * 2.0 - 1.0) * 10.0,
                (this.parentEntity.random.nextDouble() * 2.0 - 1.0) * 5.0,
                (this.parentEntity.random.nextDouble() * 2.0 - 1.0) * 10.0
            );
        }
    }
}
