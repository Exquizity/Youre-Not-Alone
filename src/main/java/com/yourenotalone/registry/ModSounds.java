package com.yourenotalone.registry;

import com.yourenotalone.YoureNotAlone;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, YoureNotAlone.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> AMBIENCE1 = sound("ambience1");
    public static final DeferredHolder<SoundEvent, SoundEvent> RUMBLE = sound("rumble");
    public static final DeferredHolder<SoundEvent, SoundEvent> REMNANT_SPAWN = sound("remnant_spawn");
    public static final DeferredHolder<SoundEvent, SoundEvent> REMNANT_TRIGGER = sound("remnant_trigger");
    public static final DeferredHolder<SoundEvent, SoundEvent> BROKEN_KILL = sound("broken_kill");
    public static final DeferredHolder<SoundEvent, SoundEvent> BROKEN_CHASE = sound("broken_chase");
    public static final DeferredHolder<SoundEvent, SoundEvent> BROKEN_ENRAGING = sound("broken_enraging");
    public static final DeferredHolder<SoundEvent, SoundEvent> UNIDENTIFIED_SCREAM = sound("unidentified_scream");
    public static final DeferredHolder<SoundEvent, SoundEvent> UNIDENTIFIED_CHASE = sound("unidentified_chase");
    public static final DeferredHolder<SoundEvent, SoundEvent> UNIDENTIFIED_SPAWN = sound("unidentified_spawn");

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, name)));
    }

    private ModSounds() {}
}
