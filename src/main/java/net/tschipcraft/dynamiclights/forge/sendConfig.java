package net.tschipcraft.dynamiclights.forge;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;

public class sendConfig {

    public static void sendConfig(MinecraftServer server) {
        for (String command : Config.getSettingCommands()) {
            sendCommand(command, server);
        }
    }

    // Use SRG names for Forge 1.17-1.20.1:
    // m_129893_ = createCommandSourceStack, m_129892_ = getCommands, m_82094_ = getDispatcher
    public static void sendCommand(String command, MinecraftServer server) {
        CommandSourceStack commandSource = server.m_129893_();
        try {
            server.m_129892_().m_82094_().execute(command, commandSource);
        } catch (CommandSyntaxException ignored) {
        }
    }

}
