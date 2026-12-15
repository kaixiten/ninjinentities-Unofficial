package hedaox.ninjinentities.proxy;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import hedaox.ninjinentities.event.EventAttackManager;
import hedaox.ninjinentities.event.ServerTickHandler;
import net.minecraftforge.common.MinecraftForge;

/**
 * Do Things on server and client side at the same time
 *
 * @author Hedaox
 */
public class CommonProxy {

	EventAttackManager EAHandler = new EventAttackManager();

    public void registerRenderers() {}

    public void preInit(FMLPreInitializationEvent $e) {
        // LivingHurtEvent 只在 Forge 事件总线派发，不需要注册到 FML 总线
        MinecraftForge.EVENT_BUS.register(EAHandler);
        // 把网络线程上收到的请求放回服务端主线程执行
        FMLCommonHandler.instance().bus().register(new ServerTickHandler());
    }

    public void init(FMLInitializationEvent $e) {}

    public void postInit(FMLPostInitializationEvent $e) {}
}
