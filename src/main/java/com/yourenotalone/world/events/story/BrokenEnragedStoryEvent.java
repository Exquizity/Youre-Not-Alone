package com.yourenotalone.world.events.story;

import com.yourenotalone.entity.broken.story_stare.BrokenStoryStareEntity;
import com.yourenotalone.registry.ModEntities;
import com.yourenotalone.util.Scheduler;
import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.EventIdentity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import java.util.concurrent.atomic.AtomicInteger;

public class BrokenEnragedStoryEvent implements EventIdentity {
    public boolean isStory() {
        return true;
    }

    @Override
    public void execute(EventContext context) {
        AtomicInteger count = new AtomicInteger();
        ServerPlayer target = context.getRandomPlayer();
        if (target == null) {
            return;
        }

        Level level = context.getLevel();

        BrokenStoryStareEntity brokenStoryStareEntity = ModEntities.BROKEN_STORY_STARE.get().create(level);
        if (brokenStoryStareEntity == null) {
            return;
        }

        brokenStoryStareEntity.moveTo(target.getBlockX() + 3, target.getBlockY(), target.getBlockZ() + 1);
        level.addFreshEntity(brokenStoryStareEntity);
        context.forceEvent("startrainorthunder");
        Scheduler.schedule(200, () -> {
            while (count.get() != 440) {
                count.set(count.get() + 10);
                if (context.randomInt(1, 3) == 2) {
                    Scheduler.schedule(count.get(), () -> {
                        context.forceEvent("strikelightningnearplayer");
                    });
                }
            }
        });
    }
}
