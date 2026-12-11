package com.superhero;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PowerAbilityListener implements Listener {
    private final SuperHeroPlugin plugin;

    public PowerAbilityListener(SuperHeroPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        PowerType power = plugin.getPowerManager().getPower(player);
        if (power == PowerType.NONE) return;

        if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            switch (power) {
                case FIRE_BLAST -> {
                    event.setCancelled(true);
                    Vector dir = player.getLocation().getDirection().normalize();
                    Location loc = player.getEyeLocation();
                    loc.getWorld().playSound(loc, Sound.ENTITY_DRAGON_FIREBALL_EXPLODE, 0.5f, 1.5f);

                    new BukkitRunnable() {
                        Location current = loc.clone();
                        int steps = 0;

                        @Override
                        public void run() {
                            if (steps++ > 30 || !current.getBlock().isEmpty()) {
                                current.getWorld().createExplosion(current, 2.0f, false, true);
                                cancel();
                                return;
                            }
                            current.add(dir.clone().multiply(1.0));
                            current.getWorld().spawnParticle(Particle.FLAME, current, 10, 0.2, 0.2, 0.2, 0.05);
                            current.getWorld().spawnParticle(Particle.SOUL_FIRE_FLAME, current, 5, 0.1, 0.1, 0.1, 0.02);
                        }
                    }.runTaskTimer(plugin, 0L, 1L);
                }
                case ICE_POWERS -> {
                    event.setCancelled(true);
                    Location loc = player.getEyeLocation();
                    loc.getWorld().playSound(loc, Sound.BLOCK_GLASS_BREAK, 1.0f, 0.5f);

                    for (Entity e : player.getNearbyEntities(6, 6, 6)) {
                        if (e instanceof LivingEntity living && e != player) {
                            living.setFreezeTicks(140);
                            living.damage(4.0, player);
                            living.getWorld().spawnParticle(Particle.SNOWFLAKE, living.getLocation(), 25, 0.5, 1.0, 0.5, 0.1);
                        }
                    }
                }
                case TELEPORTATION -> {
                    event.setCancelled(true);
                    Location loc = player.getLocation();
                    loc.getWorld().spawnParticle(Particle.SONIC_BOOM, loc, 1);
                    loc.getWorld().playSound(loc, Sound.ENTITY_WARDEN_SONIC_BOOM, 0.7f, 1.2f);

                    Vector dir = player.getLocation().getDirection().normalize().multiply(12);
                    Location target = player.getLocation().add(dir);
                    target.setY(player.getWorld().getHighestBlockYAt(target) + 1);
                    player.teleport(target);
                    player.getWorld().spawnParticle(Particle.PORTAL, target, 30, 0.5, 1.0, 0.5, 0.2);
                }
                case GRAVITY_CONTROL -> {
                    event.setCancelled(true);
                    Location loc = player.getLocation();
                    loc.getWorld().playSound(loc, Sound.ENTITY_ENDER_DRAGON_SHOOT, 0.5f, 0.5f);

                    for (Entity e : player.getNearbyEntities(8, 8, 8)) {
                        if (e != player) {
                            e.setVelocity(new Vector(0, 1.8, 0));
                            e.getWorld().spawnParticle(Particle.WITCH, e.getLocation(), 20, 0.5, 0.5, 0.5, 0.1);
                        }
                    }
                }
                case TIME_STOP -> {
                    event.setCancelled(true);
                    Location loc = player.getLocation();
                    loc.getWorld().playSound(loc, Sound.BLOCK_END_PORTAL_SPAWN, 0.8f, 0.5f);

                    for (Entity e : player.getNearbyEntities(10, 10, 10)) {
                        if (e instanceof LivingEntity living && e != player) {
                            living.setAI(false);
                            living.getWorld().spawnParticle(Particle.REVERSE_PORTAL, living.getLocation().add(0, 1, 0), 30, 0.5, 1.0, 0.5, 0.05);

                            // Restore AI after 4 seconds (80 ticks)
                            new BukkitRunnable() {
                                @Override
                                public void run() {
                                    if (living.isValid()) {
                                        living.setAI(true);
                                    }
                                }
                            }.runTaskLater(plugin, 80L);
                        }
                    }
                }
                default -> {}
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player player) {
            PowerType power = plugin.getPowerManager().getPower(player);
            if (power == PowerType.SUPER_STRENGTH) {
                event.setDamage(event.getDamage() + 10.0);
                event.getEntity().setVelocity(player.getLocation().getDirection().multiply(1.5).setY(0.5));
                event.getEntity().getWorld().spawnParticle(Particle.EXPLOSION, event.getEntity().getLocation(), 1);
                event.getEntity().getWorld().playSound(event.getEntity().getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 1.0f);
            }
        }
    }
}
