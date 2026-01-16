package com.jespacito.blocks;

import com.cozary.nameless_trinkets.util.TrinketUtils;
import com.jespacito.Initializers.CryptechItems;
import com.jespacito.tileEntity.BlockTileCorruption;
import com.mojang.serialization.MapCodec;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CorruptedBlock extends BlockWithEntity {
    public static final BooleanProperty HAS_ORIGINAL = BooleanProperty.of("has_original");

    public CorruptedBlock(AbstractBlock.Settings settings, Boolean setDefState) {
        super(settings);
        if (setDefState) {
            this.setDefaultState(this.stateManager.getDefaultState().with(HAS_ORIGINAL, false));
        }
    }

    public CorruptedBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(HAS_ORIGINAL, false));
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return null;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(HAS_ORIGINAL);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new BlockTileCorruption(pos, state); // your custom block entity
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack toolStack) {
        if (!world.isClient && blockEntity instanceof BlockTileCorruption corruptionBe) {
            List<SlotEntryReference> stack = TrinketUtils.getEquippedTrinket(player, (Item) CryptechItems.reclamation_ring);
            boolean hasTrinket = !stack.isEmpty();
            if (!hasTrinket) return;
            BlockState original = corruptionBe.getOriginalBlockState();
            if (original != null) {
                List<ItemStack> drops = Block.getDroppedStacks(original, (ServerWorld)world, pos, null, player, toolStack);

                for (ItemStack drop : drops) {
                    Block.dropStack(world, pos, drop);
                }
                player.addExhaustion(0.3f);
                return;
            }
        }

        super.afterBreak(world, player, pos, state, blockEntity, toolStack);
    }


}
