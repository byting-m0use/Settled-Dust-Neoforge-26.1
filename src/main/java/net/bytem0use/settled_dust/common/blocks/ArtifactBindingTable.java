package net.bytem0use.settled_dust.common.blocks;

import com.mojang.serialization.MapCodec;
import net.bytem0use.settled_dust.common.blocks.entities.ArtifactBindingTableBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class ArtifactBindingTable extends BaseEntityBlock {
    public static final MapCodec<ArtifactBindingTable> CODEC = simpleCodec(ArtifactBindingTable::new);
    public ArtifactBindingTable(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new ArtifactBindingTableBlockEntity(worldPosition, blockState);
    }
}
