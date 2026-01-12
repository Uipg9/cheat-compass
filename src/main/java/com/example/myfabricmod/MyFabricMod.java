package com.example.myfabricmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.myfabricmod.commands.ExampleCommand;

public class MyFabricMod implements ModInitializer {
	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final String MOD_ID = "myfabricmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		LOGGER.info("Initializing " + MOD_ID + " for Minecraft 1.21.11");

		// Register commands
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			ExampleCommand.register(dispatcher);
		});

		// Example: Server tick events
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			// This runs every tick (20 times per second)
			// Use for periodic tasks like daily resets, etc.
		});

		LOGGER.info(MOD_ID + " initialized successfully!");
	}
}
