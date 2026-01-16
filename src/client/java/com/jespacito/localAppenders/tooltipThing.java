package com.jespacito.localAppenders;

import com.jespacito.Initializers.CryptechItems;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class tooltipThing {
    public static void appendToolTips() {
        ItemTooltipCallback.EVENT.register((stack, tooltipContext, idk, tooltip) -> {
            if (stack.getItem() == CryptechItems.reclamation_ring) {
                tooltip.add(Text.translatable("tooltip.cryptech.reclamation_ring.lore").formatted(Formatting.AQUA, Formatting.ITALIC));
                tooltip.add(Text.translatable("tooltip.cryptech.reclamation_ring.lore2").formatted(Formatting.AQUA, Formatting.ITALIC));
                if (Screen.hasShiftDown()) {
                    tooltip.add(Text.translatable("tooltip.cryptech.reclamation_ring.1").formatted(Formatting.GOLD));
                    tooltip.add(Text.translatable("tooltip.cryptech.reclamation_ring.2").formatted(Formatting.GOLD));
                    tooltip.add(Text.translatable("tooltip.cryptech.reclamation_ring.3").formatted(Formatting.DARK_RED));
                } else {
                    tooltip.add(Text.translatable("tooltip.nameless_trinkets.hold_shift"));
                }
            }
            else if (stack.getItem() == CryptechItems.torment_grip) {
                tooltip.add(Text.translatable("tooltip.cryptech.torment_grip.lore").formatted(Formatting.AQUA, Formatting.ITALIC));
                if (Screen.hasShiftDown()) {
                    tooltip.add(Text.translatable("tooltip.cryptech.torment_grip.1").formatted(Formatting.GOLD));
                } else {
                    tooltip.add(Text.translatable("tooltip.nameless_trinkets.hold_shift"));
                }
            }
            else if (stack.getItem() == CryptechItems.bastion_pauldrons) {
                tooltip.add(Text.translatable("tooltip.cryptech.bastion_pauldrons.lore").formatted(Formatting.AQUA, Formatting.ITALIC));
                if (Screen.hasShiftDown()) {
                    tooltip.add(Text.translatable("tooltip.cryptech.bastion_pauldrons.1").formatted(Formatting.GOLD));
                    tooltip.add(Text.translatable("tooltip.cryptech.bastion_pauldrons.2").formatted(Formatting.DARK_RED));
                    tooltip.add(Text.translatable("tooltip.cryptech.bastion_pauldrons.3").formatted(Formatting.DARK_RED));
                } else {
                    tooltip.add(Text.translatable("tooltip.nameless_trinkets.hold_shift"));
                }
            }
            else if (stack.getItem() == CryptechItems.pure_threads) {
                tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.lore").formatted(Formatting.AQUA, Formatting.ITALIC));
                tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.lore2").formatted(Formatting.AQUA, Formatting.ITALIC));
                if (Screen.hasShiftDown()) {
                    tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.1").formatted(Formatting.GOLD));
                    tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.2").formatted(Formatting.DARK_RED));
                    tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.3").formatted(Formatting.DARK_RED));
                    tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.4").formatted(Formatting.DARK_RED));
                    tooltip.add(Text.translatable("tooltip.cryptech.pure_threads.5").formatted(Formatting.GOLD));
                } else {
                    tooltip.add(Text.translatable("tooltip.nameless_trinkets.hold_shift"));
                }
            }
        });

    }
}
