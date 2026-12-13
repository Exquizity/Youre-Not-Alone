package com.yourenotalone.util;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Consumer;

public class PlayerUtil {

    public static void runForEachPlayerInRangeOfBlockpos(Level level, BlockPos pos, double range, Consumer<ServerPlayer> action) {
        if (level instanceof ServerLevel serverLevel) {
            runForEachPlayerInRangeOfBlockpos(serverLevel, pos, range, action);
        }
    }

    public static void runForEachPlayerInRangeOfBlockpos(ServerLevel level, BlockPos pos, double range, Consumer<ServerPlayer> action) {
        for (ServerPlayer player : level.players()) {
            if (player.blockPosition().closerThan(pos, range)) {
                action.accept(player);
            }
        }
    }

    public static void runForEachPlayerInServer(MinecraftServer server, Consumer<ServerPlayer> action) {
        for (ServerPlayer player : List.copyOf(server.getPlayerList().getPlayers())) {
            action.accept(player);
        }
    }

    public static boolean isPlayerInRangeOfBlockpos(Level level, BlockPos pos, double range) {
        return getPlayerInRangeOfBlockpos(level, pos, range) != null;
    }

    public static ServerPlayer getPlayerInRangeOfBlockpos(Level level, BlockPos pos, double range) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return null;
        }

        ServerPlayer closest = null;
        double closestDist = range * range;

        for (ServerPlayer player : serverLevel.players()) {
            double dist = player.blockPosition().distSqr(pos);
            if (dist <= closestDist) {
                closestDist = dist;
                closest = player;
            }
        }
        return closest;
    }
}
