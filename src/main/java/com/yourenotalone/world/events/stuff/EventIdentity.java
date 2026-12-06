//  I COULDNT THINK OF A BETTER NAME FOR THIS OK
package com.yourenotalone.world.events.stuff;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.world.events.EventContext;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;

public interface EventIdentity {
    default ResourceLocation id() {
        String name = getClass().getSimpleName();
        if (name.endsWith("Event")) {
            name = name.substring(0, name.length() - "Event".length());
        }
        return ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, name.toLowerCase(Locale.ROOT));
    }
    default int minday() {return 0;} // minimum day this event can occur
    default boolean isStory() {return false;}
    void execute(EventContext context);
}
