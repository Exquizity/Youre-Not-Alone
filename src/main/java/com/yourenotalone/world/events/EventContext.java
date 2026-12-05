package com.yourenotalone.world.events;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;

import java.util.List;

public class EventContext {
    private final MinecraftServer server;
    private final ServerLevel level;
    private final RandomSource random;

    public EventContext(MinecraftServer server, ServerLevel level, RandomSource random) {
        this.server = server;
        this.level = level;
        this.random = random;
    }

    public ServerPlayer getRandomPlayer() {
         List<ServerPlayer> players = level.players();
         if (players.isEmpty()) {
             return null;
         }
         return players.get(random.nextInt(players.size()));
    }


}
