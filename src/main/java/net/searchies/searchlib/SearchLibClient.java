package net.searchies.searchlib;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;
import net.searchies.searchlib.init.ModCommands;
import net.searchies.searchlib.init.ModConfig;
import net.searchies.searchlib.init.ModKeyMappings;

public class SearchLibClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModKeyMappings.init();
		ModConfig.load();

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (ModKeyMappings.disableParticlesKey.consumeClick()) {
				if (client.player != null) {
					OptionInstance<ParticleStatus> particles = Minecraft.getInstance().options.particles();
					if (particles.get().equals(ParticleStatus.MINIMAL) || particles.get().equals(ParticleStatus.DECREASED)) {
						particles.set(ParticleStatus.ALL);
						client.player.displayClientMessage(Component.literal("Particles set to All").withStyle(style -> style.withColor(ChatFormatting.GREEN)), true);
					} else {
						particles.set(ParticleStatus.MINIMAL);
						client.player.displayClientMessage(Component.literal("Particles set to Minimal").withStyle(style -> style.withColor(ChatFormatting.GREEN)), true);
					}
				}
			}

			while (ModKeyMappings.mutedMessageWarningKey.consumeClick()) {
				ModConfig.INSTANCE.mutedMessageWarning = !ModConfig.INSTANCE.mutedMessageWarning;
				ModConfig.save();
			}

			while (ModKeyMappings.mutedGlobalWarningKey.consumeClick()) {
				ModConfig.INSTANCE.mutedGlobalWarning = !ModConfig.INSTANCE.mutedGlobalWarning;
				ModConfig.save();
			}
		});

		CommandRegistrationCallback.EVENT.register(ModCommands::register);
		ClientReceiveMessageEvents.ALLOW_CHAT.register((component, b, c, d, e) -> {
			for (String playerName : ModConfig.INSTANCE.mutedPlayers) {
				String message = component.getString();
				if (message.startsWith("<" + playerName + ">")) {
					SearchLib.LOGGER.info("Blocked message: {}", message);
					checkMessage(playerName, true);
            		return false;
				} else if (message.startsWith(playerName + " whispers")) {
					SearchLib.LOGGER.info("Blocked message: {}", message);
					checkMessage(playerName, false);
					return false;
				}
			}
			return true;
        });
	}

	private void checkMessage(String playerName, boolean bl) {
		LocalPlayer player = Minecraft.getInstance().player;
		if (ModConfig.INSTANCE.mutedGlobalWarning && bl) {
			player.displayClientMessage(Component.literal(playerName + " sent a message in global chat").withStyle(ChatFormatting.GRAY),false);
		} else if (ModConfig.INSTANCE.mutedMessageWarning && !bl) {
			player.displayClientMessage(Component.literal(playerName + " tried to message you").withStyle(ChatFormatting.GRAY),false);
		}
	}
}
