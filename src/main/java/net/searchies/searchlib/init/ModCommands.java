package net.searchies.searchlib.init;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

public class ModCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext registryAccess, Commands.CommandSelection environment) {
        // /coords <player>
        dispatcher.register(Commands.literal("coords").then(Commands.argument("targets", EntityArgument.players()).executes(ModCommands::coords)));

        // /mutecl <player>
        dispatcher.register(Commands.literal("mutecl").then(Commands.argument("targets", EntityArgument.players()).executes(ModCommands::muteClient)));
    }

    private static int coords(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!context.getSource().isPlayer()) return 0;

        Collection<ServerPlayer> collection = EntityArgument.getPlayers(context, "targets");
        if (collection.size() > 1) {
            context.getSource().sendSystemMessage(Component.literal("dumbass you almost sent coords to more than one person").withStyle(style -> style.withColor(ChatFormatting.RED)));
            return 0;
        }

        // net.minecraft.client.gui.components.debug.DebugEntryPosition
        BlockPos blockPos = Minecraft.getInstance().getCameraEntity().blockPosition();
        for (ServerPlayer serverPlayer : collection) {
            String message = String.format(Locale.ROOT, "%d %d %d", blockPos.getX(), blockPos.getY(), blockPos.getZ());
            Minecraft.getInstance().getConnection().sendCommand("msg " + serverPlayer.getDisplayName().getString() + " " + message);
        }

        return 1;
    }

    private static int muteClient(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!context.getSource().isPlayer()) return 0;

        Collection<ServerPlayer> collection = EntityArgument.getPlayers(context, "targets");
        List<String> mutedPlayers = ModConfig.INSTANCE.mutedPlayers;
        for (ServerPlayer serverPlayer : collection) {
            String playerName = serverPlayer.getDisplayName().getString();

            if (mutedPlayers.contains(playerName)) {
                mutedPlayers.remove(playerName);
                context.getSource().sendSystemMessage(Component.literal("Unmuted " + playerName + " from chat").withStyle(ChatFormatting.GREEN));
            } else {
                mutedPlayers.add(playerName);
                context.getSource().sendSystemMessage(Component.literal("Muted " + playerName + " from chat").withStyle(ChatFormatting.GREEN));
            }
        }
        ModConfig.save();

        return 1;
    }
}
