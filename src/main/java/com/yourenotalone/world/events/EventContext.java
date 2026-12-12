package com.yourenotalone.world.events;

import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

public class EventContext {
    private final MinecraftServer server;
    private final ServerLevel level;
    private final RandomSource random;

    public EventContext(MinecraftServer server, ServerLevel level, RandomSource random) {
        this.server = server;
        this.level = level;

        this.random = random;
    }

    public RandomSource getRandom() {return this.random;}
    public MinecraftServer getServer() {return this.server;}
    public ServerLevel getLevel() {return this.level;}

    public int randomInt(int min, int max) {
        if (max < min) {
            int swap = min;
            min = max;
            max = swap;
        }
        return Mth.nextInt(random, min, max);
    }


    public ServerLevel level() {
        return level;
    }

    public ServerPlayer getRandomPlayer() {
         List<ServerPlayer> players = level.players();
         if (players.isEmpty()) {
             return null;
         }
         return players.get(random.nextInt(players.size()));
    }

    public void runForEachPlayer(Consumer<ServerPlayer> action) {
        for (ServerPlayer player : List.copyOf(server.getPlayerList().getPlayers())) {
            action.accept(player);
        }
    }

    public EventIdentity findEvent(String eventId) {
        if (eventId == null) return null;
        String wanted = eventId.trim().toLowerCase(Locale.ROOT);
        for (EventIdentity event : EventHandler.all()) {
            ResourceLocation id = event.id();
            if (id.getPath().equals(wanted) || id.toString().equals(wanted)) {
                return event;
            }
        }
        return null;
    }

    public boolean forceEvent(String eventId) {
        EventIdentity event = findEvent(eventId);
        if (event == null) return false;
        event.execute(this);
        return true;
    }

    public boolean forceEvent(ResourceLocation eventId) {
        if (eventId == null) return false;
        return forceEvent(eventId.toString());
    }
}
