package com.jespacito.mixin;

import com.jespacito.Initializers.CryptechBlocks;
import ivangeevo.sturdy_trees.TreeBreakHandler;
import net.minecraft.block.Blocks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import techreborn.init.TRContent;

import java.util.Map;

@Mixin(TreeBreakHandler.class)
public class TreeBreakHandlerMixin {
    @Final
    @Mutable
    @Shadow
    private static Map logToStrippedLogMap;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void addCryptechLogs(CallbackInfo ci) {
        logToStrippedLogMap.put(TRContent.RUBBER_LOG, CryptechBlocks.rubberStripped);
    }
}