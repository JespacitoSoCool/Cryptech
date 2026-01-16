package com.jespacito.blocks;

import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.LeadItem;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;

import java.util.function.BiConsumer;

public class CorruptedBlockFenceGate extends CorruptedBlockHorFace {
    public static final BooleanProperty OPEN;
    public static final BooleanProperty POWERED;
    public static final BooleanProperty IN_WALL;
    protected static final VoxelShape Z_AXIS_SHAPE;
    protected static final VoxelShape X_AXIS_SHAPE;
    protected static final VoxelShape IN_WALL_Z_AXIS_SHAPE;
    protected static final VoxelShape IN_WALL_X_AXIS_SHAPE;
    protected static final VoxelShape Z_AXIS_COLLISION_SHAPE;
    protected static final VoxelShape X_AXIS_COLLISION_SHAPE;
    protected static final VoxelShape Z_AXIS_SIDES_SHAPE;
    protected static final VoxelShape X_AXIS_SIDES_SHAPE;
    protected static final VoxelShape Z_AXIS_CULL_SHAPE;
    protected static final VoxelShape X_AXIS_CULL_SHAPE;
    protected static final VoxelShape IN_WALL_Z_AXIS_CULL_SHAPE;
    protected static final VoxelShape IN_WALL_X_AXIS_CULL_SHAPE;
    private final WoodType type;

    public CorruptedBlockFenceGate(WoodType type, AbstractBlock.Settings settings) {
        super(settings);
        this.type = type;
        this.setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with(OPEN, false)).with(POWERED, false)).with(IN_WALL, false));
    }

    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if ((Boolean)state.get(IN_WALL)) {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.X ? IN_WALL_X_AXIS_SHAPE : IN_WALL_Z_AXIS_SHAPE;
        } else {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.X ? X_AXIS_SHAPE : Z_AXIS_SHAPE;
        }
    }

    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        Direction.Axis axis = direction.getAxis();
        if (((Direction)state.get(FACING)).rotateYClockwise().getAxis() != axis) {
            return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
        } else {
            boolean bl = this.isWall(neighborState) || this.isWall(world.getBlockState(pos.offset(direction.getOpposite())));
            return (BlockState)state.with(IN_WALL, bl);
        }
    }

    protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
        if ((Boolean)state.get(OPEN)) {
            return VoxelShapes.empty();
        } else {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.Z ? Z_AXIS_SIDES_SHAPE : X_AXIS_SIDES_SHAPE;
        }
    }

    protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if ((Boolean)state.get(OPEN)) {
            return VoxelShapes.empty();
        } else {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.Z ? Z_AXIS_COLLISION_SHAPE : X_AXIS_COLLISION_SHAPE;
        }
    }

    protected VoxelShape getCullingShape(BlockState state, BlockView world, BlockPos pos) {
        if ((Boolean)state.get(IN_WALL)) {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.X ? IN_WALL_X_AXIS_CULL_SHAPE : IN_WALL_Z_AXIS_CULL_SHAPE;
        } else {
            return ((Direction)state.get(FACING)).getAxis() == Direction.Axis.X ? X_AXIS_CULL_SHAPE : Z_AXIS_CULL_SHAPE;
        }
    }

    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        switch (type) {
            case LAND -> {
                return (Boolean)state.get(OPEN);
            }
            case WATER -> {
                return false;
            }
            case AIR -> {
                return (Boolean)state.get(OPEN);
            }
            default -> {
                return false;
            }
        }
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        World world = ctx.getWorld();
        BlockPos blockPos = ctx.getBlockPos();
        boolean bl = world.isReceivingRedstonePower(blockPos);
        Direction direction = ctx.getHorizontalPlayerFacing();
        Direction.Axis axis = direction.getAxis();
        boolean bl2 = axis == Direction.Axis.Z && (this.isWall(world.getBlockState(blockPos.west())) || this.isWall(world.getBlockState(blockPos.east()))) || axis == Direction.Axis.X && (this.isWall(world.getBlockState(blockPos.north())) || this.isWall(world.getBlockState(blockPos.south())));
        return (BlockState)((BlockState)((BlockState)((BlockState)this.getDefaultState().with(FACING, direction)).with(OPEN, bl)).with(POWERED, bl)).with(IN_WALL, bl2);
    }

    private boolean isWall(BlockState state) {
        return state.isIn(BlockTags.WALLS);
    }

    protected void onExploded(BlockState state, World world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
        if (explosion.canTriggerBlocks() && !(Boolean)state.get(POWERED)) {
            boolean bl = (Boolean)state.get(OPEN);
            world.setBlockState(pos, (BlockState)state.with(OPEN, !bl));
            world.playSound((PlayerEntity)null, pos, bl ? this.type.fenceGateClose() : this.type.fenceGateOpen(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
            world.emitGameEvent(bl ? GameEvent.BLOCK_CLOSE : GameEvent.BLOCK_OPEN, pos, GameEvent.Emitter.of(state));
        }

        super.onExploded(state, world, pos, explosion, stackMerger);
    }

    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!world.isClient) {
            boolean bl = world.isReceivingRedstonePower(pos);
            if ((Boolean)state.get(POWERED) != bl) {
                world.setBlockState(pos, (BlockState)((BlockState)state.with(POWERED, bl)).with(OPEN, bl), 2);
                if ((Boolean)state.get(OPEN) != bl) {
                    world.playSound((PlayerEntity)null, pos, bl ? this.type.fenceGateOpen() : this.type.fenceGateClose(), SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
                    world.emitGameEvent((Entity)null, bl ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
                }
            }

        }
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, OPEN, POWERED, IN_WALL});
    }

    public static boolean canWallConnect(BlockState state, Direction side) {
        return ((Direction)state.get(FACING)).getAxis() == side.rotateYClockwise().getAxis();
    }

    static {
        OPEN = Properties.OPEN;
        POWERED = Properties.POWERED;
        IN_WALL = Properties.IN_WALL;
        Z_AXIS_SHAPE = Block.createCuboidShape((double)0.0F, (double)0.0F, (double)6.0F, (double)16.0F, (double)16.0F, (double)10.0F);
        X_AXIS_SHAPE = Block.createCuboidShape((double)6.0F, (double)0.0F, (double)0.0F, (double)10.0F, (double)16.0F, (double)16.0F);
        IN_WALL_Z_AXIS_SHAPE = Block.createCuboidShape((double)0.0F, (double)0.0F, (double)6.0F, (double)16.0F, (double)13.0F, (double)10.0F);
        IN_WALL_X_AXIS_SHAPE = Block.createCuboidShape((double)6.0F, (double)0.0F, (double)0.0F, (double)10.0F, (double)13.0F, (double)16.0F);
        Z_AXIS_COLLISION_SHAPE = Block.createCuboidShape((double)0.0F, (double)0.0F, (double)6.0F, (double)16.0F, (double)24.0F, (double)10.0F);
        X_AXIS_COLLISION_SHAPE = Block.createCuboidShape((double)6.0F, (double)0.0F, (double)0.0F, (double)10.0F, (double)24.0F, (double)16.0F);
        Z_AXIS_SIDES_SHAPE = Block.createCuboidShape((double)0.0F, (double)5.0F, (double)6.0F, (double)16.0F, (double)24.0F, (double)10.0F);
        X_AXIS_SIDES_SHAPE = Block.createCuboidShape((double)6.0F, (double)5.0F, (double)0.0F, (double)10.0F, (double)24.0F, (double)16.0F);
        Z_AXIS_CULL_SHAPE = VoxelShapes.union(Block.createCuboidShape((double)0.0F, (double)5.0F, (double)7.0F, (double)2.0F, (double)16.0F, (double)9.0F), Block.createCuboidShape((double)14.0F, (double)5.0F, (double)7.0F, (double)16.0F, (double)16.0F, (double)9.0F));
        X_AXIS_CULL_SHAPE = VoxelShapes.union(Block.createCuboidShape((double)7.0F, (double)5.0F, (double)0.0F, (double)9.0F, (double)16.0F, (double)2.0F), Block.createCuboidShape((double)7.0F, (double)5.0F, (double)14.0F, (double)9.0F, (double)16.0F, (double)16.0F));
        IN_WALL_Z_AXIS_CULL_SHAPE = VoxelShapes.union(Block.createCuboidShape((double)0.0F, (double)2.0F, (double)7.0F, (double)2.0F, (double)13.0F, (double)9.0F), Block.createCuboidShape((double)14.0F, (double)2.0F, (double)7.0F, (double)16.0F, (double)13.0F, (double)9.0F));
        IN_WALL_X_AXIS_CULL_SHAPE = VoxelShapes.union(Block.createCuboidShape((double)7.0F, (double)2.0F, (double)0.0F, (double)9.0F, (double)13.0F, (double)2.0F), Block.createCuboidShape((double)7.0F, (double)2.0F, (double)14.0F, (double)9.0F, (double)13.0F, (double)16.0F));
    }
}
