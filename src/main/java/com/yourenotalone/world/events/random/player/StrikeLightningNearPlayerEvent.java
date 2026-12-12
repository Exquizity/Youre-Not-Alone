package com.yourenotalone.world.events.random.player;

import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.levelgen.Heightmap;;

public class StrikeLightningNearPlayerEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        LightningBolt lightningBolt = EntityType.LIGHTNING_BOLT.create(context.getLevel());
        ServerPlayer target = context.getRandomPlayer();
        int offsetx = (int) target.getBlockX() + context.randomInt(3, 7);
        if (context.getRandom().nextBoolean()) {
            offsetx = -offsetx; // 50/50 chance for the X to be negative
        }
        int offsetz = (int) target.getBlockZ() + context.randomInt(3, 7);
        if (context.getRandom().nextBoolean()) {
            offsetz = -offsetz; // same as above
        }

        int x = target.getBlockX() + offsetx;
        int z = target.getBlockZ() + offsetz;
        int y = (int) context.getLevel().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z); // gets the ground Y of X Z
        lightningBolt.moveTo(x, y, z);
        context.getLevel().addFreshEntity(lightningBolt);


    }

}
