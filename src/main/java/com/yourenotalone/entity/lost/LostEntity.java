package com.yourenotalone.entity.lost;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

public class LostEntity extends PathfinderMob {
    public LostEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }
}
