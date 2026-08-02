package org.lushplugins.claimnotifications;

import org.lushplugins.claimnotifications.command.ClaimNotificationsCommand;
import org.lushplugins.claimnotifications.config.ConfigManager;
import org.lushplugins.claimnotifications.listener.BlockListener;
import org.lushplugins.lushlib.utils.plugin.SpigotPlugin;
import revxrsal.commands.bukkit.BukkitLamp;

public final class RegrowthClaimNotifications extends SpigotPlugin {
    private static RegrowthClaimNotifications plugin;

    private ConfigManager configManager;

    @Override
    public void onLoad() {
        plugin = this;
    }

    @Override
    public void onEnable() {
        this.configManager = new ConfigManager();
        this.configManager.reload();

        registerListener(new BlockListener());

        BukkitLamp.builder(this)
            .build()
            .register(new ClaimNotificationsCommand());
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public static RegrowthClaimNotifications getInstance() {
        return plugin;
    }
}
