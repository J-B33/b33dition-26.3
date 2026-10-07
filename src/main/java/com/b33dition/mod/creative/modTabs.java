package com.b33dition.mod.creative;

import com.b33dition.mod.item.modItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class modTabs {
    public static void register(IEventBus eventBus) {
        eventBus.addListener(modTabs::addCreative);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(modItems.EXAMPLE_BLOCK_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_PLANK_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_DOOR_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_CHEST_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_TRAPDOOR_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_SIGN_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_HANGING_SIGN_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_LEAVES_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_SAPLING_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_SHELF_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_FENCE_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_FENCE_GATE_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_SLAB_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_STAIRS_ITEM);
            event.accept(modItems.HARDENED_SPRUCE_BUTTON_ITEM);
        }
    }
}
