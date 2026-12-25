package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageToggleAttackMobs implements IMessage {

    private boolean attack_mobs;

    public MessageToggleAttackMobs() {}

    public static class MessageHandlerToggleAttackMobs implements IMessageHandler<MessageToggleAttackMobs, IMessage> {

        @Override
        public IMessage onMessage(MessageToggleAttackMobs message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.setAttacksMobs(message.doAttackMobs());
            }
            return null;
        }
    }

    public MessageToggleAttackMobs(boolean attack_mobs) {
        this.attack_mobs = attack_mobs;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.attack_mobs = buf.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeBoolean(this.attack_mobs);
    }

    private boolean doAttackMobs() {
        return attack_mobs;
    }
}
