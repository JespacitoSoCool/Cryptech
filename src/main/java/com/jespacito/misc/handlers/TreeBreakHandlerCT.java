package com.jespacito.misc.handlers;

import btwr.btwr_sl.tag.BTWRConventionalTags;
import com.jespacito.Initializers.CryptechBlocks;
import ivangeevo.sturdy_trees.TreeBreakHandler;
import ivangeevo.sturdy_trees.block.SturdyTreesBlocks;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import techreborn.init.TRContent;

import java.util.HashMap;
import java.util.Map;

public class TreeBreakHandlerCT {
    private static final Map<Block, Block> logToStrippedLogMap = new HashMap<>();

    public TreeBreakHandlerCT() {
    }

    public static void registerBreakEvent() {
        PlayerBlockBreakEvents.AFTER.register(TreeBreakHandlerCT::onBlockDestroyed);
    }

    private static void onBlockDestroyed(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity) {
        Block strippedLog = (Block)logToStrippedLogMap.get(state.getBlock());
        if (strippedLog != null) {
            handleLogBreak(world, pos, state, player, strippedLog);
        }

    }

    private static void handleLogBreak(World world, BlockPos pos, BlockState state, PlayerEntity player, Block strippedLog) {
        boolean isFullyBreakingAxe = player.getWeaponStack().isIn(BTWRConventionalTags.Items.AXES_HARVEST_FULL_BLOCK);
        if (!isFullyBreakingAxe && !player.isCreative()) {
            world.setBlockState(pos, strippedLog.getStateWithProperties((BlockState)strippedLog.getDefaultState().with(Properties.AXIS, (Direction.Axis)state.get(Properties.AXIS))));
        } else {
            world.setBlockState(pos, Blocks.AIR.getDefaultState());
        }

    }

    static {
        logToStrippedLogMap.put(TRContent.RUBBER_LOG, CryptechBlocks.rubberStripped);
    }
}
