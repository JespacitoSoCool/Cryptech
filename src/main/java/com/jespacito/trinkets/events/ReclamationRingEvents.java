package com.jespacito.trinkets.events;

import com.cozary.nameless_trinkets.events.LightGlovesHandler;
import com.cozary.nameless_trinkets.init.ModEvents;
import com.cozary.nameless_trinkets.init.ModItems;
import com.cozary.nameless_trinkets.util.TrinketUtils;
import com.jespacito.Initializers.CryptechItems;
import com.jespacito.blocks.CorruptedBlock;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.List;

public class ReclamationRingEvents {
    public static final TagKey<Block> CORRUPTED_BLOCKS = TagKey.of(RegistryKeys.BLOCK, Identifier.of("cryptech", "corrupted_blocks"));

    public static void register() {
        ModEvents.BlockDestroySpeedCallback.EVENT.register((ModEvents.BlockDestroySpeedCallback)(player, state, originalSpeed) -> {
            List<SlotEntryReference> stack = TrinketUtils.getEquippedTrinket(player, (Item) CryptechItems.reclamation_ring);
            return stack.isEmpty() ? originalSpeed : (originalSpeed*digModifier(player,state));
        });
    }

    public static float digModifier(PlayerEntity player, BlockState state) {
        if (state.isIn(CORRUPTED_BLOCKS)) {
            return 3f;
        }
        if (state.getBlock() instanceof CorruptedBlock) {
            return 3f;
        }
        return 1f;
    }
}
