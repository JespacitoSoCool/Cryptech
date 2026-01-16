package com.jespacito.trinkets.items;

import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import com.jespacito.commands.CryptechActions;
import io.wispforest.accessories.api.AccessoriesAPI;
import io.wispforest.accessories.api.Accessory;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.BlockPos;

public class itemPureThreads extends TrinketItem<itemPureThreads.Stats> implements Accessory {
    public static itemPureThreads INSTANCE;

    public itemPureThreads() {
        super(new TrinketData((Settings)null, (Rarity)null, Stats.class));
        INSTANCE = this;
        AccessoriesAPI.registerAccessory(this, this);
    }

    public boolean canEquipFromUse(ItemStack stack) {
        return true;
    }

    public void onEquipFromUse(ItemStack stack, SlotReference reference) {
        reference.entity().playSound((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_IRON.value(), 1.0F, 1.0F);
    }

    @Override
    public void tick(ItemStack stack, SlotReference reference) {
        LivingEntity entity = reference.entity();
        if (entity.getWorld().isClient) return;
        ServerWorld world = (ServerWorld) entity.getWorld();

        if (world.getTime() % 4 != 0) return;

        BlockPos basePos = entity.getBlockPos();
        boolean curedAny = false;

        BlockPos[] targets = {
                basePos,
                basePos.up(),
                basePos.north(), basePos.south(),
                basePos.east(),  basePos.west(),
                basePos.down()
        };

        for (BlockPos pos : targets) {
            if (CryptechActions.tryToCure(world, pos)) {
                curedAny = true;
            }
        }

        if (curedAny) {
            entity.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.SPEED, 60, 0, false, true, true
            ));
            if (world.random.nextInt(25) == 0) {
                entity.damage(world.getDamageSources().generic(), 2.0F);
            }

            world.playSound(null, basePos, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                    SoundCategory.PLAYERS, 0.2F, 1.7F);
            world.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                    basePos.getX() + 0.5, basePos.getY() + 1.0, basePos.getZ() + 0.5,
                    10, 0.4, 0.2, 0.4, 0.1);
        }
    }

    public static class Stats extends TrinketsStats {
        public boolean isEnable = true;

        public Stats() {
        }
    }
}
