package com.jespacito.mixin;

import com.google.common.collect.ImmutableList;
import com.jespacito.Initializers.CryptechBlocks;
import ivangeevo.sturdy_trees.block.SturdyTreesBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import techreborn.init.TRContent;
import techreborn.world.RubberTreeSpikeDecorator;

import java.util.List;
import java.util.function.BiConsumer;

@Mixin(StraightTrunkPlacer.class)
public abstract class StraightTrunkPlacerMixin extends TrunkPlacer {
    public StraightTrunkPlacerMixin(int i, int j, int k) {
        super(i, j, k);
    }

    @Unique
    private Block getStumpBlockForLog(Block logBlock) {
        if (logBlock == Blocks.OAK_LOG) {
            return SturdyTreesBlocks.STUMP_OAK;
        } else if (logBlock == Blocks.BIRCH_LOG) {
            return SturdyTreesBlocks.STUMP_BIRCH;
        } else if (logBlock == Blocks.SPRUCE_LOG) {
            return SturdyTreesBlocks.STUMP_SPRUCE;
        } else if (logBlock == TRContent.RUBBER_LOG) {
            return CryptechBlocks.rubberStump;
        } else {
            return logBlock == Blocks.JUNGLE_LOG ? SturdyTreesBlocks.STUMP_JUNGLE : Blocks.AIR;
        }
    }

    @Inject(
            method = {"generate"},
            at = {@At("HEAD")},
            cancellable = true,
            order = 5
    )
    private void injectedGenerate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config, CallbackInfoReturnable<List<FoliagePlacer.TreeNode>> cir) {
        Block logBlock = config.trunkProvider.get(random, startPos).getBlock();
        Block stumpBlock = this.getStumpBlockForLog(logBlock);
        if (logBlock.getDefaultState().isIn(ivangeevo.sturdy_trees.tag.SturdyTreesTags.Blocks.STRAIGHT_TRUNK_TREES)) {
            StraightTrunkPlacer.setToDirt(world, replacer, random, startPos.down(), config);

            for(int i = 0; i < height; ++i) {
                this.getAndSetState(world, replacer, random, startPos.up(i), config);
            }

            replacer.accept(startPos, stumpBlock.getDefaultState());
            cir.setReturnValue(ImmutableList.of(new FoliagePlacer.TreeNode(startPos.up(height), 0, false)));
        }
    }
}