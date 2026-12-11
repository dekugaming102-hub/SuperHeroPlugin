package com.superhero;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class SuperHeroPlugin extends JavaPlugin {

    private static SuperHeroPlugin instance;
    private PowerManager powerManager;

    @Override
    public void onEnable() {
        instance = this;
        this.powerManager = new PowerManager();

        // Register commands
        if (getCommand("power") != null) {
            getCommand("power").setExecutor(new PowerCommand(this));
        }
        if (getCommand("stealpower") != null) {
            getCommand("stealpower").setExecutor(new StealPowerCommand(this));
        }

        // Register listeners
        getServer().getPluginManager().registerEvents(new PowerListener(this), this);
        getServer().getPluginManager().registerEvents(new PowerAbilityListener(this), this);

        // Start global active ability task (flight, speed, particles)
        new AbilityTicker(this).runTaskTimer(this, 0L, 1L);

        getLogger().info("SuperHeroPlugin has been enabled successfully!");
    }

    @Override
    public void onDisable() {
        getLogger().info("SuperHeroPlugin has been disabled.");
    }

    public static SuperHeroPlugin getInstance() {
        return instance;
    }

    public PowerManager getPowerManager() {
        return powerManager;
    }
}
