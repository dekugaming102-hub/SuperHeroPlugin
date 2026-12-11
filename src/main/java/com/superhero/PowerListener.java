package com.superhero;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class PowerListener implements Listener {
    private final SuperHeroPlugin plugin;

    public PowerListener(SuperHeroPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().title().equals(Component.text("⚡ Superpower Nexus ⚡", NamedTextColor.GOLD))) {
            event.setCancelled(true);
            if (event.getWhoClicked() instanceof Player player) {
                ItemStack clicked = event.getCurrentItem();
                if (clicked == null || clicked.getType() == Material.AIR) return;

                PowerType chosen = switch (clicked.getType()) {
                    case FEATHER -> PowerType.FLIGHT;
                    case SUGAR -> PowerType.SUPER_SPEED;
                    case NETHERITE_BLOCK -> PowerType.SUPER_STRENGTH;
                    case ENDER_PEARL -> PowerType.GRAVITY_CONTROL;
                    case FIRE_CHARGE -> PowerType.FIRE_BLAST;
                    case ICE -> PowerType.ICE_POWERS;
                    case CHORUS_FRUIT -> PowerType.TELEPORTATION;
                    case GLASS -> PowerType.INVISIBILITY;
                    case CLOCK -> PowerType.TIME_STOP;
                    default -> PowerType.NONE;
                };

                if (chosen != PowerType.NONE) {
                    plugin.getPowerManager().setPower(player, chosen);
                    player.sendMessage(Component.text("⚡ Activated Power: " + chosen.getDisplayName(), chosen.getColor()));
                    player.closeInventory();
                }
            }
        }
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        // Powers are persistent on death; keepItems ensures inventory drops don't affect power storage
        // Power data stays safe in PowerManager tied to player UUID.
    }
}
