package com.jespacito;

import btwr.btwr_sl.lib.util.BlockReplacementRegistry;
import com.chongyu.crafttime.register.BlockInit;
import com.jespacito.Initializers.CryptechBlocks;
import com.jespacito.Initializers.CryptechItems;
import com.jespacito.commands.CryptechActions;
import com.jespacito.misc.handlers.CtCraftingIngredients;
import com.jespacito.misc.handlers.TreeBreakHandlerCT;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.ivangeevo.self_sustainable.block.ModBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Cryptech implements ModInitializer {
	public static final String MOD_ID = "cryptech";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CryptechItems.loadClass();
		CryptechBlocks.onInitialize();
		TreeBreakHandlerCT.registerBreakEvent();
		CtCraftingIngredients.init();

		BlockReplacementRegistry.registerReplacement(Blocks.LANTERN, Blocks.AIR);
		BlockReplacementRegistry.registerReplacement(Blocks.JACK_O_LANTERN, Blocks.AIR);
		BlockReplacementRegistry.registerReplacement(Blocks.TORCH, ModBlocks.CRUDE_TORCH_BURNED_OUT);
		BlockReplacementRegistry.registerReplacement(Blocks.WALL_TORCH, ModBlocks.CRUDE_WALL_TORCH_BURNED_OUT);
		BlockReplacementRegistry.registerReplacement(Blocks.FURNACE, BlockInit.CLAY_FURNACE);

		ServerLifecycleEvents.SERVER_STARTED.register(this::onServerStarted);
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {dispatcher.register(CommandManager.literal("cryptech").then(
						CommandManager.literal("convert").then(CommandManager.argument("radius", IntegerArgumentType.integer(1, 50))
										.executes(ctx -> {
											ServerCommandSource source = ctx.getSource();
											Entity player = source.getEntity();
											int radius = IntegerArgumentType.getInteger(ctx, "radius");

											CryptechActions.apply(source.getWorld(), player.getBlockPos(), radius);

									/*
																		source.sendFeedback(() ->
											Text.literal("Applied Cryptech conversions with radius " + radius + "!"), true
									);
									 */
											return 1;
										})
								)
								.executes(ctx -> {
									var source = ctx.getSource();
									var player = source.getPlayer();

									CryptechActions.apply(source.getWorld(), player.getBlockPos(), 10);

//							source.sendFeedback(() ->
//									Text.literal("Applied Cryptech conversions with default radius 10!"), true
//							);
									return 1;
								})
				)
		);
		});

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("cryptech").then(CommandManager.literal("corrupt")
							.then(
									CommandManager.argument("radius", IntegerArgumentType.integer(1, 50))
											.executes(ctx -> {
												ServerCommandSource source = ctx.getSource();
												Entity player = source.getEntity();
												int radius = IntegerArgumentType.getInteger(ctx, "radius");

												CryptechActions.corrupt(source.getWorld(), player.getBlockPos(), radius);

//																source.sendFeedback(
//																		() -> Text.literal("Corrupted blocks with radius " + radius + "!"),
//																		true
//																);
												return 1;
											})
							)
							.executes(ctx -> {
								ServerCommandSource source = ctx.getSource();
								Entity player = source.getEntity();

								CryptechActions.corrupt(source.getWorld(), player.getBlockPos(), 10);

//												source.sendFeedback(
//														() -> Text.literal("Corrupted blocks with default radius 10!"),
//														true
//												);
								return 1;
							}))
			);
		});

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("cryptech").then(CommandManager.literal("sword")
							.executes(ctx -> {
								ServerCommandSource source = ctx.getSource();
								Entity player = source.getEntity();

								CryptechActions.useSword(source.getWorld(), player.getBlockPos(), player);

								return 1;
							})
					)
			);
		});

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(CommandManager.literal("cryptech").then(CommandManager.literal("skip")
							.executes(ctx -> {
								ServerCommandSource source = ctx.getSource();
								Entity player = source.getEntity();

								ServerCommandSource adminSource = source.withLevel(4);

								adminSource.getServer().getCommandManager().executeWithPrefix(
										adminSource, "/scoreboard players set @e cryptid.timer 80"
								);
								return 1;
							})
					)
			);
		});
		CryptechActions.initialize();
	}


	private void onServerStarted(MinecraftServer server) {
		CryptechActions.postInit();
	}
}