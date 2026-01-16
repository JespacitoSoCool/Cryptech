package com.jespacito.tileEntity;

import com.jespacito.Initializers.CryptechBlocks;
import com.jespacito.blocks.CorruptedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class BlockTileCorruption extends BlockEntity {

    private @Nullable BlockState originalState;

    public BlockTileCorruption(BlockPos pos, BlockState state) {
        super(CryptechBlocks.CORRUPTION_BLOCK_ENTITY_TYPE, pos, state);
    }

    public void setOriginal(BlockState state) {
        this.originalState = state;
        markDirty();
    }

    public void restoreOriginal() {
        if (originalState != null && world != null) {
            world.setBlockState(pos, originalState);
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        if (originalState != null) {
            nbt.put("OriginalBlockState", NbtHelper.fromBlockState(originalState));
        }
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);

        if (nbt.contains("OriginalBlockState")) {
            NbtCompound blockStateNbt = nbt.getCompound("OriginalBlockState");

            Optional<RegistryWrapper.Impl<Block>> blockRegistryWrapper = registryLookup.getOptionalWrapper(Registries.BLOCK.getKey());

            RegistryWrapper<Block> blockRegistry = blockRegistryWrapper.orElseThrow(() -> new IllegalStateException("Block registry not found"));

            originalState = NbtHelper.toBlockState(blockRegistry, blockStateNbt);
        }
    }


    @Nullable
    public BlockState getOriginalBlockState() {
        return originalState;
    }
}
