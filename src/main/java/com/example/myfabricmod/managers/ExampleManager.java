package com.example.myfabricmod.managers;

import net.minecraft.nbt.CompoundTag;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Example Manager for Minecraft 1.21.11 Fabric mod
 * Handles data storage and business logic
 */
public class ExampleManager {
	private static final Map<UUID, Integer> playerData = new HashMap<>();
	
	/**
	 * Get stored data for a player
	 * @param playerId Player's UUID
	 * @return Stored value, or 0 if not set
	 */
	public static int getData(UUID playerId) {
		return playerData.getOrDefault(playerId, 0);
	}
	
	/**
	 * Set data for a player
	 * @param playerId Player's UUID
	 * @param value Value to store
	 */
	public static void setData(UUID playerId, int value) {
		playerData.put(playerId, value);
	}
	
	/**
	 * Save player data to NBT
	 * @param playerId Player's UUID
	 * @return CompoundTag with saved data
	 */
	public static CompoundTag saveToNBT(UUID playerId) {
		CompoundTag tag = new CompoundTag();
		tag.putInt("exampleValue", getData(playerId));
		return tag;
	}
	
	/**
	 * Load player data from NBT
	 * @param playerId Player's UUID
	 * @param tag CompoundTag with saved data
	 */
	public static void loadFromNBT(UUID playerId, CompoundTag tag) {
		if (tag.contains("exampleValue")) {
			// Handle Optional<Integer> return type in this API version
			Optional<Integer> optValue = tag.getInt("exampleValue");
			optValue.ifPresent(value -> playerData.put(playerId, value));
		}
	}
	
	/**
	 * Clear all player data (e.g., on server restart)
	 */
	public static void clearAll() {
		playerData.clear();
	}
}
