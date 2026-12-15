package com.yourenotalone.entity;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.entity.broken.chasing.BrokenChasingEntity;
import com.yourenotalone.entity.broken.real_chase.BrokenRealChaseEntity;
import com.yourenotalone.entity.broken.story_stare.BrokenStoryStareEntity;
import com.yourenotalone.entity.broken.watching.BrokenWatchingEntity;
import com.yourenotalone.entity.playersoul.stealitem.PlayerSoulStealItemEntity;
import com.yourenotalone.entity.remnant.RemnantEntity;
import com.yourenotalone.entity.unidentified.UnidentifiedEntity;
import com.yourenotalone.entity.watcher.WatcherEntity;
import com.yourenotalone.registry.ModEntities;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = YoureNotAlone.MODID)
public class EntityAttributes {
    @SubscribeEvent
    public static void onEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BROKEN_WATCHING.get(), BrokenWatchingEntity.createAttributes().build());
        event.put(ModEntities.BROKEN_CHASING.get(), BrokenChasingEntity.createAttributes().build());
        event.put(ModEntities.BROKEN_REAL_CHASE.get(), BrokenRealChaseEntity.createAttributes().build());
        event.put(ModEntities.BROKEN_STORY_STARE.get(), BrokenStoryStareEntity.createAttributes().build());
        event.put(ModEntities.WATCHER.get(), WatcherEntity.createAttributes().build());
        event.put(ModEntities.PLAYERSOUL_STEALITEM.get(), PlayerSoulStealItemEntity.createAttributes().add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.ATTACK_DAMAGE, 3.0).build());
        event.put(ModEntities.REMNANT.get(), RemnantEntity.createAttributes().build());
        event.put(ModEntities.UNIDENTIFIED.get(), UnidentifiedEntity.createAttributes().build());
        event.put(ModEntities.LOST.get(), Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 60.0).build());
    }
}
