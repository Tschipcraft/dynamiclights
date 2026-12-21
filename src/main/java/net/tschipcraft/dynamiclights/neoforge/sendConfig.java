package net.tschipcraft.dynamiclights.neoforge;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;

public class sendConfig {

    public static void sendConfig(MinecraftServer server) {
        for (String command : Config.getSettingCommands()) {
            sendCommand(command, server);
        }
    }

    public static void sendCommand(String command, MinecraftServer server) {
        CommandSourceStack commandSource = server.createCommandSourceStack();
        server.getCommands().performPrefixedCommand(commandSource, command);
    }

}
