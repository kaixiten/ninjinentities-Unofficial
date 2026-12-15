package hedaox.ninjinentities.event;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import hedaox.ninjinentities.network.MessageSendEntityToSpark;

/**
 * 把网络线程上收到的音效请求放回服务端主线程执行，避免跨线程访问世界数据。
 *
 * @author Hedaox
 */
public class ServerTickHandler {

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            MessageSendEntityToSpark.processPendingTasks();
        }
    }
}
