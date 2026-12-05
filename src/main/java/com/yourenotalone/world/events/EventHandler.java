package com.yourenotalone.world.events;

import com.mojang.logging.LogUtils;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.ModFileScanData;
import org.slf4j.Logger;

import org.objectweb.asm.Type;

import java.lang.reflect.Modifier;
import java.util.*;

public class EventHandler {
    private static final Logger logger = LogUtils.getLogger();
    private static final Type event_identity = Type.getType(EventIdentity.class);
    private static final List<EventIdentity> events = new ArrayList<>();
    private static boolean found;
    private EventHandler() {}

    public static void findEvents() { // (note to self, this is run in YoureNotAlone > COmmon setup)
        if (found) return; // basically just will only ever look for random events once
        found = true;

        var modfile = ModList.get().getModFileById(YoureNotAlone.MODID);
        if (modfile == null) {
            logger.error("Could not find mod file (no events will be setup)");
            return;
        }

        // basically just scanning every class
        ModFileScanData scanData = modfile.getFile().getScanResult();

        Map<String, ModFileScanData.ClassData> zname = new HashMap<>();
        for (ModFileScanData.ClassData data : scanData.getClasses()) {
            zname.put(data.clazz().getClassName(), data);
        }
        // checking the classes but not loading the class yet
        for (ModFileScanData.ClassData data : scanData.getClasses()) {
            String name = data.clazz().getClassName();
            if (!implementEvent(name, zname)) continue;

            try {
                // try to actually load the class
                Class<?> clazz = Class.forName(name, true, EventIdentity.class.getClassLoader());

                if (clazz.isInterface()
                        || Modifier.isAbstract(clazz.getModifiers())
                        || clazz.isSynthetic()
                        || clazz.isAnonymousClass()
                        || clazz.isLocalClass()
                        || clazz.isMemberClass()) {
                    continue;
                }
                if (!EventIdentity.class.isAssignableFrom(clazz)) continue;

                addEventToList((EventIdentity) clazz.getDeclaredConstructor().newInstance());
            } catch (ReflectiveOperationException exc) {
                logger.error("Could not create event. {}", name, exc);
            }
        }
        logger.info("Registered {} events", events.size());
    }

    private static void addEventToList(EventIdentity event) {
        // this functions add the event to the events list so it can be triggered
        for (EventIdentity existing : events) {
            if (existing.id().equals(event.id())) {
                throw new IllegalStateException("Duplicate event id: " + event.id());
            }
        }
        events.add(event);
    }

    public static List<EventIdentity> all() {
        return List.copyOf(events);
    }

    private static boolean implementEvent(String name, Map<String, ModFileScanData.ClassData> zname) {
        // checks the class if it has an eventidentity
        Set<String> checked = new HashSet<>();
        String cur = name;

        while (cur != null && checked.add(cur)) {
            ModFileScanData.ClassData data = zname.get(cur);
            if (data == null) {
                return false;
            }

            if (data.interfaces().contains(event_identity)) {
                return true;
            }

            cur = (data.parent() == null) ? null : data.parent().getClassName();
        }
        return false;
    }
}
