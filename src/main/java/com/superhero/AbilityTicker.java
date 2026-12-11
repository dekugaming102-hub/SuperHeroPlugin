package com.superhero;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class AbilityTicker extends BukkitRunnable {
    private final SuperHeroPlugin plugin;

    public AbilityTicker(SuperHeroPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            PowerType power = plugin.getPowerManager().getPower(player);

            switch (power) {
                case FLIGHT -> {
                    player.setAllowFlight(true);
                    if (player.isFlying()) {
                        // Epic custom horizontal speed boost & wind particle trails
                        Vector dir = player.getLocation().getDirection().setY(0).normalize().multiply(0.8);
                        player.setVelocity(player.getVelocity().add(dir));
                        Location loc = player.getLocation();
                        loc.getWorld().spawnParticle(Particle.CLOUD, loc, 5, 0.2, 0.1, 0.2, 0.02);
                    }
                }
                case SUPER_SPEED -> {
                    if (player.isSprinting()) {
                        Vector dash = player.getLocation().getDirection().setY(0).normalize().multiply(1.2);
                        player.setVelocity(new Vector(dash.getX(), player.getVelocity().getY(), dash.getZ()));
                        Location loc = player.getLocation();
                        loc.getWorld().spawnParticle(Particle.ELECTRIC_SPARK, loc, 8, 0.3, 0.1, 0.3, 0.05);
                    }
                }
                case INVISIBILITY -> {
                    player.setInvisible(true);
                    Location loc = player.getLocation();
                    loc.getWorld().spawnParticle(Particle.PORTAL, loc, 2, 0.3, 0.5, 0.3, 0.1);
                }
                default -> {
                    if (power != PowerType.FLIGHT) {
                        // Do not reset flight unconditionally if not in creative, but handle safely
                    }
                    if (power != PowerType.INVISIBILITY) {
                        player.setInvisible(false);
                    }
                }
            }
        }
    }
}
