package net.bytem0use.settled_dust.common.init;

import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.blocks.ArtifactBindingTable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;

public class SettledDustBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(SettledDust.MOD_ID);

    public static final DeferredBlock<Block> CREEPER_SANDSTONE_ENGRAVINGS = registerBlock("creeper_sandstone_engravings",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.SAND)));

    public static final DeferredBlock<Block> ZOMBIE_SANDSTONE_ENGRAVINGS = registerBlock("zombie_sandstone_engravings",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.SAND)));

    public static final DeferredBlock<Block> ENDERMAN_SANDSTONE_ENGRAVINGS = registerBlock("enderman_sandstone_engravings",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.SAND)));

    public static final DeferredBlock<Block> ARTIFACT_BINDING_TABLE= registerBlock("artifact_binding_table",
            properties -> new ArtifactBindingTable(properties.strength(2F).requiresCorrectToolForDrops()));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        SettledDustItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
