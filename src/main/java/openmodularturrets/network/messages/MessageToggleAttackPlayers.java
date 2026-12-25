package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageToggleAttackPlayers implements IMessage {

    private boolean attack_players;

    public MessageToggleAttackPlayers() {}

    public static class MessageHandlerToggleAttackPlayers
            implements IMessageHandler<MessageToggleAttackPlayers, IMessage> {

        @Override
        public IMessage onMessage(MessageToggleAttackPlayers message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.setAttacksPlayers(message.doAttackPlayers());
            }
            return null;
        }
    }

    public MessageToggleAttackPlayers(boolean attack_players) {
        this.attack_players = attack_players;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.attack_players = buf.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeBoolean(this.attack_players);
    }

    private boolean doAttackPlayers() {
        return attack_players;
    }
}
