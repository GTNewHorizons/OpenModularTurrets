package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageAddTrustedPlayer implements IMessage {

    private String player;

    public MessageAddTrustedPlayer() {}

    public static class MessageHandlerAddTrustedPlayer implements IMessageHandler<MessageAddTrustedPlayer, IMessage> {

        @Override
        public IMessage onMessage(MessageAddTrustedPlayer message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            World world = player.worldObj;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.addTrustedPlayer(message.getPlayer());
                world.markBlockForUpdate(turret.xCoord, turret.yCoord, turret.zCoord);
            }
            return null;
        }
    }

    public MessageAddTrustedPlayer(String player) {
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
