package com.example.myfabricmod.gui;

// This example requires the SGui library
// Uncomment the dependency in build.gradle to use this

/*
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Example GUI for Minecraft 1.21.11 Fabric mod
 * Uses SGui library (v1.7.0+1.21) for inventory-based GUIs
 *//*
public class ExampleGui extends SimpleGui {
	
	public ExampleGui(ServerPlayer player) {
		super(MenuType.GENERIC_9x3, player, false);
		this.setTitle(Component.literal("§6Example GUI"));
		
		setupGui();
	}
	
	private void setupGui() {
		// Example: Set items in slots
		this.setSlot(13, createItem(Items.DIAMOND, "§bClick me!", "§7This is an example item"));
		this.setSlot(11, createItem(Items.EMERALD, "§aAnother item", "§7With a description"));
		this.setSlot(15, createItem(Items.GOLD_INGOT, "§eYet another", "§7More info here"));
		
		// Example: Close button
		this.setSlot(22, createItem(Items.BARRIER, "§cClose", "§7Click to close"));
	}
	
	/**
	 * Create an item with name and lore
	 * IMPORTANT: Always wrap ternary operators in parentheses when concatenating!
	 * Example: (condition ? "A" : "B") + " suffix"
	 *//*
	private ItemStack createItem(net.minecraft.world.item.Item item, String name, String... lore) {
		ItemStack stack = new ItemStack(item);
		stack.setHoverName(Component.literal(name));
		
		// Add lore using NBT if needed
		// Note: Lore system changed in 1.21.11 - use DataComponents for advanced customization
		
		return stack;
	}
	
	@Override
	public boolean onClick(int index, net.minecraft.world.inventory.ClickType type, net.minecraft.world.inventory.SlotActionType action) {
		if (index == 22) {
			// Close button clicked
			this.close();
			return true;
		}
		
		if (index == 13) {
			// Example: Handle click on diamond
			getPlayer().sendSystemMessage(Component.literal("§aYou clicked the diamond!"));
			return true;
		}
		
		// Return false to cancel the click (prevents taking items)
		return false;
	}
}
*/
