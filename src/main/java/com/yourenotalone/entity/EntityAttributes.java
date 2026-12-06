package com.yourenotalone.entity;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.entity.broken.watching.BrokenWatchingEntity;
import com.yourenotalone.entity.watcher.WatcherEntity;
import com.yourenotalone.registry.ModEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = YoureNotAlone.MODID, bus = EventBusSubscriber.Bus.MOD)
public class EntityAttributes {
    @SubscribeEvent
    public static void onEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BROKEN_WATCHING.get(), BrokenWatchingEntity.createAttributes().build());
        event.put(ModEntities.WATCHER.get(), WatcherEntity.createAttributes().build());
    }
}
