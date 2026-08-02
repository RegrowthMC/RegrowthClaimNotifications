package org.lushplugins.claimnotifications.listener;

import net.william278.huskclaims.api.BukkitHuskClaimsAPI;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.lushplugins.claimnotifications.RegrowthClaimNotifications;
import org.lushplugins.claimnotifications.config.TriggerType;

public class BlockListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockPlace(BlockPlaceEvent event) {
        Block block = event.getBlockPlaced();
        this.checkAndNotify(block, TriggerType.BLOCK_PLACE, event.getPlayer());
    }

    private void checkAndNotify(Block block, TriggerType type, Player receiver) {
        Material material = block.getType();

        if (RegrowthClaimNotifications.getInstance().getConfigManager().getNotifications(type).contains(material)) {
            BukkitHuskClaimsAPI huskClaimsAPI = BukkitHuskClaimsAPI.getInstance();
            if (!huskClaimsAPI.isClaimAt(huskClaimsAPI.getPosition(block.getLocation()))) {
                RegrowthClaimNotifications.getInstance().getConfigManager().sendActionBarMessage(receiver, type, (msg) -> msg
                    .replace("%material%", material.name().replace("_", " ").toLowerCase()));
            }
        }
    }
}
