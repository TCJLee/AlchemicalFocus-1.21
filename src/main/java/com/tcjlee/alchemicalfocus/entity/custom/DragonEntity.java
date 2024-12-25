package com.tcjlee.alchemicalfocus.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class DragonEntity extends FlyingMob {
    private int explosionPower = 1;
    private boolean isCharging = true;

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public DragonEntity(EntityType<? extends FlyingMob> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new DragonMoveControl(this, 0.3f);
        this.setPathfindingMalus(PathType.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(PathType.DAMAGE_FIRE, 0.0F);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(5, new DragonEntity.RandomFloatAroundGoal(this));
        this.goalSelector.addGoal(7, new DragonEntity.DragonLookGoal(this));
        this.goalSelector.addGoal(7, new DragonEntity.DragonShootFireballGoal(this));
        this.targetSelector
                .addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
                        p_352811_ -> Math.abs(p_352811_.getY() - this.getY()) <= 4.0));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 4*20;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    public void setCharging(boolean charging) {
        this.isCharging = charging;
    }

    public int getExplosionPower() {
        return this.explosionPower;
    }

    static class DragonMoveControl extends MoveControl {
        private final DragonEntity dragon;
        private int floatDuration;
        private final float speed;

        public DragonMoveControl(DragonEntity dragon, float speed) {
            super(dragon);
            this.dragon = dragon;
            this.speed = speed;
        }

        @Override
        public void tick() {
            if (this.operation == MoveControl.Operation.MOVE_TO) {
                if (this.floatDuration-- <= 0) {
                    this.floatDuration = this.floatDuration + this.dragon.getRandom().nextInt(5) + 2;
                    Vec3 vec3 = new Vec3(this.wantedX - this.dragon.getX(), this.wantedY - this.dragon.getY(), this.wantedZ - this.dragon.getZ());
                    double d0 = vec3.length();
                    vec3 = vec3.normalize();
                    if (this.canReach(vec3, Mth.ceil(d0))) {
                        this.dragon.setDeltaMovement(this.dragon.getDeltaMovement().add(vec3.scale(0.1)));
                        this.dragon.setDeltaMovement(this.dragon.getDeltaMovement().scale(this.speed));
                    } else {
                        this.operation = MoveControl.Operation.WAIT;
                    }
                }
            }
        }

        private boolean canReach(Vec3 pos, int length) {
            AABB aabb = this.dragon.getBoundingBox();

            for (int i = 1; i < length; i++) {
                aabb = aabb.move(pos);
                if (!this.dragon.level().noCollision(this.dragon, aabb)) {
                    return false;
                }
            }

            return true;
        }
    }

    static class DragonShootFireballGoal extends Goal {
        private final DragonEntity dragon;
        public int chargeTime;

        public DragonShootFireballGoal(DragonEntity dragon) {
            this.dragon = dragon;
        }

        @Override
        public boolean canUse() {
            return this.dragon.getTarget() != null;
        }

        @Override
        public void start() {
            this.chargeTime = 0;
        }

        @Override
        public void stop() {
            this.dragon.setCharging(false);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity livingentity = this.dragon.getTarget();
            if (livingentity != null) {
                double d0 = 64.0;
                if (livingentity.distanceToSqr(this.dragon) < 4096.0 && this.dragon.hasLineOfSight(livingentity)) {
                    Level level = this.dragon.level();
                    this.chargeTime++;
                    if (this.chargeTime == 10 && !this.dragon.isSilent()) {
                        level.levelEvent(null, 1015, this.dragon.blockPosition(), 0);
                    }

                    if (this.chargeTime == 20) {
                        double d1 = 4.0;
                        Vec3 vec3 = this.dragon.getViewVector(1.0F);
                        double d2 = livingentity.getX() - (this.dragon.getX() + vec3.x * 4.0);
                        double d3 = livingentity.getY(0.5) - (0.5 + this.dragon.getY(0.5));
                        double d4 = livingentity.getZ() - (this.dragon.getZ() + vec3.z * 4.0);
                        Vec3 vec31 = new Vec3(d2, d3, d4);
                        if (!this.dragon.isSilent()) {
                            level.levelEvent(null, 1016, this.dragon.blockPosition(), 0);
                        }

                        LargeFireball largefireball = new LargeFireball(level, this.dragon, vec31.normalize(), this.dragon.getExplosionPower());
                        largefireball.setPos(this.dragon.getX() + vec3.x * 4.0, this.dragon.getY(0.5) + 0.5, largefireball.getZ() + vec3.z * 4.0);
                        level.addFreshEntity(largefireball);
                        this.chargeTime = -40;
                    }
                } else if (this.chargeTime > 0) {
                    this.chargeTime--;
                }

                this.dragon.setCharging(this.chargeTime > 10);
            }
        }
    }

    static class RandomFloatAroundGoal extends Goal {
        private final DragonEntity dragon;

        public RandomFloatAroundGoal(DragonEntity dragon) {
            this.dragon = dragon;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            MoveControl movecontrol = this.dragon.getMoveControl();
            if (!movecontrol.hasWanted()) {
                return true;
            } else {
                double d0 = movecontrol.getWantedX() - this.dragon.getX();
                double d1 = movecontrol.getWantedY() - this.dragon.getY();
                double d2 = movecontrol.getWantedZ() - this.dragon.getZ();
                double d3 = d0 * d0 + d1 * d1 + d2 * d2;
                return d3 < 1.0 || d3 > 3600.0;
            }
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }

        @Override
        public void start() {
            RandomSource randomsource = this.dragon.getRandom();
            double d0 = this.dragon.getX() + (double)((randomsource.nextFloat() * 2.0F - 1.0F) * 16.0F);
            double d1 = this.dragon.getY() + (double)((randomsource.nextFloat() * 2.0F - 1.0F) * 16.0F);
            double d2 = this.dragon.getZ() + (double)((randomsource.nextFloat() * 2.0F - 1.0F) * 16.0F);
            this.dragon.getMoveControl().setWantedPosition(d0, d1, d2, 1.0);
        }
    }

    static class DragonLookGoal extends Goal {
        private final DragonEntity dragon;

        public DragonLookGoal(DragonEntity dragon) {
            this.dragon = dragon;
            this.setFlags(EnumSet.of(Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return true;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (this.dragon.getTarget() == null) {
                Vec3 vec3 = this.dragon.getDeltaMovement();
                this.dragon.setYRot(-((float) Mth.atan2(vec3.x, vec3.z)) * (180.0F / (float)Math.PI));
                this.dragon.yBodyRot = this.dragon.getYRot();
            } else {
                LivingEntity livingentity = this.dragon.getTarget();
                double d0 = 64.0;
                if (livingentity.distanceToSqr(this.dragon) < 4096.0) {
                    double d1 = livingentity.getX() - this.dragon.getX();
                    double d2 = livingentity.getZ() - this.dragon.getZ();
                    this.dragon.setYRot(-((float)Mth.atan2(d1, d2)) * (180.0F / (float)Math.PI));
                    this.dragon.yBodyRot = this.dragon.getYRot();
                }
            }
        }
    }

    public static boolean checkDragonSpawnRules(
            EntityType<? extends DragonEntity> dragon, LevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random
    ) {
        boolean flag = MobSpawnType.ignoresLightRequirements(spawnType);
        return level.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && flag;
    }
}
