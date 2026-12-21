package net.tschipcraft.dynamiclights.neoforge;

import eu.midnightdust.lib.config.MidnightConfig;

import java.util.ArrayList;
import java.util.List;

public class Config extends MidnightConfig {

    public enum bool {
        WORLD, YES, NO
    }

    @Comment(centered = true)
    public static Comment configure_ingame;
    @Comment(centered = true)
    public static Comment configure_ingame2;
    @Comment(centered = true)
    public static Comment empty;

    @Comment(centered = true)
    public static Comment global_settings;
    @Comment(centered = true)
    public static Comment info;
    @Comment(centered = true)
    public static Comment info2;

    @Entry
    public static bool enable = bool.WORLD;

    @Comment
    public static Comment light;

    @Entry
    public static bool enable_on_fire = bool.WORLD;
    @Entry
    public static bool enable_glowing = bool.WORLD;
    @Entry
    public static bool enable_ghast = bool.WORLD;
    @Entry
    public static bool enable_enchanted_items = bool.WORLD;
    @Entry
    public static bool enable_amethyst_trimmed = bool.WORLD;

    @Comment
    public static Comment empty2;
    @Comment
    public static Comment additional_light;

    @Entry
    public static bool enable_fire_aspect = bool.WORLD;
    @Entry
    public static bool enable_riptide = bool.WORLD;
    @Entry
    public static bool enable_channeling = bool.WORLD;

    @Comment
    public static Comment empty3;
    @Comment
    public static Comment other;

    @Entry
    public static bool enable_water_sensitive = bool.WORLD;
    @Entry
    public static bool enable_sound = bool.WORLD;
    @Entry
    public static bool enable_rain_sensitive = bool.WORLD;

    public static List<String> getSettingCommands() {
        List<String> commands = new ArrayList<String>();
        commands.add("scoreboard objectives add ts.dl.settings dummy");
        addSetting(commands, "$enable", enable);
        addSetting(commands, "$enable_on_fire", enable_on_fire);
        addSetting(commands, "$enable_glowing", enable_glowing);
        addSetting(commands, "$enable_ghast", enable_ghast);
        addSetting(commands, "$enchanted_items", enable_enchanted_items);
        addSetting(commands, "$amethyst_trimmed", enable_amethyst_trimmed);
        addSetting(commands, "$fire_aspect", enable_fire_aspect);
        addSetting(commands, "$riptide", enable_riptide);
        addSetting(commands, "$channeling", enable_channeling);
        addSetting(commands, "$water_sensitive", enable_water_sensitive);
        addSetting(commands, "$enable_sound", enable_sound);
        addSetting(commands, "$rain_sensitive", enable_rain_sensitive);
        return commands;
    }

    // YES and NO force this setting on (2) or off (-1) and lock it in the in-game menu
    // WORLD releases a previously forced setting, letting the world decide whether it is on (1) or off (0)
    private static void addSetting(List<String> commands, String score, bool value) {
        if (value == bool.YES) {
            commands.add("scoreboard players set " + score + " ts.dl.settings 2");
        } else if (value == bool.NO) {
            commands.add("scoreboard players set " + score + " ts.dl.settings -1");
        } else {
            commands.add("execute if score " + score + " ts.dl.settings matches -1 run scoreboard players set " + score + " ts.dl.settings 0");
            commands.add("execute if score " + score + " ts.dl.settings matches 2 run scoreboard players set " + score + " ts.dl.settings 1");
        }
    }

}
