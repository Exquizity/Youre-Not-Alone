package com.yourenotalone.entity.lost;

import com.yourenotalone.util.EntityUtil;
import com.yourenotalone.util.PlayerUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

public class LostEntity extends PathfinderMob {
    int state = 0;
    int counter = 0;
    public LostEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();

        if (state == 0) {
            ServerPlayer target = PlayerUtil.getPlayerInRangeOfBlockpos(level(), blockPosition(), 90);
            counter++;
            if (target != null) {
                if (this.getSensing().hasLineOfSight(target)) {
                    EntityUtil.stareAtNearestPlayer(this, 90);
                    this.getNavigation().stop();
                } else {
                    if (counter >= 10) {
                        getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.285);
                        counter = 0;
                    }
                }
            }
        }
    }
}
