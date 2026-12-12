package com.yourenotalone.entity.broken.chasing;

import com.yourenotalone.entity.broken.BrokenEntity;
import com.yourenotalone.util.PlayerUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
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

        ServerPlayer target = PlayerUtil.getPlayerInRangeOfBlockpos(level(), blockPosition(), 2000);
        if (target != null && counter == 10) {
            getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.5);
            counter = 0;
        }

        ServerPlayer victim = PlayerUtil.getPlayerInRangeOfBlockpos(level(), blockPosition(), 3);
        if (victim != null) {
            victim.hurt(level().damageSources().mobAttack(this), 9.5f);
            victim.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 2, false, true), victim);
            victim.addEffect(new MobEffectInstance(MobEffects.WITHER, 20, 3, false, true), victim);
            discard();
        }
    }
}
