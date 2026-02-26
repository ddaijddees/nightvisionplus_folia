package me.zombieman.nightvisionplus.utils;

import me.zombieman.nightvisionplus.NightVisionPlus;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColorUtils {

    // Supports hex format: &#RRGGBB (common in configs)
    private static final Pattern HEX_PATTERN = Pattern.compile("(?i)&\\#([0-9a-f]{6})");

    public ColorUtils(NightVisionPlus plugin) {
    }

    public static String color(String string) {
        if (string == null) return null;

        // Convert hex codes (&#RRGGBB) to section-sign format using Bungee ChatColor
        Matcher matcher = HEX_PATTERN.matcher(string);
        StringBuffer out = new StringBuffer();
        while (matcher.find()) {
            String hex = matcher.group(1);
            String replacement = net.md_5.bungee.api.ChatColor.of("#" + hex).toString();
            matcher.appendReplacement(out, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(out);

        // Convert legacy & codes
        return org.bukkit.ChatColor.translateAlternateColorCodes('&', out.toString());
    }
}
