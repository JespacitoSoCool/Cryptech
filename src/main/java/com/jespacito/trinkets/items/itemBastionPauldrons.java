package com.jespacito.trinkets.items;

import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import com.jespacito.trinkets.events.ReclamationRingEvents;
import io.wispforest.accessories.api.AccessoriesAPI;
import io.wispforest.accessories.api.Accessory;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.concurrent.atomic.AtomicInteger;

public class itemBastionPauldrons extends TrinketItem<itemBastionPauldrons.Stats> implements Accessory {
    public static itemBastionPauldrons INSTANCE;

    public itemBastionPauldrons() {
        super(new TrinketData((Settings)null, (Rarity)null, Stats.class));
        INSTANCE = this;
        AccessoriesAPI.registerAccessory(this, this);
    }

    public boolean canEquipFromUse(ItemStack stack) {
        return true;
    }

    public void onEquipFromUse(ItemStack stack, SlotReference reference) {
        reference.entity().playSound((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA.value(), 1.0F, 1.0F);
    }

    @Override
    public void tick(ItemStack stack, SlotReference reference) {
        LivingEntity entity = reference.entity();
        if (entity.getWorld().isClient) return;
        World world = entity.getWorld();
        BlockPos pos = entity.getBlockPos();

        int radius = 6;
        AtomicInteger corruptedCount = new AtomicInteger();

        BlockPos.iterate(pos.add(-radius, -radius, -radius), pos.add(radius, radius, radius))
                .forEach(checkPos -> {
                    BlockState state = world.getBlockState(checkPos);
                    if (state.isIn(ReclamationRingEvents.CORRUPTED_BLOCKS)) {
                        corruptedCount.addAndGet(1);
                    }
                });

        if (corruptedCount.get() >= 8) {
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 20, 0, false, true, true));
        }
    }

    public static class Stats extends TrinketsStats {
        public boolean isEnable = true;

        public Stats() {
        }
    }
}
