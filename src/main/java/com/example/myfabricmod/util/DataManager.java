package com.example.myfabricmod.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;

/**
 * DataManager utility for Minecraft 1.21.11 Fabric mod
 * Handles saving and loading NBT data to disk
 */
public class DataManager {
	private static final Logger LOGGER = LoggerFactory.getLogger("DataManager");
	private static final String DATA_FILE = "myfabricmod_data.dat";
	
	/**
	 * Save data to disk
	 * @param server Minecraft server instance
	 * @param tag CompoundTag with data to save
	 */
	public static void saveData(MinecraftServer server, CompoundTag tag) {
		try {
			File dataFile = server.getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT)
				.resolve(DATA_FILE)
				.toFile();
			
			NbtIo.writeCompressed(tag, dataFile.toPath());
			LOGGER.info("Data saved successfully to " + DATA_FILE);
		} catch (IOException e) {
			LOGGER.error("Failed to save data: " + e.getMessage());
		}
	}
	
	/**
	 * Load data from disk
	 * @param server Minecraft server instance
	 * @return CompoundTag with loaded data, or empty tag if file doesn't exist
	 */
	public static CompoundTag loadData(MinecraftServer server) {
		try {
			File dataFile = server.getWorldPath(net.minecraft.world.level.storage.LevelResource.ROOT)
				.resolve(DATA_FILE)
				.toFile();
			
			if (dataFile.exists()) {
				CompoundTag tag = NbtIo.readCompressed(dataFile.toPath(), net.minecraft.nbt.NbtAccounter.unlimitedHeap());
				LOGGER.info("Data loaded successfully from " + DATA_FILE);
				return tag;
			}
		} catch (IOException e) {
			LOGGER.error("Failed to load data: " + e.getMessage());
		}
		
		return new CompoundTag();
	}
}
