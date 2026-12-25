package openmodularturrets.client.gui.containers;

import net.minecraft.entity.player.EntityPlayer;

import openmodularturrets.tileentity.turretbase.TurretBase;

public class ConfigContainer extends TurretBaseContainer {

    /** The base was opened from further away, which another mod like RemoteIO allows. */
    private final boolean remote;

    public ConfigContainer(TurretBase te, EntityPlayer player) {
        this.tileEntity = te;
        this.remote = !te.isUseableByPlayer(player);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return remote ? tileEntity.isInWorldOf(player) : super.canInteractWith(player);
    }
}
