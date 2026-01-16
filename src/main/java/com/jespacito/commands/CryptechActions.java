package com.jespacito.commands;

import com.cozary.nameless_trinkets.util.TrinketUtils;
import com.jespacito.Initializers.CryptechBlocks;
import com.jespacito.Initializers.CryptechItems;
import com.jespacito.blocks.CorruptedBlock;
import com.jespacito.tileEntity.BlockTileCorruption;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Property;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CryptechActions {
    private static final Map<Block, Block> CLEAR_CONVERSIONS = new HashMap<>();

    public static void register(Block from, Block to) {
        CLEAR_CONVERSIONS.put(from, to);
    }

    private static final Map<Block, Block> CORRUPT_CONVERSIONS = new HashMap<>();
    private static final Map<Block, Block> CORRUPT_CONVERSIONS_MANUAL = new HashMap<>();
    public static void register_cor(Block from, Block to) {
        CORRUPT_CONVERSIONS.put(from,to);
    }
    public static void register_cor_man(Block from, Block to) {
        CORRUPT_CONVERSIONS_MANUAL.put(from, to);
    }

    public static boolean tryToCure(ServerWorld world, BlockPos pos) {
        Block block = world.getBlockState(pos).getBlock();
        if (block instanceof CorruptedBlock) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof BlockTileCorruption corruptionBe) {
                BlockState original = corruptionBe.getOriginalBlockState();
                world.setBlockState(pos, original);
                return true;
            }
        }
        else if (CLEAR_CONVERSIONS.containsKey(block)) {
            Block to = CLEAR_CONVERSIONS.get(block);
            world.setBlockState(pos, to.getDefaultState());
            return true;
        }
        return false;
    }

    public static void apply(ServerWorld world, BlockPos center, int radius) {
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    BlockPos pos = center.add(x, y, z);
                    tryToCure(world,pos);
                }
            }
        }
    }

    public static void useSword(ServerWorld world, BlockPos center, Entity entity) {
        if (entity instanceof PlayerEntity plr) {
            apply(world,center,5);
            List<SlotEntryReference> stack = TrinketUtils.getEquippedTrinket(plr, (Item) CryptechItems.torment_grip);
            boolean hasTrinket = !stack.isEmpty();
            if (hasTrinket) {
                HungerManager yes = plr.getHungerManager();
                yes.setFoodLevel(yes.getFoodLevel()-3);
            } else {
                plr.damage(world.getDamageSources().outOfWorld(),5);
            }
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Comparable<T>> BlockState withCopiedProperty(BlockState target, BlockState source, Property<T> property) {
        return target.with((Property) property, source.get(property));
    }

    public static BlockState moveBlockStateButBlock(BlockState newState,BlockState oldState) {
        for (Property<?> property : oldState.getProperties()) {
            if (newState.contains(property)) {
                try {
                    newState = withCopiedProperty(newState, oldState, property);
                } catch (Exception ignored) {}
            }
        }
        return newState;
    }

    public static void corrupt(ServerWorld world, BlockPos center, int radius) {
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    BlockPos pos = center.add(x, y, z);
                    Block block = world.getBlockState(pos).getBlock();
                    if (CORRUPT_CONVERSIONS_MANUAL.containsKey(block)) {
                        Block to = CORRUPT_CONVERSIONS_MANUAL.get(block);
                        world.setBlockState(pos, to.getDefaultState());
                    }
                    else if (!world.isAir(pos) && CORRUPT_CONVERSIONS.containsKey(block) && !(world.getBlockEntity(pos) instanceof BlockTileCorruption)) {
                        Block to = CORRUPT_CONVERSIONS.get(block);
                        BlockState oldState = world.getBlockState(pos);
                        BlockState newState = to.getDefaultState();

                        for (Property<?> property : oldState.getProperties()) {
                            if (newState.contains(property)) {
                                try {
                                    newState = withCopiedProperty(newState, oldState, property);
                                } catch (Exception ignored) {}
                            }
                        }

                        world.setBlockState(pos, newState, Block.NOTIFY_ALL);

                        BlockEntity be = world.getBlockEntity(pos);
                        if (be instanceof BlockTileCorruption corruptionBe) {
                            corruptionBe.setOriginal(oldState);
                        }
                    }
                    else if (!world.isAir(pos) && world.getBlockEntity(pos) == null && !(world.getBlockEntity(pos) instanceof BlockTileCorruption) &&
                    (world.getBlockState(pos).getBlock() != CryptechBlocks.congelatedWater && world.getBlockState(pos).getBlock() != CryptechBlocks.fleshstone &&
                            world.getBlockState(pos).getBlock() != CryptechBlocks.artery && world.getBlockState(pos).getBlock() != CryptechBlocks.tendon
                             && world.getBlockState(pos).getLuminance() == 0)
                    ) {
                        BlockState old = world.getBlockState(pos);
                        world.setBlockState(pos, CryptechBlocks.corruptionBlock.getDefaultState(), Block.NOTIFY_ALL);

                        BlockEntity be = world.getBlockEntity(pos);
                        if (be instanceof BlockTileCorruption corruptionBe) {
                            corruptionBe.setOriginal(old);
                        }
                    }
                }
            }
        }
    }

    public static Block getBlock(ServerWorld world, String id) {
        Registry<Block> blockRegistry = world.getRegistryManager().get(RegistryKeys.BLOCK);
        return blockRegistry.get(Identifier.of(id));
    }

    public static final TagKey<Block> WOOD_PLANKS = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "planks"));
    public static final TagKey<Block> WOOD_LOGS = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "logs"));
    public static final TagKey<Block> DIRT = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "dirt"));
    public static final TagKey<Block> GRASS_BLOCK = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "grass_block"));
    public static final TagKey<Block> LEAVES = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "leaves"));
    public static final TagKey<Block> WOODEN_FENCES = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_fences"));
    public static final TagKey<Block> WOODEN_FENCE_GATES = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "fence_gates"));
    public static final TagKey<Block> WOODEN_BUTTONS = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_buttons"));
    public static final TagKey<Block> WOODEN_PRESSURE_PLATES = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_pressure_plates"));
    public static final TagKey<Block> WOODEN_SLAB = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_slabs"));
    public static final TagKey<Block> WOODEN_STAIR = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_stairs"));
    public static final TagKey<Block> WOODEN_TRAPDOOR = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "wooden_trapdoors"));

    public static void initialize() {
        register(CryptechBlocks.artery,Blocks.AIR);
        register(CryptechBlocks.congelatedWater,Blocks.WATER);
        register(Blocks.REDSTONE_WALL_TORCH,Blocks.WALL_TORCH);
        register(Blocks.REDSTONE_TORCH,Blocks.TORCH);
        register_cor_man(Blocks.WATER,CryptechBlocks.congelatedWater);
        register_cor_man(Blocks.TORCH,Blocks.REDSTONE_TORCH);
        register_cor_man(Blocks.WALL_TORCH,Blocks.REDSTONE_WALL_TORCH);
    }

    public static void postInit() {
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOOD_PLANKS)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedPlanks);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOOD_LOGS)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedLog);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(DIRT)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBlight);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(GRASS_BLOCK)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedNylium);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(LEAVES)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedLeaves);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_FENCES)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedFence);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_FENCE_GATES)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedFenceGate);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_BUTTONS)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedButton);
        }
        //for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_PRESSURE_PLATES)) {
            //Block block = entry.value();
            //register_cor(block,CryptechBlocks.corruptedBleedPressurePlate);
        //}
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_SLAB)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedSlab);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_STAIR)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedStairs);
        }
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(WOODEN_TRAPDOOR)) {
            Block block = entry.value();
            register_cor(block,CryptechBlocks.corruptedBleedTrapdoor);
        }
    }

    public static void loopBlocksInTag(TagKey<Block> tagKey) {
        for (RegistryEntry<Block> entry : Registries.BLOCK.iterateEntries(tagKey)) {
            Block block = entry.value();
        }
    }
}
