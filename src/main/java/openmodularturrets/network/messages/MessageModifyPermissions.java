package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TrustedPlayer;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageModifyPermissions implements IMessage {

    private String player, perm;
    private boolean canDo;

    public MessageModifyPermissions() {}

    public static class MessageHandlerModifyPermissions implements IMessageHandler<MessageModifyPermissions, IMessage> {

        @Override
        public IMessage onMessage(MessageModifyPermissions message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            TrustedPlayer trusted = turret == null ? null : turret.getTrustedPlayer(message.getPlayer());

            if (trusted != null) {
                if (message.getPerm().equals("gui")) {
                    trusted.setCanOpenGUI(message.canDo);
                }

                if (message.getPerm().equals("targeting")) {
                    trusted.setCanChangeTargeting(message.canDo);
                }

                if (message.getPerm().equals("isAdmin")) {
                    trusted.setAdmin(message.canDo);
                }
            }
            return null;
        }
    }

    public MessageModifyPermissions(String player, String perm, boolean canDo) {
        this.player = player;
        this.perm = perm;
        this.canDo = canDo;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.player = ByteBufUtils.readUTF8String(buf);
        this.perm = ByteBufUtils.readUTF8String(buf);
        this.canDo = buf.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.player);
        ByteBufUtils.writeUTF8String(buf, this.perm);
        buf.writeBoolean(canDo);
    }

    private String getPlayer() {
        return player;
    }

    private String getPerm() {
        return perm;
    }

    public boolean getCanDo() {
        return canDo;
    }
}
