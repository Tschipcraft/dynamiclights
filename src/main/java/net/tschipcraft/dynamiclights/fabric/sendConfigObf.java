package net.tschipcraft.dynamiclights.fabric;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_2168;
import net.minecraft.server.MinecraftServer;

public class sendConfigObf {

    public static void sendConfig(MinecraftServer server) {
        for (String command : Config.getSettingCommands()) {
            sendCommand(command, server);
        }
    }

    // Use intermediary names for pre-26.1 Fabric:
    // class_2168 = ServerCommandSource, method_3739 = getCommandSource, method_3734 = getCommandManager, method_9235 = getDispatcher
    public static void sendCommand(String command, MinecraftServer server) {
        class_2168 commandSource = server.method_3739();
        try {
            server.method_3734().method_9235().execute(command, commandSource);
        } catch (CommandSyntaxException ignored) {
        }
    }

}
