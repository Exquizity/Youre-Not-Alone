package com.yourenotalone.registry;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.entity.broken.chasing.BrokenChasingEntity;
import com.yourenotalone.entity.broken.real_chase.BrokenRealChaseEntity;
import com.yourenotalone.entity.broken.story_stare.BrokenStoryStareEntity;
import com.yourenotalone.entity.broken.watching.BrokenWatchingEntity;
import com.yourenotalone.entity.lost.LostEntity;
import com.yourenotalone.entity.playersoul.stealitem.PlayerSoulStealItemEntity;
import com.yourenotalone.entity.remnant.RemnantEntity;
import com.yourenotalone.entity.unidentified.UnidentifiedEntity;
import com.yourenotalone.entity.watcher.WatcherEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, YoureNotAlone.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<BrokenWatchingEntity>> BROKEN_WATCHING =
            ENTITIES.register("broken_watching", () -> EntityType.Builder
                    .of(BrokenWatchingEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("broken_watching"));

    public static final DeferredHolder<EntityType<?>, EntityType<BrokenChasingEntity>> BROKEN_CHASING =
            ENTITIES.register("broken_chasing", () -> EntityType.Builder
                    .of(BrokenChasingEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("broken_chasing"));

    public static final DeferredHolder<EntityType<?>, EntityType<BrokenRealChaseEntity>> BROKEN_REAL_CHASE =
            ENTITIES.register("broken_real_chase", () -> EntityType.Builder
                    .of(BrokenRealChaseEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("broken_real_chase"));

    public static final DeferredHolder<EntityType<?>, EntityType<BrokenStoryStareEntity>> BROKEN_STORY_STARE =
            ENTITIES.register("broken_story_stare", () -> EntityType.Builder
                    .of(BrokenStoryStareEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("broken_story_stare"));

    public static final DeferredHolder<EntityType<?>, EntityType<WatcherEntity>> WATCHER =
            ENTITIES.register("watcher", () -> EntityType.Builder
                    .of(WatcherEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("watcher"));

    public static final DeferredHolder<EntityType<?>, EntityType<PlayerSoulStealItemEntity>> PLAYERSOUL_STEALITEM =
            ENTITIES.register("playersoul_stealitem", () -> EntityType.Builder
                    .of(PlayerSoulStealItemEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("playersoul_stealitem"));

    public static final DeferredHolder<EntityType<?>, EntityType<LostEntity>> LOST =
            ENTITIES.register("lost", () -> EntityType.Builder
                    .of(LostEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10)
                    .build("lost"));

    public static final DeferredHolder<EntityType<?>, EntityType<RemnantEntity>> REMNANT =
            ENTITIES.register("remnant", () -> EntityType.Builder
                    .of(RemnantEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.8f)
                    .clientTrackingRange(64)
                    .build("remnant"));

    public static final DeferredHolder<EntityType<?>, EntityType<UnidentifiedEntity>> UNIDENTIFIED =
            ENTITIES.register("unidentified", () -> EntityType.Builder
                    .of(UnidentifiedEntity::new, MobCategory.MONSTER)
                    .sized(1.5f, 2.8f)
                    .clientTrackingRange(64)
                    .build("unidentified"));

    private ModEntities() {}
}
