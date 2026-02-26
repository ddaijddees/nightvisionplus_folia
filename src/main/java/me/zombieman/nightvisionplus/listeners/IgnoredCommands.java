package me.zombieman.nightvisionplus.listeners;

import me.zombieman.nightvisionplus.NightVisionPlus;
import me.zombieman.nightvisionplus.data.PlayerData;
import me.zombieman.nightvisionplus.effects.PlayerEffects;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class IgnoredCommands implements Listener {
    private final NightVisionPlus plugin;

    public IgnoredCommands(NightVisionPlus plugin) {
        this.plugin = plugin;
        this.plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String command = event.getMessage();

        if (!player.hasPermission("nightvisionplus.command.apply")) return;

        if (!command.startsWith("/nv")) {
            for (Player oPlayer : Bukkit.getOnlinePlayers()) {
                // Use each player's own config (bugfix)
                FileConfiguration cfg = PlayerData.getPlayerDataConfig(plugin, oPlayer.getUniqueId());
                boolean wantsEnable = cfg.getBoolean("nightVision.player." + oPlayer.getUniqueId() + ".nvp", false);
                if (!wantsEnable) continue;

                // Folia-safe: schedule on EACH player's entity scheduler
                oPlayer.getScheduler().runDelayed(plugin, task -> PlayerEffects.pEffect(plugin, oPlayer, true), null, 5L);
            }
        }
    }
}
