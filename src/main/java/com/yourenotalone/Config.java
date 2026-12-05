package com.yourenotalone;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = YoureNotAlone.MODID, bus = EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.IntValue AVERAGE_EVENTS_PER_DAY = BUILDER
            .comment("Average amount of random events per day (Higher than 10 is not recommended)")
            .defineInRange("eventsPerDay", 7, 0, 30);

    static final ModConfigSpec SPEC = BUILDER.build();
    public static int eventsPerDay;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        eventsPerDay = AVERAGE_EVENTS_PER_DAY.get();
    }
}
