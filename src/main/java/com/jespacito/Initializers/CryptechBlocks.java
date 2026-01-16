package com.jespacito.Initializers;

import com.jespacito.blocks.*;
import com.jespacito.tileEntity.BlockTileCorruption;
import ivangeevo.sturdy_trees.SturdyTreesMod;
import ivangeevo.sturdy_trees.block.blocks.LogChewedBlock;
import ivangeevo.sturdy_trees.block.blocks.LogSpikeBlock;
import ivangeevo.sturdy_trees.block.blocks.LogStrippedBlock;
import ivangeevo.sturdy_trees.block.blocks.StumpBlock;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

public class CryptechBlocks {
    public static Block artery;
    public static Block corruptionBlock;
    public static Block corruptedLog;
    public static Block corruptedPlanks;
    public static Block corruptedBleedPressurePlate;
    public static Block corruptedBleedTrapdoor;
    public static Block corruptedBleedButton;
    public static Block corruptedBleedFence;
    public static Block corruptedBleedFenceGate;
    public static Block corruptedBleedStairs;
    public static Block corruptedBleedSlab;
    public static Block corruptedNylium;
    public static Block corruptedBlight;
    public static Block corruptedLeaves;
    public static Block congelatedWater;
    public static Block fleshstone;
    public static Block tendon;
    public static Block rubberStump;
    public static Block rubberVar1;
    public static Block rubberCrafting;
    public static Block rubberSpike;
    public static Block rubberChewed;
    public static Block rubberStripped;

    public static BlockEntityType<BlockTileCorruption> CORRUPTION_BLOCK_ENTITY_TYPE;

    public static void onInitialize() {
        artery = new Block(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.WART_BLOCK));
        corruptionBlock = new CorruptedBlock(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(6.0F).sounds(BlockSoundGroup.NETHERRACK));
        corruptedLog = new CorruptedBlockPillar(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_STEM));
        corruptedPlanks = new CorruptedBlock(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedPressurePlate = new CorruptedBlockPrePlate(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedTrapdoor = new CorruptedBlockTrapdoor(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedButton = new CorruptedBlockButton(BlockSetType.OAK, AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedFence = new CorruptedBlockFence(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedFenceGate = new CorruptedBlockFenceGate(WoodType.OAK, AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedStairs = new CorruptedBlockStairs(corruptedPlanks.getDefaultState(), AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedBleedSlab = new CorruptedBlockSlab(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WOOD));
        corruptedNylium = new CorruptedBlock(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WART));
        corruptedBlight = new CorruptedBlock(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(4.0F).sounds(BlockSoundGroup.NETHER_WART));
        corruptedLeaves = new CorruptedBlock(AbstractBlock.Settings.create()
                .mapColor(MapColor.RED).strength(2.0F).ticksRandomly().sounds(BlockSoundGroup.NETHER_WART)
                .nonOpaque().allowsSpawning(Blocks::canSpawnOnLeaves).suffocates(Blocks::never)
                .blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY)
                .solidBlock(Blocks::never));
        congelatedWater = new Block(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.NETHER_WART));
        fleshstone = new Block(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(5.0F).sounds(BlockSoundGroup.WART_BLOCK));
        tendon = new Block(AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(5.0F).sounds(BlockSoundGroup.NETHERRACK));
        rubberStump = createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD);
        rubberVar1 = createStump(MapColor.OAK_TAN, BlockSoundGroup.WOOD);
        rubberCrafting = createStumpCrafting(MapColor.SPRUCE_BROWN);
        rubberSpike = createSpike(MapColor.SPRUCE_BROWN, MapColor.BROWN);
        rubberChewed = createChewed(MapColor.SPRUCE_BROWN, MapColor.BROWN);
        rubberStripped = createStripped(MapColor.PALE_YELLOW, MapColor.OFF_WHITE);

        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "artery"), artery);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "artery"), new BlockItem(artery, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "congelated_water"), congelatedWater);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "congelated_water"), new BlockItem(congelatedWater, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "fleshstone"), fleshstone);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "fleshstone"), new BlockItem(fleshstone, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "tendon"), tendon);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "tendon"), new BlockItem(tendon, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "stump_rubber"), rubberStump);
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "stump_rubber_var1"), rubberVar1);
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "stump_rubber_crafting"), rubberCrafting);
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "log_rubber_spike"), rubberSpike);
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "log_rubber_chewed"), rubberChewed);
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "log_rubber_stripped"), rubberStripped);

        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bloodstone"), corruptionBlock);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bloodstone"), new BlockItem(corruptionBlock, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_log"), corruptedLog);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_log"), new BlockItem(corruptedLog, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_planks"), corruptedPlanks);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_planks"), new BlockItem(corruptedPlanks, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "nylium"), corruptedNylium);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "nylium"), new BlockItem(corruptedNylium, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "blight"), corruptedBlight);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "blight"), new BlockItem(corruptedBlight, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_leaves"), corruptedLeaves);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_leaves"), new BlockItem(corruptedLeaves, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_slab"), corruptedBleedSlab);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_slab"), new BlockItem(corruptedBleedSlab, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_stairs"), corruptedBleedStairs);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_stairs"), new BlockItem(corruptedBleedStairs, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_fence"), corruptedBleedFence);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_fence"), new BlockItem(corruptedBleedFence, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_fence_gate"), corruptedBleedFenceGate);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_fence_gate"), new BlockItem(corruptedBleedFenceGate, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_button"), corruptedBleedButton);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_button"), new BlockItem(corruptedBleedButton, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_pressure_plate"), corruptedBleedPressurePlate);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_pressure_plate"), new BlockItem(corruptedBleedPressurePlate, new Item.Settings()));
        Registry.register(Registries.BLOCK, Identifier.of("cryptech", "bleed_trapdoor"), corruptedBleedTrapdoor);
        Registry.register(Registries.ITEM, Identifier.of("cryptech", "bleed_trapdoor"), new BlockItem(corruptedBleedTrapdoor, new Item.Settings()));

        CORRUPTION_BLOCK_ENTITY_TYPE = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                Identifier.of("cryptech", "bloodstone"),
                FabricBlockEntityTypeBuilder.create(BlockTileCorruption::new, corruptionBlock, corruptedLog,corruptedPlanks,corruptedNylium,corruptedBlight,corruptedLeaves,
                        corruptedBleedStairs,corruptedBleedSlab,corruptedBleedFence,corruptedBleedFenceGate,corruptedBleedButton,corruptedBleedTrapdoor,corruptedBleedPressurePlate
                ).build(null)
        );

    }

    public static StumpBlock createStump(MapColor mapColor, BlockSoundGroup soundGroup) {
        return new StumpBlock(AbstractBlock.Settings.create().strength(50.0F, 2.0F).sounds(soundGroup).mapColor(mapColor).instrument(NoteBlockInstrument.BASS));
    }

    public static CraftingTableBlock createStumpCrafting(MapColor mapColor) {
        return new CraftingTableBlock(AbstractBlock.Settings.create().strength(50.0F, 2.0F).sounds(BlockSoundGroup.WOOD).mapColor(mapColor).instrument(NoteBlockInstrument.BASS));
    }

    public static LogStrippedBlock createStripped(MapColor topMapColor, MapColor sideMapColor) {
        return new LogStrippedBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable());
    }

    public static LogChewedBlock createChewed(MapColor topMapColor, MapColor sideMapColor) {
        return new LogChewedBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable());
    }

    public static LogSpikeBlock createSpike(MapColor topMapColor, MapColor sideMapColor) {
        return new LogSpikeBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().burnable());
    }

    public static LogStrippedBlock createBambooStripped(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup) {
        return new LogStrippedBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable());
    }

    public static LogChewedBlock createBambooChewed(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup) {
        return new LogChewedBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable());
    }

    public static LogSpikeBlock createBambooSpike(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup soundGroup) {
        return new LogSpikeBlock(AbstractBlock.Settings.create().mapColor((state) -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(soundGroup).nonOpaque().burnable());
    }

    private static Block registerBlockWithoutItem(String name, Block block) {
        return (Block)Registry.register(Registries.BLOCK, Identifier.of("cryptech", name), block);
    }

    private static Block registerBlock(String name, Block block, ItemGroup tab) {
        registerBlockItem(name, block, tab);
        return (Block)Registry.register(Registries.BLOCK, Identifier.of("cryptech", name), block);
    }

    private static Item registerBlockItem(String name, Block block, ItemGroup tab) {
        return (Item)Registry.register(Registries.ITEM, Identifier.of("cryptech", name), new BlockItem(block, new Item.Settings()));
    }
}