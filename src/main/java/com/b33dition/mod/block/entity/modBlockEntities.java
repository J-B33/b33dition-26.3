package com.b33dition.mod.block.entity;

import com.b33dition.mod.block.hardenedspruce.modHardenedSpruce;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class modBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "b33dition");

    public static final Supplier<BlockEntityType<HardenedSpruceChestBlockEntity>> HARDENED_SPRUCE_CHEST =
            BLOCK_ENTITY_TYPES.register("hardened_spruce_chest",
                    id -> new BlockEntityType<>(HardenedSpruceChestBlockEntity::new, modHardenedSpruce.hardened_spruce_chest.get()));
    public static final Supplier<BlockEntityType<HardenedSpruceSignBlockEntity>> HARDENED_SPRUCE_SIGN =
            BLOCK_ENTITY_TYPES.register("hardened_spruce_sign",
                    id -> new BlockEntityType<>(HardenedSpruceSignBlockEntity::new,
                            modHardenedSpruce.hardened_spruce_sign.get(), modHardenedSpruce.hardened_spruce_wall_sign.get()));
    public static final Supplier<BlockEntityType<HardenedSpruceHangingSignBlockEntity>> HARDENED_SPRUCE_HANGING_SIGN =
            BLOCK_ENTITY_TYPES.register("hardened_spruce_hanging_sign",
                    id -> new BlockEntityType<>(HardenedSpruceHangingSignBlockEntity::new,
                            modHardenedSpruce.hardened_spruce_hanging_sign.get(),
                            modHardenedSpruce.hardened_spruce_wall_hanging_sign.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }

    public static class HardenedSpruceChestBlockEntity extends ChestBlockEntity {
        public HardenedSpruceChestBlockEntity(BlockPos pos, BlockState state) {
            super(HARDENED_SPRUCE_CHEST.get(), pos, state);
        }
    }

    public static class HardenedSpruceSignBlockEntity extends SignBlockEntity {
        public HardenedSpruceSignBlockEntity(BlockPos pos, BlockState state) {
            super(HARDENED_SPRUCE_SIGN.get(), pos, state);
        }
    }

    public static class HardenedSpruceHangingSignBlockEntity extends SignBlockEntity {
        public HardenedSpruceHangingSignBlockEntity(BlockPos pos, BlockState state) {
            super(HARDENED_SPRUCE_HANGING_SIGN.get(), pos, state);
        }

        @Override
        public int getTextLineHeight() {
            return 9;
        }

        @Override
        public int getMaxTextLineWidth() {
            return 60;
        }

        @Override
        public SoundEvent getSignInteractionFailedSoundEvent() {
            return SoundEvents.WAXED_HANGING_SIGN_INTERACT_FAIL;
        }
    }
}
