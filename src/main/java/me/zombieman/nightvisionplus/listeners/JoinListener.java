package me.zombieman.nightvisionplus.listeners;

import me.zombieman.nightvisionplus.NightVisionPlus;
import me.zombieman.nightvisionplus.data.PlayerData;
import me.zombieman.nightvisionplus.effects.PlayerEffects;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class JoinListener implements Listener {
    private final NightVisionPlus plugin;

    public JoinListener(NightVisionPlus plugin) {
        this.plugin = plugin;
        this.plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        boolean hasPlayedBefore = player.hasPlayedBefore();
        if (!hasPlayedBefore) return;

        UUID uuid = player.getUniqueId();
        FileConfiguration playerDataConfig = PlayerData.getPlayerDataConfig(plugin, uuid);
        boolean hasEnabled = playerDataConfig.getBoolean("nightVision.player." + uuid + ".nvp", false);

        if (!hasEnabled) return;
        PlayerEffects.pEffect(plugin, player, true);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        // Folia: do not run async and touch Player
        PlayerData.cleanupCache(event.getPlayer());
    }
}
