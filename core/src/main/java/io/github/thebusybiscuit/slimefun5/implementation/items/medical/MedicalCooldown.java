
package io.github.thebusybiscuit.slimefun5.implementation.items.medical;

import io.github.bakedlibs.dough.config.Config;
import io.github.thebusybiscuit.slimefun5.api.player.PlayerProfile;

import org.bukkit.entity.Player;

public final class MedicalCooldown {

    private static final String KEY = "cooldowns.medical";
    private static final long COOLDOWN = 8000L;

    private MedicalCooldown() {
    }

    public static boolean tryUse(Player player) {
        PlayerProfile profile = PlayerProfile.find(player).orElse(null);

        if (profile == null) {
            player.sendMessage("§cYour player profile is still loading.");
            return false;
        }

        Config config = profile.getConfig();

        long now = System.currentTimeMillis();
        long cooldownUntil = config.contains(KEY)
                ? config.getLong(KEY)
                : 0L;

        if (now < cooldownUntil) {
            long remaining = (cooldownUntil - now + 999) / 1000;
            player.sendMessage("§cMedical cooldown: " + remaining + " seconds.");
            return false;
        }

        config.setValue(KEY, now + COOLDOWN);
        config.save();

        return true;
    }
}
