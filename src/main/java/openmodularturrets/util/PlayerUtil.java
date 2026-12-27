package openmodularturrets.util;

/**
 * Created by nico on 6/4/15.
 */

import java.util.Map;
import java.util.UUID;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.UsernameCache;
import net.minecraftforge.event.world.BlockEvent;

import openmodularturrets.client.gui.containers.TurretBaseContainer;
import openmodularturrets.handler.ConfigHandler;
import openmodularturrets.tileentity.turretbase.TrustedPlayer;
import openmodularturrets.tileentity.turretbase.TurretBase;

public class PlayerUtil {

    public static UUID getPlayerUUID(String username) {
        for (Map.Entry<UUID, String> entry : UsernameCache.getMap().entrySet()) {
            if (entry.getValue().equalsIgnoreCase(username)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static UUID getPlayerUIDUnstable(String possibleUUID) {
        if (possibleUUID == null || possibleUUID.isEmpty()) {
            return null;
        }
        UUID uuid;
        try {
            uuid = UUID.fromString(possibleUUID);
        } catch (IllegalArgumentException e) {
            uuid = getPlayerUUID(possibleUUID);
        }
        return uuid;
    }

    public static String getPlayerNameFromUUID(String possibleUUID) {
        if (possibleUUID == null || possibleUUID.isEmpty()) {
            return null;
        }
        for (Map.Entry<UUID, String> entry : UsernameCache.getMap().entrySet()) {
            if (entry.getKey().toString().equals(possibleUUID)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static TrustedPlayer getTrustedPlayer(EntityPlayer player, TurretBase base) {
        if (base.getTrustedPlayer(player.getUniqueID()) != null
                || (ConfigHandler.offlineModeSupport && base.getTrustedPlayer(player.getDisplayName()) != null)) {
            return (base.getTrustedPlayer(player.getUniqueID()) == null ? base.getTrustedPlayer(player.getDisplayName())
                    : base.getTrustedPlayer(player.getUniqueID()));
        } else {
            return null;
        }
    }

    public static void setBaseOwner(EntityPlayer player, TurretBase base) {
        if (!ConfigHandler.offlineModeSupport) {
            base.setOwner(player.getUniqueID().toString());
        }
    }

    public static boolean isPlayerOwner(EntityPlayer player, TurretBase base) {
        return (base.getOwner().equals(player.getUniqueID().toString())
                || (ConfigHandler.offlineModeSupport && base.getOwnerName().equals(player.getDisplayName())));
    }

    public static boolean isPlayerNameValid(String name) {
        for (Map.Entry<UUID, String> entry : UsernameCache.getMap().entrySet()) {
            if (entry.getValue().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    /** The turret base the player has open, or null if they can't use it any more. */
    public static TurretBase getOpenBase(EntityPlayer player) {
        if (!(player.openContainer instanceof TurretBaseContainer container)
                || !ForgeHooks.canInteractWith(player, container)) {
            return null;
        }

        TurretBase base = container.getBase();
        return base.isInWorldOf(player) ? base : null;
    }

    /** The turret base the player has open, or null if they can't edit it. */
    public static TurretBase getEditableBase(EntityPlayer player) {
        TurretBase base = getOpenBase(player);
        return base != null && isPlayerAdmin(player, base) ? base : null;
    }

    /** If the player may open the configure screen. */
    public static boolean canConfigure(EntityPlayer player, TurretBase base) {
        TrustedPlayer trusted = getTrustedPlayer(player, base);
        return isPlayerOwner(player, base) || (trusted != null && (trusted.admin || trusted.canChangeTargeting));
    }

    /** Breaks a block and drops it, if the player can break blocks there. */
    public static void breakBlock(EntityPlayer player, int x, int y, int z) {
        World world = player.worldObj;
        if (!world.canMineBlock(player, x, y, z)) {
            return;
        }

        BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(
                x,
                y,
                z,
                world,
                world.getBlock(x, y, z),
                world.getBlockMetadata(x, y, z),
                player);
        if (!MinecraftForge.EVENT_BUS.post(event)) {
            world.func_147480_a(x, y, z, true);
        }
    }

    public static boolean isPlayerAdmin(EntityPlayer player, TurretBase machine) {
        return isPlayerOwner(player, machine)
                || (getTrustedPlayer(player, machine) != null && (getTrustedPlayer(player, machine).admin));
    }
}
