package com.yourenotalone.world.events.random.world;

import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.stuff.EventIdentity;

public class StartRainOrThunderEvent implements EventIdentity {
    @Override
    public void execute(EventContext context) {
        if (context.randomInt(1, 3) == 1) {
            context.getLevel().setWeatherParameters(0, 20 * 60 * 4, true, true); // thunder for 4 mins
        } else {
            context.getLevel().setWeatherParameters(0, 20 * 60 * 3, true, false); // rain for 3 mins
        }
    }
}
