package net.searchies.searchlib;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ParticleStatus;
import net.searchies.searchlib.init.ModKeyMappings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SearchLibClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModKeyMappings.init();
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
		});
	}
}
