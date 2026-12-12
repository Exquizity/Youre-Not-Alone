package com.yourenotalone.entity.watcher;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class WatcherEntity extends Monster {
    public WatcherEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        setSilent(true);
        setInvulnerable(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 500.0);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            return;
        }

        if (tickCount > 100) {
            discard();
        }

        Player target = level().getNearestPlayer(this, 64);
        if (target != null) {
            double dx = target.getX() - getX();
            double dy = target.getEyeY() - getEyeY();
            double dz = target.getZ() - getZ();
            double flat = Math.sqrt(dx * dx + dz * dz);

            float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx))) - 90.0f;
            float pitch = (float) -Math.toDegrees(Math.atan2(dy, flat));

            setYRot(yaw);
            setXRot(pitch);
            setYHeadRot(yaw);
            setYBodyRot(yaw);
        }
    }
}
