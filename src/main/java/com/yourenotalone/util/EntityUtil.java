package com.yourenotalone.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;

public class EntityUtil {
    public static void stareAtNearestPlayer(Mob mob, double range) {
        ServerPlayer target = PlayerUtil.getPlayerInRangeOfBlockpos(mob.level(), mob.blockPosition(), range);
        if (target == null) {
            return;
        }

        mob.getLookControl().setLookAt(target, 30.0f, 30.0f);
    }
}
