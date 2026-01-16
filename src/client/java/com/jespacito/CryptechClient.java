package com.jespacito;

import net.fabricmc.api.ClientModInitializer;
import com.jespacito.localAppenders.tooltipThing;
import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.MinecraftServer;

public class CryptechClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		tooltipThing.appendToolTips();
		ServerLifecycleEvents.SERVER_STARTED.register(this::onServerStarted);
	}

	private void onServerStarted(MinecraftServer server) {
		if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
			//tooltipThing.appendToolTips();
		}
	}
}