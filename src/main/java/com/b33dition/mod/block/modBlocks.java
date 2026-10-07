package com.b33dition.mod.block;

import com.b33dition.mod.block.hardenedspruce.modHardenedSpruce;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class modBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("b33dition");

    public static final DeferredBlock<Block> EXAMPLE_BLOCK =
            BLOCKS.registerSimpleBlock("example_block", properties -> properties.mapColor(MapColor.STONE));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        modHardenedSpruce.register(eventBus);
    }
}
