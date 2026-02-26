package me.zombieman.nightvisionplus.effects;

import me.zombieman.nightvisionplus.NightVisionPlus;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PlayerEffects {

    private static NightVisionPlus plugin;

    public PlayerEffects(NightVisionPlus plugin) {
        PlayerEffects.plugin = plugin;
    }

    public static void pEffect(NightVisionPlus plugin, Player player, boolean enable) {
        PotionEffectType effectType = PotionEffectType.NIGHT_VISION;
        int durationTicks = Integer.MAX_VALUE;
        int amplifier = 1;
        PotionEffect effect = new PotionEffect(effectType, durationTicks, amplifier, true, false);

        if (enable) {
            // Folia-safe: schedule on the player's entity scheduler
            player.getScheduler().run(plugin, task -> {
                if (!player.isOnline()) return;
                if (!player.hasPotionEffect(effectType)) player.addPotionEffect(effect, true);
            }, null);
            return;
        }

        // Folia-safe remove
        player.getScheduler().run(plugin, task -> {
            if (!player.isOnline()) return;
            player.removePotionEffect(effectType);
        }, null);

        // Force-remove again after a few ticks (do NOT dispatch console commands on Folia)
        player.getScheduler().runDelayed(plugin, task -> {
            if (!player.isOnline()) return;
            if (player.hasPotionEffect(effectType)) {
                plugin.getLogger().info("Player " + player.getName() + " still had night vision after disabling it. Force removing now...");
                player.removePotionEffect(effectType);
            }
        }, null, 5L);
    }
}
