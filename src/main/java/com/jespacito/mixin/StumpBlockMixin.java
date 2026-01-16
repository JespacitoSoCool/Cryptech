package com.jespacito.mixin;

import com.jespacito.Initializers.CryptechBlocks;
import ivangeevo.sturdy_trees.block.blocks.StumpBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(StumpBlock.class)
public class StumpBlockMixin {
    @Inject(method = "tryConvert", at = @At("HEAD"), remap = false)
    private void injected(World world, BlockPos pos, BlockState state, PlayerEntity player, CallbackInfo ci) {
        StumpBlock thisObject = (StumpBlock)(Object)this;
        if (state.isOf(CryptechBlocks.rubberStump)) {
            world.setBlockState(pos, CryptechBlocks.rubberVar1.getDefaultState());
        }

        if (state.isOf(CryptechBlocks.rubberVar1)) {
            world.setBlockState(pos, CryptechBlocks.rubberCrafting.getDefaultState());
        }
    }
}