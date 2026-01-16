package com.jespacito.trinkets.items;

import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import io.wispforest.accessories.api.AccessoriesAPI;
import io.wispforest.accessories.api.Accessory;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Rarity;

public class itemReclamationRing extends TrinketItem<itemReclamationRing.Stats> implements Accessory {
    public static itemReclamationRing INSTANCE;

    public itemReclamationRing() {
        super(new TrinketData((Item.Settings)null, (Rarity)null, Stats.class));
        INSTANCE = this;
        AccessoriesAPI.registerAccessory(this, this);
    }

    public boolean canEquipFromUse(ItemStack stack) {
        return true;
    }

    public void onEquipFromUse(ItemStack stack, SlotReference reference) {
        reference.entity().playSound((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA.value(), 1.0F, 1.0F);
    }

    public static class Stats extends TrinketsStats {
        public double digSpeed = (double)3.0F;
        public boolean isEnable = true;

        public Stats() {
        }
    }
}
