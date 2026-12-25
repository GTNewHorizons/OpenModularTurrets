package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageToggleAttackNeutralMobs implements IMessage {

    private boolean attack_neutrals;

    public MessageToggleAttackNeutralMobs() {}

    public static class MessageHandlerToggleAttackNeutralMobs
            implements IMessageHandler<MessageToggleAttackNeutralMobs, IMessage> {

        @Override
        public IMessage onMessage(MessageToggleAttackNeutralMobs message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.setAttacksNeutrals(message.doAttackNeutrals());
            }
            return null;
        }

    }

    public MessageToggleAttackNeutralMobs(boolean attack_neutrals) {
        this.attack_neutrals = attack_neutrals;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.attack_neutrals = buf.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeBoolean(this.attack_neutrals);
    }

    private boolean doAttackNeutrals() {
        return attack_neutrals;
    }
}
