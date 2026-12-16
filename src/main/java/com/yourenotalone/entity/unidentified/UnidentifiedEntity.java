package com.yourenotalone.entity.unidentified;

import com.yourenotalone.entity.lost.LostEntity;
import com.yourenotalone.registry.ModSounds;
import com.yourenotalone.util.EntityUtil;
import com.yourenotalone.util.PlayerUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class UnidentifiedEntity extends PathfinderMob implements GeoEntity {
    public static final String CONTROLLER = "main";
    int state = 1; // 0 = idle, 1 = approaching, 2 = chase
    int counter = 0;
    int counter2 = 0;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public UnidentifiedEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0)
                .add(Attributes.MOVEMENT_SPEED, 0.35);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return true;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, CONTROLLER, 2, state ->
                state.setAndContinue(state.isMoving()
                        ? RawAnimation.begin().thenLoop("walk")
                        : RawAnimation.begin().thenLoop("idle"))));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        if (level().isClientSide) {
            return;
        }

        level().playSound(null, blockPosition(), ModSounds.UNIDENTIFIED_SPAWN.get(), SoundSource.HOSTILE, 3.125f, 0.85f);
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide()) {
            return;
        }

        List<LostEntity> lostNearby = level().getEntitiesOfClass(
                LostEntity.class,
                this.getBoundingBox().inflate(4.0),
                entity -> entity.isAlive()
        );

        if (!lostNearby.isEmpty()) {
            level().playSound(null, this.blockPosition(), ModSounds.UNIDENTIFIED_SCREAM.get(), SoundSource.HOSTILE, 1.0f, 0.65f);
            for (LostEntity lost : lostNearby) {
                lost.discard();
            }
        }

        ServerPlayer target = PlayerUtil.getPlayerInRangeOfBlockpos(level(), blockPosition(), 90);
        if (target == null) {
            return;
        }

        counter++;
        counter2++;

        if (state == 0) {
            this.navigation.stop();
            EntityUtil.stareAtNearestPlayer(this, 100);
        } else if (state == 1 && counter2 >= 10 && target != null) {
            getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.5);
            counter2 = 0;
            if (this.getSensing().hasLineOfSight(target)) {
                state = 2;
                counter = 0;
                PlayerUtil.runForEachPlayerInRangeOfBlockpos(this.level(), this.blockPosition(), 100, player -> {
                    target.playNotifySound(ModSounds.UNIDENTIFIED_SCREAM.get(), SoundSource.PLAYERS, 3.65f, 0.95f);
                    target.playNotifySound(ModSounds.UNIDENTIFIED_CHASE.get(), SoundSource.PLAYERS, 0.85f, 0.95f);
                });
            }
        } else if (state == 2) {
            if (counter2 >= 4) {
                getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 1.5);
                counter2 = 0;
            }
        }

        if (state == 2 && counter > 480) {
            this.discard();
        }
    }
}
