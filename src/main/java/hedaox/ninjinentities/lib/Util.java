package hedaox.ninjinentities.lib;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

import java.util.List;

public class Util {

    public Util() {
    }

    /**
     * 延迟获取 Minecraft 实例，避免类加载时在专用服务器上触发崩溃。
     * 仅限客户端调用点使用（各调用处都在 @SideOnly(Side.CLIENT) 方法里）。
     */
    @SideOnly(Side.CLIENT)
    public static Minecraft mc() {
        return Minecraft.getMinecraft();
    }

    @SideOnly(Side.CLIENT)
    public static EntityPlayer getNearbyPlayer(String playername, double range) {
        Minecraft mc = mc();
        if (mc.thePlayer != null) {
            List<EntityPlayer> players = mc.thePlayer.worldObj.getEntitiesWithinAABB(EntityPlayer.class, mc.thePlayer.boundingBox.expand(range, range, range));
            for (EntityPlayer p : players) {
                if (p != null && p.getCommandSenderName().equalsIgnoreCase(playername)) {
                    return p;
                }
            }
        }
        return null;
    }
}
