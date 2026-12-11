package com.yourenotalone.entity.broken.watching;

import com.yourenotalone.entity.broken.BrokenEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class BrokenWatchingEntity extends BrokenEntity {

    public BrokenWatchingEntity(EntityType<? extends BrokenEntity> type, Level level) {
        super(type, level);
    }

    // TODO: make it when approaching this guy, some things can happen, such as BrokenChase, Strike Player with lightning, etc
}
