package net.bytem0use.settled_dust.common.datagen;


import net.bytem0use.settled_dust.SettledDust;
import net.bytem0use.settled_dust.common.init.SettledDustBlocks;
import net.bytem0use.settled_dust.common.init.SettledDustItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, SettledDust.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(SettledDustItems.UNDEAD_HEART.get(), ModelTemplates.FLAT_ITEM);

        /* BLOCKS */
        blockModels.createTrivialCube(SettledDustBlocks.CREEPER_SANDSTONE_ENGRAVINGS.get());
        blockModels.createTrivialCube(SettledDustBlocks.ENDERMAN_SANDSTONE_ENGRAVINGS.get());
        blockModels.createTrivialCube(SettledDustBlocks.ZOMBIE_SANDSTONE_ENGRAVINGS.get());

    }
}
