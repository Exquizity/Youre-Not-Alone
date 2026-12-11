package com.yourenotalone.entity.broken.chasing;

import com.yourenotalone.entity.broken.BrokenEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class BrokenChasingEntity extends BrokenEntity {
    int counter = 0; // increments by 1 every tick, at 10 repaths to player and resets to 0
    public BrokenChasingEntity(EntityType<? extends BrokenEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        counter++;
        if (level().isClientSide) {
            return;
        }

        Player nearest = level().getNearestPlayer(this, 2000);
        if (nearest instanceof ServerPlayer target) {
            if (counter == 10) {
                getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.65);
                counter = 0;
            }
        }

        Player close = level().getNearestPlayer(this, 3);
        if (close instanceof ServerPlayer victim) {
            victim.hurt(level().damageSources().mobAttack(this), 9.5f);
            victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 2, false, true), victim);
            victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 20, 3, false, true), victim);
            discard();
        }
    }
}
