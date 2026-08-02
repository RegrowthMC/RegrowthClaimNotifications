package org.lushplugins.claimnotifications.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.command.CommandSender;
import org.lushplugins.claimnotifications.RegrowthClaimNotifications;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@SuppressWarnings("unused")
@Command("claimnotifications")
public class ClaimNotificationsCommand {

    @Subcommand("reload")
    @CommandPermission("claimnotifications.reload")
    public void reload(CommandSender sender) {
        RegrowthClaimNotifications.getInstance().getConfigManager().reload();

        sender.sendMessage(Component.text()
            .content("RegrowthClaimNotifications reloaded!")
            .color(TextColor.fromHexString("#b7faa2"))
            .build());
    }
}
