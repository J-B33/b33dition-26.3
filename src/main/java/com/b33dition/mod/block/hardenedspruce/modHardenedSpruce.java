package com.b33dition.mod.block.hardenedspruce;

import com.b33dition.mod.block.entity.modBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;

public class modHardenedSpruce {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("b33dition");

    public static final BlockSetType BLOCK_SET_TYPE =
            BlockSetType.register(new BlockSetType("b33dition:hardened_spruce"));
    public static final WoodType WOOD_TYPE =
            WoodType.register(new WoodType("b33dition:hardened_spruce", BLOCK_SET_TYPE));

    public static final DeferredBlock<RotatedPillarBlock> hardened_spruce_log = BLOCKS.register(
            "hardened_spruce_log",
            id -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .mapColor(Blocks.SPRUCE_LOG.defaultMapColor())
                    .destroyTime(1.0f)
                    .explosionResistance(6.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 7)
                    .overrideLootTable(lootTable("hardened_spruce_log"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_plank = BLOCKS.register(
            "hardened_spruce_plank",
            id -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_plank"))
            ));
    public static final DeferredBlock<SaplingBlock> hardened_spruce_sapling = BLOCKS.register(
            "hardened_spruce_sapling",
            id -> new SaplingBlock(TreeGrower.SPRUCE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SAPLING)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_sapling"))
            ) {});
    public static final DeferredBlock<Block> hardened_spruce_shelf = BLOCKS.register(
            "hardened_spruce_shelf",
            id -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS)
                    .noOcclusion()
                    .noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_shelf"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_door = BLOCKS.register(
            "hardened_spruce_door",
            id -> new DoorBlock(BLOCK_SET_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_DOOR)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_door"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_chest = BLOCKS.register(
            "hardened_spruce_chest",
            id -> new ChestBlock(
                    () -> modBlockEntities.HARDENED_SPRUCE_CHEST.get(),
                    SoundEvents.CHEST_OPEN,
                    SoundEvents.CHEST_CLOSE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CHEST)
                            .setId(ResourceKey.create(Registries.BLOCK, id))
                            .overrideLootTable(lootTable("hardened_spruce_chest"))
            ) {
                @Override
                public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
                    return new modBlockEntities.HardenedSpruceChestBlockEntity(pos, state);
                }
            }
    );
    public static final DeferredBlock<Block> hardened_spruce_trapdoor = BLOCKS.register(
            "hardened_spruce_trapdoor",
            id -> new TrapDoorBlock(BLOCK_SET_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_TRAPDOOR)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_trapdoor"))
            ));
    public static final DeferredBlock<StandingSignBlock> hardened_spruce_sign = BLOCKS.register(
            "hardened_spruce_sign",
            id -> new StandingSignBlock(WOOD_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SIGN)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_sign"))
            ) {
                @Override
                public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
                    return new modBlockEntities.HardenedSpruceSignBlockEntity(pos, state);
                }

                @Override
                public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
                        Level level, BlockState state, BlockEntityType<T> type) {
                    return createTickerHelper(type, modBlockEntities.HARDENED_SPRUCE_SIGN.get(), SignBlockEntity::tick);
                }
            }
    );
    public static final DeferredBlock<WallSignBlock> hardened_spruce_wall_sign = BLOCKS.register(
            "hardened_spruce_wall_sign",
            id -> new WallSignBlock(WOOD_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_WALL_SIGN)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_wall_sign"))
            ) {
                @Override
                public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
                    return new modBlockEntities.HardenedSpruceSignBlockEntity(pos, state);
                }

                @Override
                public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
                        Level level, BlockState state, BlockEntityType<T> type) {
                    return createTickerHelper(type, modBlockEntities.HARDENED_SPRUCE_SIGN.get(), SignBlockEntity::tick);
                }
            }
    );
    public static final DeferredBlock<CeilingHangingSignBlock> hardened_spruce_hanging_sign = BLOCKS.register(
            "hardened_spruce_hanging_sign",
            id -> new CeilingHangingSignBlock(WOOD_TYPE, BlockBehaviour.Properties.of()
                    .mapColor(Blocks.SPRUCE_LOG.defaultMapColor())
                    .forceSolidOn()
                    .noCollision()
                    .strength(1.0f)
                    .ignitedByLava()
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_hanging_sign"))
            ) {
                @Override
                public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
                    return new modBlockEntities.HardenedSpruceHangingSignBlockEntity(pos, state);
                }

                @Override
                public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
                        Level level, BlockState state, BlockEntityType<T> type) {
                    return createTickerHelper(type, modBlockEntities.HARDENED_SPRUCE_HANGING_SIGN.get(), SignBlockEntity::tick);
                }
            }
    );
    public static final DeferredBlock<WallHangingSignBlock> hardened_spruce_wall_hanging_sign = BLOCKS.register(
            "hardened_spruce_wall_hanging_sign",
            id -> new WallHangingSignBlock(WOOD_TYPE, BlockBehaviour.Properties.of()
                    .mapColor(Blocks.SPRUCE_LOG.defaultMapColor())
                    .forceSolidOn()
                    .noCollision()
                    .strength(1.0f)
                    .ignitedByLava()
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_wall_hanging_sign"))
            ) {
                @Override
                public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
                    return new modBlockEntities.HardenedSpruceHangingSignBlockEntity(pos, state);
                }

                @Override
                public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
                        Level level, BlockState state, BlockEntityType<T> type) {
                    return createTickerHelper(type, modBlockEntities.HARDENED_SPRUCE_HANGING_SIGN.get(), SignBlockEntity::tick);
                }
            }
    );
    public static final DeferredBlock<LeavesBlock> hardened_spruce_leaves = BLOCKS.register(
            "hardened_spruce_leaves",
            id -> new LeavesBlock(AmbientLeavesBlockSoundPlayer.noAmbientSound(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating((state, level, pos) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
                    .isRedstoneConductor((state, level, pos) -> false)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_leaves"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_fence = BLOCKS.register(
            "hardened_spruce_fence",
            id -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_FENCE)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_fence"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_fence_gate = BLOCKS.register(
            "hardened_spruce_fence_gate",
            id -> new FenceGateBlock(WOOD_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_FENCE_GATE)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_fence_gate"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_slab = BLOCKS.register(
            "hardened_spruce_slab",
            id -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_SLAB)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_slab"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_stairs = BLOCKS.register(
            "hardened_spruce_stairs",
            id -> new StairBlock(hardened_spruce_plank.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_STAIRS)
                            .setId(ResourceKey.create(Registries.BLOCK, id))
                            .overrideLootTable(lootTable("hardened_spruce_stairs"))
            ));
    public static final DeferredBlock<Block> hardened_spruce_button = BLOCKS.register(
            "hardened_spruce_button",
            id -> new ButtonBlock(BLOCK_SET_TYPE, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_BUTTON)
                    .setId(ResourceKey.create(Registries.BLOCK, id))
                    .overrideLootTable(lootTable("hardened_spruce_button"))
            ));

    private static Optional<ResourceKey<LootTable>> lootTable(String name) {
        return Optional.of(ResourceKey.create(
                Registries.LOOT_TABLE,
                Identifier.fromNamespaceAndPath("b33dition", "blocks/hardened_spruce/" + name)
        ));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
