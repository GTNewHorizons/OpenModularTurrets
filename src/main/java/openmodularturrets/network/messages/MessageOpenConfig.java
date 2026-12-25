package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.ModularTurrets;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

/** Asks the server to open the configure screen of the turret base the player has open. */
public class MessageOpenConfig implements IMessage {

    public static class MessageHandlerOpenConfig implements IMessageHandler<MessageOpenConfig, IMessage> {

        @Override
        public IMessage onMessage(MessageOpenConfig message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase base = PlayerUtil.getOpenBase(player);

            if (base != null && PlayerUtil.canConfigure(player, base)) {
                player.openGui(ModularTurrets.instance, 6, player.worldObj, base.xCoord, base.yCoord, base.zCoord);
            }
            return null;
        }
    }

    @Override
    public void fromBytes(ByteBuf buf) {}

    @Override
    public void toBytes(ByteBuf buf) {}
}
