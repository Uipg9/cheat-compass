package com.example.myfabricmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.myfabricmod.commands.GiveCompassCommand;
import com.example.myfabricmod.gui.MagicCompassGui;
import com.example.myfabricmod.managers.PlayerAbilityManager;

public class MagicCompassMod implements ModInitializer {
	public static final String MOD_ID = "magiccompass";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	
	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Magic Compass Mod for Minecraft 1.21.11");
		
		// Register commands
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			GiveCompassCommand.register(dispatcher);
		});
		
		// Give magic compass to players when they first join
		ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
			if (!alive) { // Player died and respawned - give compass back
				giveCompassIfNeeded(newPlayer);
			}
		});
		
		// Give compass on first join
		net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			giveCompassIfNeeded(handler.getPlayer());
		});
		
		ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
			// Copy player data when switching dimensions
			PlayerAbilityManager.copyAbilities(oldPlayer.getUUID(), newPlayer.getUUID());
		});
		
		// Handle right-click with compass
		UseItemCallback.EVENT.register((player, world, hand) -> {
			if (!world.isClientSide() && player instanceof ServerPlayer serverPlayer) {
				ItemStack stack = player.getItemInHand(hand);
				
				if (isMagicCompass(stack)) {
					// Open the Magic Compass GUI
					new MagicCompassGui(serverPlayer).open();
					return InteractionResult.SUCCESS;
				}
			}
			return InteractionResult.PASS;
		});
		
		// Server tick to maintain abilities
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				PlayerAbilityManager.applyAbilities(player);
			}
		});
		
		// Handle instant block breaking without using instabuild flag
		PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) -> {
			if (player instanceof ServerPlayer serverPlayer) {
				PlayerAbilityManager.PlayerAbilityData data = PlayerAbilityManager.getData(serverPlayer.getUUID());
				if (data.instantBreakEnabled && !data.creativeMenuEnabled) {
					// Instant break: destroy block immediately and drop items
					world.destroyBlock(pos, true, serverPlayer);
					return false; // Cancel normal breaking
				}
			}
			return true; // Allow normal breaking
		});
		
		LOGGER.info("Magic Compass Mod initialized successfully!");
	}
	
	public static void giveCompassIfNeeded(ServerPlayer player) {
		// Check if player already has a magic compass
		if (hasCompass(player)) {
			return;
		}
		
		// Create magic compass
		ItemStack compass = createMagicCompass();
		
		// Give to player
		if (!player.getInventory().add(compass)) {
			// If inventory full, drop at player's feet
			player.drop(compass, false);
		}
		
		player.sendSystemMessage(Component.literal("§6✨ You have been granted a §dMagic Compass§6! Right-click to access its powers."));
	}
	
	public static ItemStack createMagicCompass() {
		ItemStack compass = new ItemStack(Items.COMPASS);
		
		// Set custom name with enchanted appearance
		compass.set(DataComponents.CUSTOM_NAME, Component.literal("§dMagic Compass"));
		
		// Add enchantment glint
		compass.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		
		// Add custom lore - must wrap in ItemLore
		compass.set(DataComponents.LORE, new ItemLore(java.util.List.of(
			Component.literal("§7Right-click to open"),
			Component.literal("§5§oGrants creative powers in survival")
		)));
		
		return compass;
	}
	
	public static boolean isMagicCompass(ItemStack stack) {
		if (stack.getItem() != Items.COMPASS) {
			return false;
		}
		
		// Check for custom name
		net.minecraft.network.chat.Component name = stack.get(DataComponents.CUSTOM_NAME);
		if (name == null) {
			return false;
		}
		
		String nameStr = name.getString();
		return nameStr.contains("Magic Compass");
	}
	
	private static boolean hasCompass(ServerPlayer player) {
		// Check inventory
		for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
			ItemStack stack = player.getInventory().getItem(i);
			if (isMagicCompass(stack)) {
				return true;
			}
		}
		
		// Check offhand
		if (isMagicCompass(player.getOffhandItem())) {
			return true;
		}
		
		return false;
	}
}
