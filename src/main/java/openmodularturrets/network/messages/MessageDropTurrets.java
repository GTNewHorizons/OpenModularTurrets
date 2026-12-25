package openmodularturrets.network.messages;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import openmodularturrets.tileentity.turretbase.TurretBase;
import openmodularturrets.tileentity.turrets.TurretHead;
import openmodularturrets.util.PlayerUtil;

public class MessageDropTurrets implements IMessage {

    public static class MessageHandlerDropTurrets implements IMessageHandler<MessageDropTurrets, IMessage> {

        @Override
        public IMessage onMessage(MessageDropTurrets message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            World world = player.worldObj;
            TurretBase machine = PlayerUtil.getEditableBase(player);

            if (machine != null) {
                for (ForgeDirection side : ForgeDirection.VALID_DIRECTIONS) {
                    int x = machine.xCoord + side.offsetX;
                    int y = machine.yCoord + side.offsetY;
                    int z = machine.zCoord + side.offsetZ;

                    if (world.getTileEntity(x, y, z) instanceof TurretHead) {
                        PlayerUtil.breakBlock(player, x, y, z);
                    }
                }
            }

            return null;
        }
    }

    @Override
    public void fromBytes(ByteBuf buf) {}

    @Override
    public void toBytes(ByteBuf buf) {}
}
