package com.b33dition.mod.item;

import com.b33dition.mod.block.modBlocks;
import net.minecraft.world.item.BlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class modItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("b33dition");

    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("example_block", modBlocks.EXAMPLE_BLOCK);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce", modBlocks.hardened_spruce);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
