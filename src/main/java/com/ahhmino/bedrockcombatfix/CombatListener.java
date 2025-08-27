package com.ahhmino.bedrockcombatfix;

import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Objects;

public class CombatListener implements Listener {

    private final BedrockCombatFix plugin;

    public CombatListener(BedrockCombatFix plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        Entity victim = event.getEntity();

        if (!(damager instanceof Player player)) return;
        if (!(victim instanceof LivingEntity target)) return;

        // Only apply to Bedrock players
        if (!player.getName().startsWith(".")) return;

        double baseDamage = event.getDamage();

        // Apply Java armor reduction logic
        double adjustedDamage = adjustDamageForParity(baseDamage, target);

        // Scale with multiplier from config
        adjustedDamage *= plugin.getDamageMultiplier();

        event.setDamage(adjustedDamage);
    }

    private double adjustDamageForParity(double damage, LivingEntity target) {
        double armor = target.getAttribute(Attribute.ARMOR) != null
                ? Objects.requireNonNull(target.getAttribute(Attribute.ARMOR)).getValue()
                : 0;

        double toughness = target.getAttribute(Attribute.ARMOR_TOUGHNESS) != null
                ? Objects.requireNonNull(target.getAttribute(Attribute.ARMOR_TOUGHNESS)).getValue()
                : 0;

        double reduction = Math.min(20,
                Math.max(armor / 5.0, armor - damage / (2.0 + toughness / 4.0))) / 25.0;

        return damage * (1 - reduction);
    }
}
