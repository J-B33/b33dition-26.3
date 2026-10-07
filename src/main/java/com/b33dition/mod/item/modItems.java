package com.b33dition.mod.item;

import com.b33dition.mod.block.hardenedspruce.modHardenedSpruce;
import com.b33dition.mod.block.modBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class modItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("b33dition");

    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("example_block", modBlocks.EXAMPLE_BLOCK);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_log", modHardenedSpruce.hardened_spruce_log);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_PLANK_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_plank", modHardenedSpruce.hardened_spruce_plank);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_DOOR_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_door", modHardenedSpruce.hardened_spruce_door);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_CHEST_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_chest", modHardenedSpruce.hardened_spruce_chest);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_TRAPDOOR_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_trapdoor", modHardenedSpruce.hardened_spruce_trapdoor);
    public static final DeferredItem<StandingAndWallBlockItem> HARDENED_SPRUCE_SIGN_ITEM =
            ITEMS.register("hardened_spruce_sign", id -> new StandingAndWallBlockItem(
                    modHardenedSpruce.hardened_spruce_sign.get(),
                    modHardenedSpruce.hardened_spruce_wall_sign.get(),
                    Direction.DOWN,
                    new Item.Properties()
                            .setId(ResourceKey.create(Registries.ITEM, id))
                            .useBlockDescriptionPrefix()
            ));
    public static final DeferredItem<HangingSignItem> HARDENED_SPRUCE_HANGING_SIGN_ITEM =
            ITEMS.register("hardened_spruce_hanging_sign", id -> new HangingSignItem(
                    modHardenedSpruce.hardened_spruce_hanging_sign.get(),
                    modHardenedSpruce.hardened_spruce_wall_hanging_sign.get(),
                    new Item.Properties()
                            .setId(ResourceKey.create(Registries.ITEM, id))
                            .useBlockDescriptionPrefix()
            ));
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_LEAVES_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_leaves", modHardenedSpruce.hardened_spruce_leaves);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_SAPLING_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_sapling", modHardenedSpruce.hardened_spruce_sapling);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_SHELF_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_shelf", modHardenedSpruce.hardened_spruce_shelf);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_FENCE_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_fence", modHardenedSpruce.hardened_spruce_fence);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_FENCE_GATE_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_fence_gate", modHardenedSpruce.hardened_spruce_fence_gate);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_SLAB_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_slab", modHardenedSpruce.hardened_spruce_slab);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_STAIRS_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_stairs", modHardenedSpruce.hardened_spruce_stairs);
    public static final DeferredItem<BlockItem> HARDENED_SPRUCE_BUTTON_ITEM =
            ITEMS.registerSimpleBlockItem("hardened_spruce_button", modHardenedSpruce.hardened_spruce_button);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
