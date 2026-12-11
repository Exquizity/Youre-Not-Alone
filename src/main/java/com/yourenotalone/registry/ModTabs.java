package com.yourenotalone.registry;

import com.yourenotalone.YoureNotAlone;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, YoureNotAlone.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB =
            CREATIVE_MODE_TABS.register("tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.yourenotalone"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> Items.SOUL_LANTERN.getDefaultInstance())
                    .displayItems((parameters, output) -> { })
                    .build());

    private ModTabs() {}
}
