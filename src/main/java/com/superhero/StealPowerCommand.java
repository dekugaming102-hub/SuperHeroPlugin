package com.superhero;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class StealPowerCommand implements CommandExecutor {
    private final SuperHeroPlugin plugin;

    public StealPowerCommand(SuperHeroPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length < 1) {
            player.sendMessage(Component.text("Usage: /stealpower <player>", NamedTextColor.RED));
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null || !target.isOnline()) {
            player.sendMessage(Component.text("Player not found or offline.", NamedTextColor.RED));
            return true;
        }

        PowerType targetPower = plugin.getPowerManager().getPower(target);
        if (targetPower == PowerType.NONE) {
            player.sendMessage(Component.text(target.getName() + " has no active superpower to steal!", NamedTextColor.RED));
            return true;
        }

        plugin.getPowerManager().transferPower(target, player);
        player.sendMessage(Component.text("⚡ You successfully absorbed " + target.getName() + "'s power: " + targetPower.getDisplayName() + "!", NamedTextColor.GOLD));
        target.sendMessage(Component.text("⚡ Your superpower was stolen by " + player.getName() + "!", NamedTextColor.RED));

        return true;
    }
}
