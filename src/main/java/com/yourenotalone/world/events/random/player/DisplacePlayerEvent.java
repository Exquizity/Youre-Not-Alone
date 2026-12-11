package com.yourenotalone.world.events.random.player;

import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.server.level.ServerPlayer;

public class DisplacePlayerEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        ServerPlayer target = context.getRandomPlayer();
        target.teleportTo(target.getX() + 2, target.getY() + 1, target.getZ() + -1);
    }
}
