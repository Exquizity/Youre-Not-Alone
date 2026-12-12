package com.yourenotalone.world.events.random.player;

import com.yourenotalone.entity.watcher.WatcherEntity;
import com.yourenotalone.registry.ModEntities;
import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.Heightmap;

public class SpawnWatcherNearPlayerEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        ServerPlayer target = context.getRandomPlayer();
        if (target == null) {
            return;
        }

        ServerLevel level = context.getLevel();

        double angle = context.getRandom().nextDouble() * Math.PI * 2.0;
        double distance = 15.0 + context.getRandom().nextDouble() * 45.0;

        int x = target.getBlockX() + (int) Math.round(Math.cos(angle) * distance);
        int z = target.getBlockZ() + (int) Math.round(Math.sin(angle) * distance);
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);

        WatcherEntity watcher = ModEntities.WATCHER.get().create(level);
        if (watcher == null) {
            return;
        }

        watcher.moveTo(x + 0.5, y, z + 0.5);
        level.addFreshEntity(watcher);
    }
}
