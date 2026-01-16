package com.jespacito.misc.handlers;

import btwr.btwr_sl.tag.BTWRConventionalTags;
import com.chongyu.crafttime.config.CommonConfig;
import com.chongyu.crafttime.worklevel.CraftingIngredient;
import com.chongyu.crafttime.worklevel.CraftingIngredients;
import com.chongyu.crafttime.worklevel.FurnaceIngredient;
import com.chongyu.crafttime.worklevel.FurnaceIngredients;
import com.jespacito.Initializers.CryptechBlocks;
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

public class CtCraftingIngredients {
    public static void init() {
        register("cryptech:copper_sword", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("cryptech:copper_shove", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("cryptech:copper_pickaxe", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("cryptech:copper_axe", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("cryptech:copper_hoe", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("cryptech:copper_knife", CraftingIngredient.FLINT_CRAFTING_TABLE);
        register("cryptech:iron_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("cryptech:gold_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("cryptech:ruby_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("cryptech:sapphire_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("cryptech:peridot_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("cryptech:bronze_knife", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("techreborn:ruby", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("techreborn:sapphire", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("techreborn:sapphire", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("techreborn:bronze", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("minecraft:furnace", CraftingIngredient.COPPER_CRAFTING_TABLE);
        registerFurnace("raw_lead", 2);
        registerFurnace("raw_tungsten", 2);
        registerFurnace("raw_silver", 2);
        registerFurnace("raw_nickel", 2);
        registerFurnace("raw_tin", 2);
        registerFurnace("raw_platinum", 2);
        registerFuel("nethercoal", 2);
        addCraftTime("nugget",35f);
        addCraftTime("pile",15f);
        addCraftTime("dust",15f);
        registerFurnace("minecraft:copper_ore", 0);
        registerFurnace("minecraft:iron_ore", 1);
        registerFurnace("minecraft:gold_ore", 1);
        registerFurnace("minecraft:raw_copper", 0);
        registerFurnace("minecraft:raw_iron", 1);
        registerFurnace("minecraft:raw_gold", 1);
        registerFurnace("minecraft:deepslate_iron_ore", 1);
        registerFurnace("minecraft:deepslate_copper_ore", 0);
        registerFurnace("minecraft:deepslate_gold_ore", 1);
        registerFurnace("minecraft:nether_gold_ore", 1);
        registerFurnace("techreborn:silver_ore", 1);
        registerFurnace("techreborn:tin_ore", 1);
        registerFurnace("techreborn:lead_ore", 1);
        registerFurnace("oritech:nickel_ore", 1);
        registerFurnace("oritech:platinum_ore", 1);
        registerFurnace("techreborn:raw_silver", 1);
        registerFurnace("techreborn:raw_tin", 1);
        registerFurnace("techreborn:raw_lead", 1);
        registerFurnace("oritech:raw_nickel", 1);
        registerFurnace("oritech:raw_platinum", 1);
        registerFurnace("minecraft:deepslate_silver_ore", 1);
        registerFurnace("minecraft:deepslate_tin_ore", 1);
        registerFurnace("minecraft:deepslate_lead_ore", 1);
        registerFurnace("minecraft:deepslate_nickel_ore", 1);
        registerFurnace("minecraft:deepslate_platinum_ore", 1);
        registerFurnace("minecraft:iron_ingot", 0);
        register("crafttime:iron_crafting_table", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("crafttime:diamond_crafting_table", CraftingIngredient.IRON_CRAFTING_TABLE);
        register("crafttime:netherite_crafting_table", CraftingIngredient.DIAMOND_CRAFTING_TABLE);
        register("techreborn:basic_machine_frame", CraftingIngredient.COPPER_CRAFTING_TABLE);
        register("techreborn:compressor", CraftingIngredient.COPPER_CRAFTING_TABLE);
    }
    public static void register(String name, int workbench) {
        CraftingIngredients.register(name,workbench);
    }
    public static void registerFurnace(String name, int workbench) {
        FurnaceIngredients.register1(name,workbench);
    }
    public static void registerFuel(String name, int workbench) {
        FurnaceIngredients.register(name,workbench);
    }
    public static void addCraftTime(String name, float time) {
        CommonConfig.craftItemTimeMap.put(name,time);
    }
}