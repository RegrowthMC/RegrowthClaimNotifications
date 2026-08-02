package org.lushplugins.regrowthclaimnotifications;

import org.bukkit.plugin.java.JavaPlugin;

public final class RegrowthClaimNotifications extends JavaPlugin {
    private static RegrowthClaimNotifications plugin;

    @Override
    public void onLoad() {
        plugin = this;
    }

    @Override
    public void onEnable() {
        // Enable implementation
    }

    @Override
    public void onDisable() {
        // Disable implementation
    }

    public static RegrowthClaimNotifications getInstance() {
        return plugin;
    }
}
