package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.blocks.entities.ArtifactBindingTableBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SettledDustBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SettledDust.MOD_ID);

    public static final Supplier<BlockEntityType<ArtifactBindingTableBlockEntity>> ARTIFACT_BINDING_BE =
            BLOCK_ENTITIES.register("artifact_binding_be", () -> new BlockEntityType<>(
                    ArtifactBindingTableBlockEntity::new, SettledDustBlocks.ARTIFACT_BINDING_TABLE.get()));


    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
