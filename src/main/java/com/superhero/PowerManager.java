package com.superhero;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.entity.Player;

public class PowerManager {
    private final Map<UUID, PowerType> playerPowers = new HashMap<>();

    public PowerType getPower(Player player) {
        return playerPowers.getOrDefault(player.getUniqueId(), PowerType.NONE);
    }

    public void setPower(Player player, PowerType power) {
        if (power == PowerType.NONE) {
            playerPowers.remove(player.getUniqueId());
        } else {
            playerPowers.put(player.getUniqueId(), power);
        }
    }

    public void transferPower(Player from, Player to) {
        PowerType power = getPower(from);
        setPower(from, PowerType.NONE);
        setPower(to, power);
    }
}
