package com.yourenotalone.world.events.random.player;

import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.EventIdentity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.levelgen.Heightmap;

public class StrikeLightningDistantEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        ServerPlayer target = context.getRandomPlayer();
        if (target == null) {
            return;
        }

        LightningBolt lightningBolt = EntityType.LIGHTNING_BOLT.create(context.getLevel());
        if (lightningBolt == null) {
            return;
        }

        double distance = 40.0 + context.getRandom().nextDouble() * 40.0;
        double angle = context.getRandom().nextDouble() * Math.PI * 2.0;

        int x = target.getBlockX() + (int) Math.round(Math.cos(angle) * distance);
        int z = target.getBlockZ() + (int) Math.round(Math.sin(angle) * distance);
        int y = context.getLevel().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);

        lightningBolt.moveTo(x, y, z);
        context.getLevel().addFreshEntity(lightningBolt);
    }
}
