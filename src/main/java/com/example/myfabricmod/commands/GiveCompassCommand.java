package com.example.myfabricmod.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import com.example.myfabricmod.MagicCompassMod;

/**
 * Command to give the magic compass to a player
 */
public class GiveCompassCommand {
	
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("givecompass")
			.executes(context -> {
				ServerPlayer player = context.getSource().getPlayerOrException();
				MagicCompassMod.giveCompassIfNeeded(player);
				return 1;
			})
		);
	}
}
