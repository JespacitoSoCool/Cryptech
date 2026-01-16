package com.jespacito.blocks;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.*;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiConsumer;

public class CorruptedBlockButton extends CorruptedBlockWallMount {
    public static final BooleanProperty POWERED;
    private static final int field_31040 = 1;
    private static final int field_31041 = 2;
    protected static final int field_31042 = 2;
    protected static final int field_31043 = 3;
    protected static final VoxelShape CEILING_X_SHAPE;
    protected static final VoxelShape CEILING_Z_SHAPE;
    protected static final VoxelShape FLOOR_X_SHAPE;
    protected static final VoxelShape FLOOR_Z_SHAPE;
    protected static final VoxelShape NORTH_SHAPE;
    protected static final VoxelShape SOUTH_SHAPE;
    protected static final VoxelShape WEST_SHAPE;
    protected static final VoxelShape EAST_SHAPE;
    protected static final VoxelShape CEILING_X_PRESSED_SHAPE;
    protected static final VoxelShape CEILING_Z_PRESSED_SHAPE;
    protected static final VoxelShape FLOOR_X_PRESSED_SHAPE;
    protected static final VoxelShape FLOOR_Z_PRESSED_SHAPE;
    protected static final VoxelShape NORTH_PRESSED_SHAPE;
    protected static final VoxelShape SOUTH_PRESSED_SHAPE;
    protected static final VoxelShape WEST_PRESSED_SHAPE;
    protected static final VoxelShape EAST_PRESSED_SHAPE;
    private final BlockSetType blockSetType;

    public CorruptedBlockButton(BlockSetType blockSetType, AbstractBlock.Settings settings) {
        super(settings.sounds(blockSetType.soundType()));
        this.blockSetType = blockSetType;
        this.setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with(FACING, Direction.NORTH)).with(POWERED, false)).with(FACE, BlockFace.WALL));
    }

    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        Direction direction = (Direction)state.get(FACING);
        boolean bl = (Boolean)state.get(POWERED);
        switch ((BlockFace)state.get(FACE)) {
            case FLOOR:
                if (direction.getAxis() == Direction.Axis.X) {
                    return bl ? FLOOR_X_PRESSED_SHAPE : FLOOR_X_SHAPE;
                }

                return bl ? FLOOR_Z_PRESSED_SHAPE : FLOOR_Z_SHAPE;
            case WALL:
                VoxelShape var10000;
                switch (direction) {
                    case EAST:
                        var10000 = bl ? EAST_PRESSED_SHAPE : EAST_SHAPE;
                        break;
                    case WEST:
                        var10000 = bl ? WEST_PRESSED_SHAPE : WEST_SHAPE;
                        break;
                    case SOUTH:
                        var10000 = bl ? SOUTH_PRESSED_SHAPE : SOUTH_SHAPE;
                        break;
                    case NORTH:
                    case UP:
                    case DOWN:
                        var10000 = bl ? NORTH_PRESSED_SHAPE : NORTH_SHAPE;
                        break;
                    default:
                        throw new MatchException((String)null, (Throwable)null);
                }

                return var10000;
            case CEILING:
            default:
                if (direction.getAxis() == Direction.Axis.X) {
                    return bl ? CEILING_X_PRESSED_SHAPE : CEILING_X_SHAPE;
                } else {
                    return bl ? CEILING_Z_PRESSED_SHAPE : CEILING_Z_SHAPE;
                }
        }
    }


    protected void playClickSound(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, boolean powered) {
        world.playSound(powered ? player : null, pos, this.getClickSound(powered), SoundCategory.BLOCKS);
    }

    protected SoundEvent getClickSound(boolean powered) {
        return powered ? this.blockSetType.buttonClickOn() : this.blockSetType.buttonClickOff();
    }

    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (!moved && !state.isOf(newState.getBlock())) {
            if ((Boolean)state.get(POWERED)) {
                this.updateNeighbors(state, world, pos);
            }

            super.onStateReplaced(state, world, pos, newState, moved);
        }
    }

    protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
        return (Boolean)state.get(POWERED) ? 15 : 0;
    }

    protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
        return (Boolean)state.get(POWERED) && getDirection(state) == direction ? 15 : 0;
    }

    protected boolean emitsRedstonePower(BlockState state) {
        return true;
    }

    private void updateNeighbors(BlockState state, World world, BlockPos pos) {
        world.updateNeighborsAlways(pos, this);
        world.updateNeighborsAlways(pos.offset(getDirection(state).getOpposite()), this);
    }

    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, POWERED, FACE});
    }

    static {
        POWERED = Properties.POWERED;
        CEILING_X_SHAPE = Block.createCuboidShape((double)6.0F, (double)14.0F, (double)5.0F, (double)10.0F, (double)16.0F, (double)11.0F);
        CEILING_Z_SHAPE = Block.createCuboidShape((double)5.0F, (double)14.0F, (double)6.0F, (double)11.0F, (double)16.0F, (double)10.0F);
        FLOOR_X_SHAPE = Block.createCuboidShape((double)6.0F, (double)0.0F, (double)5.0F, (double)10.0F, (double)2.0F, (double)11.0F);
        FLOOR_Z_SHAPE = Block.createCuboidShape((double)5.0F, (double)0.0F, (double)6.0F, (double)11.0F, (double)2.0F, (double)10.0F);
        NORTH_SHAPE = Block.createCuboidShape((double)5.0F, (double)6.0F, (double)14.0F, (double)11.0F, (double)10.0F, (double)16.0F);
        SOUTH_SHAPE = Block.createCuboidShape((double)5.0F, (double)6.0F, (double)0.0F, (double)11.0F, (double)10.0F, (double)2.0F);
        WEST_SHAPE = Block.createCuboidShape((double)14.0F, (double)6.0F, (double)5.0F, (double)16.0F, (double)10.0F, (double)11.0F);
        EAST_SHAPE = Block.createCuboidShape((double)0.0F, (double)6.0F, (double)5.0F, (double)2.0F, (double)10.0F, (double)11.0F);
        CEILING_X_PRESSED_SHAPE = Block.createCuboidShape((double)6.0F, (double)15.0F, (double)5.0F, (double)10.0F, (double)16.0F, (double)11.0F);
        CEILING_Z_PRESSED_SHAPE = Block.createCuboidShape((double)5.0F, (double)15.0F, (double)6.0F, (double)11.0F, (double)16.0F, (double)10.0F);
        FLOOR_X_PRESSED_SHAPE = Block.createCuboidShape((double)6.0F, (double)0.0F, (double)5.0F, (double)10.0F, (double)1.0F, (double)11.0F);
        FLOOR_Z_PRESSED_SHAPE = Block.createCuboidShape((double)5.0F, (double)0.0F, (double)6.0F, (double)11.0F, (double)1.0F, (double)10.0F);
        NORTH_PRESSED_SHAPE = Block.createCuboidShape((double)5.0F, (double)6.0F, (double)15.0F, (double)11.0F, (double)10.0F, (double)16.0F);
        SOUTH_PRESSED_SHAPE = Block.createCuboidShape((double)5.0F, (double)6.0F, (double)0.0F, (double)11.0F, (double)10.0F, (double)1.0F);
        WEST_PRESSED_SHAPE = Block.createCuboidShape((double)15.0F, (double)6.0F, (double)5.0F, (double)16.0F, (double)10.0F, (double)11.0F);
        EAST_PRESSED_SHAPE = Block.createCuboidShape((double)0.0F, (double)6.0F, (double)5.0F, (double)1.0F, (double)10.0F, (double)11.0F);
    }
}
