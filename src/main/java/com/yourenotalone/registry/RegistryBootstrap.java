package com.yourenotalone.registry;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

import com.mojang.logging.LogUtils;
import com.yourenotalone.YoureNotAlone;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.ModFileScanData;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

public final class RegistryBootstrap {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String PACKAGE = "com.yourenotalone.registry.";

    private RegistryBootstrap() {}

    public static void registerAll(IEventBus modBus) {
        var modFileInfo = ModList.get().getModFileById(YoureNotAlone.MODID);
        if (modFileInfo == null) {
            LOGGER.error("Could not find own mod file registries were not hooked");
            return;
        }

        Set<DeferredRegister<?>> seen =
                Collections.newSetFromMap(new IdentityHashMap<>());

        for (ModFileScanData.ClassData cd : modFileInfo.getFile().getScanResult().getClasses()) {
            String name = cd.clazz().getClassName();
            if (!name.startsWith(PACKAGE)) continue;

            try {
                Class<?> clazz = Class.forName(name, true, RegistryBootstrap.class.getClassLoader());

                for (Field field : clazz.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) continue;
                    if (!DeferredRegister.class.isAssignableFrom(field.getType())) continue;

                    field.setAccessible(true);
                    DeferredRegister<?> register = (DeferredRegister<?>) field.get(null);

                    if (seen.add(register)) {
                        register.register(modBus);
                        LOGGER.debug("Hooked registry {}", field.getName());
                    }
                }
            } catch (ReflectiveOperationException e) {
                LOGGER.error("Could not scan registry class {}", name, e);
            }
        }
    }
}
