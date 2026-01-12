package com.example.myfabricmod.managers;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manages player abilities (flight, creative inventory, etc.)
 */
public class PlayerAbilityManager {
	private static final Map<UUID, PlayerAbilityData> playerData = new HashMap<>();
	
	public static class PlayerAbilityData {
		public boolean flightEnabled = false;
		public boolean creativeMenuEnabled = false;
		public boolean invulnerabilityEnabled = false;
		public boolean instantBreakEnabled = false;
		public boolean unlimitedReachEnabled = false;
	}
	
	public static PlayerAbilityData getData(UUID playerId) {
		return playerData.computeIfAbsent(playerId, k -> new PlayerAbilityData());
	}
	
	public static void toggleFlight(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.flightEnabled = !data.flightEnabled;
		
		Abilities abilities = player.getAbilities();
		abilities.mayfly = data.flightEnabled;
		
		if (!data.flightEnabled && abilities.flying) {
			abilities.flying = false;
		}
		
		player.onUpdateAbilities();
	}
	
	public static void toggleCreativeMenu(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.creativeMenuEnabled = !data.creativeMenuEnabled;
		
		Abilities abilities = player.getAbilities();
		// instabuild flag controls both instant break AND creative menu
		// We need to update it based on EITHER being enabled
		abilities.instabuild = data.creativeMenuEnabled || data.instantBreakEnabled;
		
		player.onUpdateAbilities();
	}
	
	public static void toggleInvulnerability(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.invulnerabilityEnabled = !data.invulnerabilityEnabled;
		
		Abilities abilities = player.getAbilities();
		abilities.invulnerable = data.invulnerabilityEnabled;
		
		player.onUpdateAbilities();
	}
	
	public static void toggleInstantBreak(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.instantBreakEnabled = !data.instantBreakEnabled;
		
		// NOTE: instabuild controls BOTH instant mining and creative menu access
		// We DON'T set instabuild here anymore - it's handled by the tick event
		// This prevents instant break from accidentally enabling creative menu
		
		player.onUpdateAbilities();
	}
	
	public static void toggleUnlimitedReach(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		data.unlimitedReachEnabled = !data.unlimitedReachEnabled;
		
		// Unlimited reach is implemented through reach distance attributes
		// This would require attribute modification which is more complex
	}
	
	public static void copyAbilities(UUID oldPlayerId, UUID newPlayerId) {
		PlayerAbilityData oldData = playerData.get(oldPlayerId);
		if (oldData != null) {
			PlayerAbilityData newData = new PlayerAbilityData();
			newData.flightEnabled = oldData.flightEnabled;
			newData.creativeMenuEnabled = oldData.creativeMenuEnabled;
			newData.invulnerabilityEnabled = oldData.invulnerabilityEnabled;
			newData.instantBreakEnabled = oldData.instantBreakEnabled;
			newData.unlimitedReachEnabled = oldData.unlimitedReachEnabled;
			playerData.put(newPlayerId, newData);
		}
	}
	
	public static void clearAll() {
		playerData.clear();
	}
	
	/**
	 * Apply all enabled abilities to a player
	 * Called every tick to maintain abilities even if they get reset
	 */
	public static void applyAbilities(ServerPlayer player) {
		PlayerAbilityData data = getData(player.getUUID());
		Abilities abilities = player.getAbilities();
		
		// Apply flight
		if (abilities.mayfly != data.flightEnabled) {
			abilities.mayfly = data.flightEnabled;
			if (!data.flightEnabled && abilities.flying) {
				abilities.flying = false;
			}
			player.onUpdateAbilities();
		}
		
		// Apply invulnerability
		if (abilities.invulnerable != data.invulnerabilityEnabled) {
			abilities.invulnerable = data.invulnerabilityEnabled;
			player.onUpdateAbilities();
		}
		
		// Apply instabuild ONLY if creative menu is enabled
		// Instant break is now handled separately via block break event
		boolean shouldHaveInstabuild = data.creativeMenuEnabled;
		if (abilities.instabuild != shouldHaveInstabuild) {
			abilities.instabuild = shouldHaveInstabuild;
			player.onUpdateAbilities();
		}
	}
}
