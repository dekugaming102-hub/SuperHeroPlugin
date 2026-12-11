package com.superhero;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class PowerCommand implements CommandExecutor {
    private final SuperHeroPlugin plugin;

    public PowerCommand(SuperHeroPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }

        openPowerGui(player);
        return true;
    }

    public void openPowerGui(Player player) {
        Inventory gui = Bukkit.createInventory(null, 18, Component.text("⚡ Superpower Nexus ⚡", NamedTextColor.GOLD));

        int slot = 0;
        for (PowerType pt : PowerType.values()) {
            if (pt == PowerType.NONE) continue;
            ItemStack item = new ItemStack(getMaterialForPower(pt));
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.displayName(Component.text("✦ " + pt.getDisplayName(), pt.getColor()));
                List<Component> lore = new ArrayList<>();
                lore.add(Component.text(pt.getDescription(), NamedTextColor.GRAY));
                lore.add(Component.empty());
                lore.add(Component.text("Click to activate this power!", NamedTextColor.YELLOW));
                meta.lore(lore);
                item.setItemMeta(meta);
            }
            gui.setItem(slot++, item);
        }

        player.openInventory(gui);
    }

    private Material getMaterialForPower(PowerType pt) {
        return switch (pt) {
            case FLIGHT -> Material.FEATHER;
            case SUPER_SPEED -> Material.SUGAR;
            case SUPER_STRENGTH -> Material.NETHERITE_BLOCK;
            case GRAVITY_CONTROL -> Material.ENDER_PEARL;
            case FIRE_BLAST -> Material.FIRE_CHARGE;
            case ICE_POWERS -> Material.ICE;
            case TELEPORTATION -> Material.CHORUS_FRUIT;
            case INVISIBILITY -> Material.GLASS;
            case TIME_STOP -> Material.CLOCK;
            default -> Material.PAPER;
        };
    }
}
