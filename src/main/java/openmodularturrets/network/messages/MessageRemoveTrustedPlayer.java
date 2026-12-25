package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageRemoveTrustedPlayer implements IMessage {

    private String player;

    public MessageRemoveTrustedPlayer() {}

    public static class MessageHandlerRemoveTrustedPlayer
            implements IMessageHandler<MessageRemoveTrustedPlayer, IMessage> {

        @Override
        public IMessage onMessage(MessageRemoveTrustedPlayer message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.removeTrustedPlayer(message.getPlayer());
            }
            return null;
        }

    }

    public MessageRemoveTrustedPlayer(String player) {
        this.player = player;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.player = ByteBufUtils.readUTF8String(buf);
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.player);
    }

    private String getPlayer() {
        return player;
    }
}
