package com.example.myfabricmod.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import com.example.myfabricmod.managers.ExampleManager;

/**
 * Example command for Minecraft 1.21.11 Fabric mod
 * Demonstrates basic command registration and usage
 */
public class ExampleCommand {
	
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("example")
			.executes(context -> {
				ServerPlayer player = context.getSource().getPlayerOrException();
				player.sendSystemMessage(Component.literal("§aHello from My Fabric Mod! §7(Minecraft 1.21.11)"));
				
				// Example: Get data from manager
				int value = ExampleManager.getData(player.getUUID());
				player.sendSystemMessage(Component.literal("§7Your stored value: §e" + value));
				
				return 1;
			})
			.then(Commands.literal("set")
				.then(Commands.argument("value", IntegerArgumentType.integer(0, 100))
					.executes(context -> {
						ServerPlayer player = context.getSource().getPlayerOrException();
						int value = IntegerArgumentType.getInteger(context, "value");
						
						// Example: Set data in manager
						ExampleManager.setData(player.getUUID(), value);
						player.sendSystemMessage(Component.literal("§aValue set to: §e" + value));
						
						return 1;
					})
				)
			)
		);
	}
}
