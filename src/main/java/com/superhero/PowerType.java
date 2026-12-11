package com.superhero;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public enum PowerType {
    NONE("None", NamedTextColor.GRAY, "No active power."),
    FLIGHT("Flight", NamedTextColor.AQUA, "Hover and glide with epic wind trails."),
    SUPER_SPEED("Super Speed", NamedTextColor.YELLOW, "Dash horizontally at superhuman velocities."),
    SUPER_STRENGTH("Super Strength", NamedTextColor.RED, "Deal massive melee knockback and damage."),
    GRAVITY_CONTROL("Gravity Control", NamedTextColor.DARK_PURPLE, "Launch nearby entities into the stratosphere."),
    FIRE_BLAST("Fire Blast", NamedTextColor.GOLD, "Shoot concentrated beams of explosive plasma."),
    ICE_POWERS("Ice Powers", NamedTextColor.BLUE, "Freeze enemies and terrain in their tracks."),
    TELEPORTATION("Teleportation", NamedTextColor.LIGHT_PURPLE, "Blink instantly through space with sonic booms."),
    INVISIBILITY("Invisibility", NamedTextColor.WHITE, "Vanish completely from sight and radar."),
    TIME_STOP("Time Stop", NamedTextColor.DARK_AQUA, "Freeze time around you, halting all entities.");

    private final String displayName;
    private final NamedTextColor color;
    private final String description;

    PowerType(String displayName, NamedTextColor color, String description) {
        this.displayName = displayName;
        this.color = color;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public NamedTextColor getColor() {
        return color;
    }

    public String getDescription() {
        return description;
    }
}
