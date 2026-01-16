package com.jespacito.mixin;

import com.chongyu.crafttime.config.CommonConfig;
import com.chongyu.crafttime.mixin.tables.AbstractFurnaceEntityMixin;
import com.chongyu.crafttime.register.BlockInit;
import com.chongyu.crafttime.worklevel.FurnaceIngredient;
import com.chongyu.crafttime.worklevel.FurnaceIngredients;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Util;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import techreborn.init.TRContent;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

@Mixin({AbstractFurnaceBlockEntity.class})
public abstract class AbsFurnaceMixin extends BlockEntity {

    public AbsFurnaceMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Unique
    int level0 = 0;//物品
    @Unique
    int level = 0;//燃料
    @Shadow
    int burnTime;

    @Shadow
    protected abstract boolean isBurning();

    @Shadow
    protected DefaultedList<ItemStack> inventory;
    @Inject(at = @At("RETURN"), method = "<init>")
    public void Constructor(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state, RecipeType<? extends AbstractCookingRecipe> recipeType, CallbackInfo info) {

    }

    @Inject(at = @At("HEAD"), method = "getFuelTime", cancellable = true)
    public void getFuelTime(ItemStack fuel, CallbackInfoReturnable<Integer> ca) {
        if (this.getWorld() != null) {
            Block block = this.world.getBlockState(this.pos).getBlock();

            ItemStack itemStack = (ItemStack) this.inventory.get(0);
            Item item0 = itemStack.getItem();
            String name0 = Registries.ITEM.getId(item0).toString();
            Item item = fuel.getItem();
            String name = Registries.ITEM.getId(item).toString();
            level0 = 0;
            level = 0;

            if(FurnaceIngredients.modItem_ingredients.keySet().contains(name0)){
                level0 = FurnaceIngredients.modItem_ingredients.get(name0).workLevel;
            }else {
                if (name0.contains("ore") && !name0.contains("deepslate") && !name0.contains("minecraft")) {
                    level0 = 1;
                }else  if (name0.contains("aliveandwell") && name0.contains("deep_raw") && !name0.contains("minecraft:")) {
                    level0 = 2;
                }
                else if (name0.contains("raw_copper") && name0.contains("minecraft:")) {
                    level0 = 1;
                }
                else if (name0.contains("raw_iron") && name0.contains("minecraft:")) {
                    level0 = 1;
                }
                else if (name0.contains("raw_gold") && name0.contains("minecraft:")) {
                    level0 = 1;
                }
                else if (name0.contains("iron_block") || name0.contains("copper_block")) {
                    level0 = 2;
                }
                else if (name0.contains("deepslate") && name0.contains("ore") && !name0.contains("minecraft")) {
                    level0 = 2;
                }
                else if (name0.equals("gobber2:gobber2_ore") ) {
                    level0 = 2;
                }
                else if (name0.equals("minecraft:iron_ingot") ) {
                    level0 = 2;
                }
                else if (name0.equals("gobber2:gobber2_ore_nether") ) {
                    level0 = 3;
                }
                else if (name0.contains("_mithril") && name0.contains("aliveandwell:")) {
                    level0 = 2;
                }
                else if (name0.contains("_adamantium") && name0.contains("aliveandwell:")) {
                    level0 = 3;
                }
                else if(CommonConfig.itemFurnaceLevelMap.containsKey(name0)){
                    level0 = CommonConfig.itemFurnaceLevelMap.get(name0);
                }

            }
//            for (String name01 : FurnaceIngredients.modItem_ingredients.keySet()) {
//                if (name01.equals(name0)) {
//                    level0 = FurnaceIngredients.modItem_ingredients.get(name01).workLevel;
//                }
//
//
//            }

            if(FurnaceIngredients.modFuel_ingredients.containsKey(name)){
                level = FurnaceIngredients.modFuel_ingredients.get(name).workLevel;
            } else if(name.contains("coal") && !name.contains("charcoal")){
                level = 1;
            } else level = CommonConfig.fuelItemLevelMap.getOrDefault(name, 0);

            if (name.contains("coal") && !name.contains("charcoal")) {
                ca.setReturnValue(801);
            }else if(!(item==Items.LAVA_BUCKET || item==Items.BLAZE_ROD) && !name.contains("minecraft")){
                ca.setReturnValue(150);
            }
            if (block == BlockInit.CLAY_FURNACE) {
                if (level > 0 || level0 > level) {
                    if (this.isBurning()) {
                        this.burnTime = 0;
                    }
                    ca.setReturnValue(0);
                }
            }

            if (block == Blocks.FURNACE || block==Blocks.BLAST_FURNACE) {
                if (level > 1 || level0 > level) {
                    if (this.isBurning()) {
                        this.burnTime = 0;
                    }
                    ca.setReturnValue(0);
                }
            }
            if (block == BlockInit.OBSIDIAN_FURNACE) {
                if (level > 2 || level0 > level) {
                    if (this.isBurning()) {
                        this.burnTime = 0;
                    }
                    ca.setReturnValue(0);
                }
            }
            if (block == BlockInit.NETHERRACK_FURNACE) {
                if (level0 > level) {
                    if (this.isBurning()) {
                        this.burnTime = 0;
                    }
                    ca.setReturnValue(0);
                }
            }
            if (block == TRContent.Machine.IRON_FURNACE.block || block== TRContent.Machine.ELECTRIC_FURNACE.block) {
                if (level > 2 || level0 > level) {
                    if (this.isBurning()) {
                        this.burnTime = 0;
                    }
                    ca.setReturnValue(0);
                }
            }

//            if(Registry.BLOCK.getId(block).toString().equals("modern_industrialization:bronze_furnace")
//            || Registry.BLOCK.getId(block).toString().equals("modern_industrialization:steel_furnace")
//            || Registry.BLOCK.getId(block).toString().equals("modern_industrialization:electric_furnace")){
//                if (name.equals("gobber2:gobber2_ore") || name.equals("gobber2:gobber2_ore_nether") || name.equals("minecraft:ancient_debris")) {
//                    ca.setReturnValue(0);
//                }
//            }

        }
    }

    @Inject(at = @At("HEAD"), method = "getCookTime", cancellable = true)
    private static void getCookTime(World world, AbstractFurnaceBlockEntity furnace, CallbackInfoReturnable<Integer> ca)  {
        Item item;
        if (world != null) {
            Block block = world.getBlockState(furnace.getPos()).getBlock();
            AbsFurnaceMixin mixin = (AbsFurnaceMixin) (Object) furnace;

            ItemStack itemStack0 = (ItemStack) mixin.inventory.get(0);
            Item item0 = itemStack0.getItem();
            String name0 = Registries.ITEM.getId(item0).toString();

            ItemStack itemStack = mixin.inventory.get(1);
            item = itemStack.getItem();
            String name = Registries.ITEM.getId(item).toString();

            int time =160;

            if (itemStack0.get(DataComponentTypes.FOOD) != null) {
                time = 99;
            }

            if (name0.contains("_ore") && !name0.contains("deepslate")) {
                time=200;
            }else if (name0.contains("aliveandwell") && name0.contains("deep_raw") && !name0.contains("minecraft:")) {
                time=802;
            }
            else if (name0.contains("iron_block") || name0.contains("copper_block")) {
                time=802;
            }
            else if (name0.contains("deepslate") && name0.contains("_ore")) {
                time=802;
            }
            else  if (name0.equals("minecraft:iron_ingot")) {
                time=802;
            }
            else if (name0.contains("minecraft:ancient_debris")) {
                time=8010;
            }
            else if (name0.contains("gobber2_ore") && name0.contains("gobber2:")) {
                time=8022;
            }
            else if (name0.contains("_mithril") && name0.contains("aliveandwell:")) {
                time=802;
            }
            else if (name0.contains("_adamantium") && name0.contains("aliveandwell:")) {
                time=8022;
            }
            else if(CommonConfig.itemCooktimeMap.containsKey(name0)){
                time = CommonConfig.itemCooktimeMap.get(name0);
            }

            if (block == Blocks.FURNACE || block == BlockInit.CLAY_FURNACE || block == TRContent.Machine.ELECTRIC_FURNACE.block || block == TRContent.Machine.IRON_FURNACE.block || block == TRContent.Machine.IRON_ALLOY_FURNACE.block) {
                ca.setReturnValue(time);
            }
            if (block == BlockInit.OBSIDIAN_FURNACE) {
                ca.setReturnValue(time/5);
            }

            if (block == BlockInit.NETHERRACK_FURNACE) {
                ca.setReturnValue(time/10);
            }

//            if(Registry.BLOCK.getId(block).toString().equals("modern_industrialization:bronze_furnace")
//                    || Registry.BLOCK.getId(block).toString().equals("modern_industrialization:steel_furnace")
//                    || Registry.BLOCK.getId(block).toString().equals("modern_industrialization:electric_furnace")){
//                if (name.equals("gobber2:gobber2_ore") || name.equals("gobber2:gobber2_ore_nether") || name.equals("minecraft:ancient_debris")) {
//                    ca.setReturnValue(0);
//                }
//            }
        }
    }

    @Shadow
    private static boolean isNonFlammableWood(Item item) {
        return item.getRegistryEntry().isIn(ItemTags.NON_FLAMMABLE_WOOD);
    }

    @Shadow
    private static void addFuel(Map<Item, Integer> fuelTimes, TagKey<Item> tag, int fuelTime) {
        Iterator var3 = Registries.ITEM.iterateEntries(tag).iterator();

        while (var3.hasNext()) {
            RegistryEntry<Item> registryEntry = (RegistryEntry) var3.next();
            if (!isNonFlammableWood((Item) registryEntry.value())) {
                fuelTimes.put((Item) registryEntry.value(), fuelTime);
            }
        }

    }

    @Shadow
    private static void addFuel(Map<Item, Integer> fuelTimes, ItemConvertible item, int fuelTime) {
        Item item2 = item.asItem();
        if (isNonFlammableWood(item2)) {
            if (SharedConstants.isDevelopment) {
                throw (IllegalStateException) Util.throwOrPause(new IllegalStateException("A developer tried to explicitly make fire resistant item " + item2.getName((ItemStack) null).getString() + " a furnace fuel. That will not work!"));
            }
        } else {
            fuelTimes.put(item2, fuelTime);
        }
    }
}