package com.yourenotalone.entity.remnant;

import com.yourenotalone.registry.ModSounds;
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

public class RemnantEntity extends PathfinderMob implements GeoEntity {

    public static final String CONTROLLER = "main";

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public RemnantEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0);
    }

    public void playSpawn() {
        triggerAnim(CONTROLLER, "spawn");
        playSound(ModSounds.REMNANT_SPAWN.get(), 15.0f, 1.0f);
    }

    public void playTriggered() {
        triggerAnim(CONTROLLER, "triggered");
        playSound(ModSounds.REMNANT_TRIGGER.get(), 8.0f, 1.0f);
    }

    public void playSpawnAnimation() {
        triggerAnim(CONTROLLER, "spawn");
    }

    public void playTriggeredAnimation() {
        triggerAnim(CONTROLLER, "triggered");
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, CONTROLLER, 2,
                state -> state.setAndContinue(RawAnimation.begin().thenLoop("idle")))
                .triggerableAnim("spawn", RawAnimation.begin().thenPlay("spawn"))
                .triggerableAnim("triggered", RawAnimation.begin().thenPlay("triggered"))
                .receiveTriggeredAnimations());
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
