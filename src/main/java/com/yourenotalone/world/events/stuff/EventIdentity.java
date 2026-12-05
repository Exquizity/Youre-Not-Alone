//  I COULDNT THINK OF A BETTER NAME FOR THIS OK
package com.yourenotalone.world.events.stuff;

import com.yourenotalone.world.events.EventContext;
import net.minecraft.resources.ResourceLocation;

public interface EventIdentity {
    ResourceLocation id();
    default int minday() {return 0;} // minimum day this event can occur
    void execute(EventContext context);
}
