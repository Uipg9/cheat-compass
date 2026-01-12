package com.example.myfabricmod.gui;

import eu.pb4.sgui.api.ClickType;
import eu.pb4.sgui.api.elements.GuiElementInterface;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

import com.example.myfabricmod.managers.PlayerAbilityManager;
import com.example.myfabricmod.managers.PlayerAbilityManager.PlayerAbilityData;

/**
 * Magic Compass GUI for toggling god mode abilities
 */
public class MagicCompassGui extends SimpleGui {
	
	public MagicCompassGui(ServerPlayer player) {
		super(MenuType.GENERIC_9x3, player, false);
		this.setTitle(Component.literal("§5✨ Magic Compass Powers"));
		
		setupGui();
	}
	
	private void setupGui() {
		PlayerAbilityData data = PlayerAbilityManager.getData(getPlayer().getUUID());
		
		// Flight toggle (slot 10)
		this.setSlot(10, createToggleItem(
			Items.FEATHER,
			"§bFlight Mode",
			data.flightEnabled,
			"§7Allows you to fly in survival mode",
			"§7Press jump twice to start flying"
		));
		
		// Creative Menu toggle (slot 12)
		this.setSlot(12, createToggleItem(
			Items.CRAFTING_TABLE,
			"§eCreative Menu",
			data.creativeMenuEnabled,
			"§7Access creative mode inventory",
			"§7Get any item instantly"
		));
		
		// Invulnerability toggle (slot 14)
		this.setSlot(14, createToggleItem(
			Items.GOLDEN_APPLE,
			"§6Invulnerability",
			data.invulnerabilityEnabled,
			"§7Take no damage from anything",
			"§7Complete protection"
		));
		
		// Instant Break toggle (slot 16)
		this.setSlot(16, createToggleItem(
			Items.DIAMOND_PICKAXE,
			"§dInstant Break",
			data.instantBreakEnabled,
			"§7Break blocks instantly",
			"§7One-hit mining"
		));
		
		// Close button (slot 22)
		this.setSlot(22, createCloseButton());
		
		// Decorative borders
		ItemStack border = new ItemStack(Items.GRAY_STAINED_GLASS_PANE);
		border.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal(" "));
		for (int i : new int[]{0, 1, 2, 3, 5, 6, 7, 8, 9, 17, 18, 19, 20, 21, 23, 24, 25, 26}) {
			this.setSlot(i, border);
		}
	}
	
	private ItemStack createToggleItem(net.minecraft.world.item.Item item, String name, boolean enabled, String... lore) {
		ItemStack stack = new ItemStack(item);
		
		// Add status to name
		String status = enabled ? "§a§l[ON]" : "§c§l[OFF]";
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, 
			Component.literal(name + " " + status));
		
		// Build lore
		java.util.List<Component> loreList = new java.util.ArrayList<>();
		for (String line : lore) {
			loreList.add(Component.literal(line));
		}
		loreList.add(Component.literal(""));
		loreList.add(Component.literal((enabled ? "§7Click to §c§lDISABLE" : "§7Click to §a§lENABLE")));
		
		stack.set(net.minecraft.core.component.DataComponents.LORE, new ItemLore(loreList));
		
		// Add enchantment glint if enabled
		if (enabled) {
			stack.set(net.minecraft.core.component.DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		}
		
		return stack;
	}
	
	private ItemStack createCloseButton() {
		ItemStack stack = new ItemStack(Items.BARRIER);
		stack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, 
			Component.literal("§c§lClose"));
		stack.set(net.minecraft.core.component.DataComponents.LORE, 
			new ItemLore(java.util.List.of(Component.literal("§7Click to close this menu"))));
		return stack;
	}
	
	@Override
	public boolean onClick(int index, ClickType type, net.minecraft.world.inventory.ClickType action, GuiElementInterface element) {
		if (index < 0) return false;
		
		ServerPlayer serverPlayer = (ServerPlayer) getPlayer();
		
		switch (index) {
			case 10: // Flight
				PlayerAbilityManager.toggleFlight(serverPlayer);
				serverPlayer.sendSystemMessage(Component.literal("§5✨ Flight mode " + 
					(PlayerAbilityManager.getData(serverPlayer.getUUID()).flightEnabled ? "§aenabled" : "§cdisabled")));
				break;
				
			case 12: // Creative Menu
				PlayerAbilityManager.toggleCreativeMenu(serverPlayer);
				serverPlayer.sendSystemMessage(Component.literal("§5✨ Creative menu " + 
					(PlayerAbilityManager.getData(serverPlayer.getUUID()).creativeMenuEnabled ? "§aenabled" : "§cdisabled")));
				break;
				
			case 14: // Invulnerability
				PlayerAbilityManager.toggleInvulnerability(serverPlayer);
				serverPlayer.sendSystemMessage(Component.literal("§5✨ Invulnerability " + 
					(PlayerAbilityManager.getData(serverPlayer.getUUID()).invulnerabilityEnabled ? "§aenabled" : "§cdisabled")));
				break;
				
			case 16: // Instant Break
				PlayerAbilityManager.toggleInstantBreak(serverPlayer);
				serverPlayer.sendSystemMessage(Component.literal("§5✨ Instant break " + 
					(PlayerAbilityManager.getData(serverPlayer.getUUID()).instantBreakEnabled ? "§aenabled" : "§cdisabled")));
				break;
				
			case 22: // Close
				this.close();
				return true;
		}
		
		// Refresh GUI to show updated toggles
		setupGui();
		
		return false; // Allow default handling
	}
}
