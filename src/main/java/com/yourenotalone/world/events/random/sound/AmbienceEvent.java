package com.yourenotalone.world.events.random.sound;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.registry.ModSounds;
import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;


public class AmbienceEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        ServerPlayer target = context.getRandomPlayer();
        ServerLevel level = context.getLevel();
        if (target == null) {return;}
        level.playSound(null, target.blockPosition(), ModSounds.AMBIENCE1.get(), SoundSource.AMBIENT, 1.75f, 1.0f);

    }
}
