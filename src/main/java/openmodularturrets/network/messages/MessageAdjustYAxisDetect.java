package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.util.PlayerUtil;

public class MessageAdjustYAxisDetect implements IMessage {

    private int y_axis_detect;

    public MessageAdjustYAxisDetect() {}

    public static class MessageHandlerAdjustYAxisDetect implements IMessageHandler<MessageAdjustYAxisDetect, IMessage> {

        @Override
        public IMessage onMessage(MessageAdjustYAxisDetect message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            TurretBase turret = PlayerUtil.getEditableBase(player);

            if (turret != null) {
                turret.setyAxisDetect(message.getYAxisDetect());
            }
            return null;
        }
    }

    public MessageAdjustYAxisDetect(int y_axis_detect) {
        this.y_axis_detect = y_axis_detect;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.y_axis_detect = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.y_axis_detect);
    }

    private int getYAxisDetect() {
        return y_axis_detect;
    }
}
