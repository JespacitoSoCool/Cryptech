package com.jespacito.Initializers;

import com.jespacito.Cryptech;
import com.jespacito.items.KnifeItem;
import com.jespacito.misc.materials.CryptechToolMaterials;
import com.jespacito.trinkets.events.ReclamationRingEvents;
import com.jespacito.trinkets.items.itemBastionPauldrons;
import com.jespacito.trinkets.items.itemPureThreads;
import com.jespacito.trinkets.items.itemReclamationRing;
import com.jespacito.trinkets.items.itemTormentGrip;
import ivangeevo.sturdy_trees.tag.SturdyTreesTags;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import techreborn.init.TRContent;
import techreborn.init.TRToolMaterials;

public class CryptechItems {
    public static Item reclamation_ring;
    public static Item torment_grip;
    public static Item bastion_pauldrons;
    public static Item pure_threads;
    public static Item small_tin_dust;
    public static Item small_silver_dust;
    public static Item small_iridium_dust;
    public static Item small_lead_dust;
    public static Item leather_sinew;
    public static Item peridot_ingot;
    public static Item ruby_ingot;
    public static Item sapphire_ingot;
    public static Item flint_axe;
    public static Item flint_shovel;
    public static Item copper_sword;
    public static Item copper_pickaxe;
    public static Item copper_axe;
    public static Item copper_shovel;
    public static Item copper_hoe;
    public static Item rubber_bark;
    public static Item copper_knife;
    public static Item gold_knife;
    public static Item iron_knife;
    public static Item ruby_knife;
    public static Item sapphire_knife;
    public static Item peridot_knife;
    public static Item bronze_knife;

    public static void loadClass() {
        ToolMaterial FLINT = CryptechToolMaterials.FLINT;
        ToolMaterial COPPER = CryptechToolMaterials.COPPER;
        ToolMaterial RUBY = ((PickaxeItem)TRContent.RUBY_PICKAXE).getMaterial();
        ToolMaterial SAPPHIRE = ((PickaxeItem)TRContent.SAPPHIRE_PICKAXE).getMaterial();
        ToolMaterial PERIDOT = ((PickaxeItem)TRContent.PERIDOT_PICKAXE).getMaterial();
        ToolMaterial BRONZE = ((PickaxeItem)TRContent.BRONZE_PICKAXE).getMaterial();
        reclamation_ring = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "reclamation_ring"), new itemReclamationRing());
        torment_grip = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "torment_grip"), new itemTormentGrip());
        bastion_pauldrons = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "bastion_pauldrons"), new itemBastionPauldrons());
        pure_threads = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "pure_threads"), new itemPureThreads());

        small_tin_dust = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "tin_small_dust"), new Item(new Item.Settings()));
        small_silver_dust = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "silver_small_dust"), new Item(new Item.Settings()));
        small_iridium_dust = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "iridium_small_dust"), new Item(new Item.Settings()));
        small_lead_dust = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "lead_small_dust"), new Item(new Item.Settings()));

        leather_sinew = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "leather_sinew"), new Item(new Item.Settings()));
        peridot_ingot = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "peridot_ingot"), new Item(new Item.Settings()));
        sapphire_ingot = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "sapphire_ingot"), new Item(new Item.Settings()));
        ruby_ingot = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "ruby_ingot"), new Item(new Item.Settings()));

        rubber_bark = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "rubber_bark"), new Item(new Item.Settings()));
        FuelRegistry.INSTANCE.add(rubber_bark, 25);

        flint_shovel = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "flint_shovel"), new ShovelItem(FLINT, (new Item.Settings()).attributeModifiers(ShovelItem.createAttributeModifiers(FLINT, 1.0F, -2.8F))));
        flint_axe = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "flint_axe"), new AxeItem(FLINT, (new Item.Settings()).attributeModifiers(AxeItem.createAttributeModifiers(FLINT, 4.0F, -3.2F))));

        copper_sword = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "copper_sword"), new SwordItem(COPPER, (new Item.Settings()).attributeModifiers(SwordItem.createAttributeModifiers(COPPER, 3, -2.4F))));
        copper_pickaxe = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "copper_pickaxe"), new PickaxeItem(COPPER, (new Item.Settings()).attributeModifiers(PickaxeItem.createAttributeModifiers(COPPER, 1.0F, -2.8F))));
        copper_axe = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "copper_axe"), new AxeItem(COPPER, (new Item.Settings()).attributeModifiers(AxeItem.createAttributeModifiers(COPPER, 5.0F, -3.2F))));
        copper_shovel = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "copper_shovel"), new ShovelItem(COPPER, (new Item.Settings()).attributeModifiers(ShovelItem.createAttributeModifiers(COPPER, 1.0F, -2.8F))));
        copper_hoe = Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, "copper_hoe"), new HoeItem(COPPER, (new Item.Settings()).attributeModifiers(HoeItem.createAttributeModifiers(COPPER, 1.0F, -3.0F))));
        copper_knife = createKnife("copper",COPPER);

        gold_knife = createKnife("gold",ToolMaterials.GOLD);
        iron_knife = createKnife("iron",ToolMaterials.IRON);
        ruby_knife = createKnife("ruby",RUBY);
        peridot_knife = createKnife("peridot",PERIDOT);
        sapphire_knife = createKnife("sapphire",SAPPHIRE);
        bronze_knife = createKnife("bronze",BRONZE);
        ReclamationRingEvents.register();
    }

    public static KnifeItem createKnife(String materialName, ToolMaterial material) {
        return Registry.register(Registries.ITEM, Identifier.of(Cryptech.MOD_ID, materialName+"_knife"), new KnifeItem(material, (new Item.Settings()).attributeModifiers(KnifeItem.createAttributeModifiers(material, 0, -2.0F))));
    }
}