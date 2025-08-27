package com.ahhmino.bedrockcombatfix;

import org.bukkit.plugin.java.JavaPlugin;

public class BedrockCombatFix extends JavaPlugin {

    private static BedrockCombatFix instance;
    private double damageMultiplier;

    @Override
    public void onEnable() {
        instance = this;

        // Load config
        saveDefaultConfig();
        damageMultiplier = getConfig().getDouble("damage-multiplier", 1.2);

        getLogger().info("BedrockCombatFix enabled. Damage multiplier = " + damageMultiplier);

        // Register event listener
        getServer().getPluginManager().registerEvents(new CombatListener(this), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("BedrockCombatFix disabled");
    }

    public static BedrockCombatFix getInstance() {
        return instance;
    }

    public double getDamageMultiplier() {
        return damageMultiplier;
    }

    public void reloadPluginConfig() {
        reloadConfig();
        damageMultiplier = getConfig().getDouble("damage-multiplier", 1.2);
        getLogger().info("Config reloaded. Damage multiplier = " + damageMultiplier);
    }
}
