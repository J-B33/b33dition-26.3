
package com.b33dition.mod.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

public class modBlocks {
    //Register
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("b33dition");


    //New Blocks
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", p -> p.mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> hardened_spruce = BLOCKS.register(
            "hardened_spruce",
            registryName -> new Block(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, registryName))
                    .destroyTime(1.0f)
                    .explosionResistance(6.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 7)
            ));

    //Main class call
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}