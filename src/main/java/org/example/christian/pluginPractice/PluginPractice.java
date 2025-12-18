package org.example.christian.pluginPractice;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class PluginPractice extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getCommand("give").setExecutor(new GiveCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
