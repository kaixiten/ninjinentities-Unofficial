package hedaox.ninjinentities.network;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import hedaox.ninjinentities.entities.EntityDBCNinjin;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class MessageSendEntityToSpark implements IMessage {

    /** 同一玩家两次音效请求之间的最小间隔（tick），防止客户端刷包 */
    private static final int MIN_INTERVAL_TICKS = 5;
    /** 请求的音效实体必须在该玩家附近，距离平方上限（64 格） */
    private static final double MAX_DISTANCE_SQ = 64.0D * 64.0D;
    /** 待处理任务上限，防止刷包导致内存膨胀 */
    private static final int MAX_PENDING_TASKS = 256;
    /** 音效名由服务端决定，客户端无法指定 */
    private static final String SPARK_SOUND = "jinryuudragonbc:1610.spark";

    /** 每个玩家最近一次被接受的请求 tick（WeakHashMap 避免残留离线玩家） */
    private static final Map<EntityPlayer, Integer> LAST_REQUEST_TICK =
        Collections.synchronizedMap(new WeakHashMap<EntityPlayer, Integer>());
    /** 网络线程收到的请求先入队，再由服务端主线程统一执行 */
    private static final ConcurrentLinkedQueue<Runnable> PENDING_TASKS = new ConcurrentLinkedQueue<>();

    private int toSend;

    public MessageSendEntityToSpark() { }

    public MessageSendEntityToSpark(int text) {
        this.toSend = text;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        toSend = buf.readInt(); // this class is very useful in general for writing more complex objects
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(toSend);
    }

    /**
     * 处理队列中的请求。必须在服务端主线程调用（见 ServerTickHandler）。
     */
    public static void processPendingTasks() {
        Runnable task;
        while ((task = PENDING_TASKS.poll()) != null) {
            try {
                task.run();
            } catch (Exception e) {
                System.out.println("[ninjinentities] failed to process spark packet: " + e);
            }
        }
    }

    /**
     * 每玩家限流。校验与写入都在同步块内完成，可以在网络线程安全调用。
     *
     * @return true 表示本次请求允许通过
     */
    private static boolean allowRequest(EntityPlayer player) {
        int now = player.ticksExisted;
        synchronized (LAST_REQUEST_TICK) {
            Integer last = LAST_REQUEST_TICK.get(player);
            if (last != null && now >= last && now - last < MIN_INTERVAL_TICKS) {
                return false;
            }
            LAST_REQUEST_TICK.put(player, now);
            return true;
        }
    }

    /**
     * 服务端主线程执行：重新校验客户端提交的实体 ID 后播放音效。
     */
    private static void playSparkSound(EntityPlayer player, int entityId) {
        if (player == null || player.isDead || player.worldObj == null) {
            return;
        }
        // O(1) 查找，避免遍历整个世界实体列表（原实现会被刷包放大成 DoS）
        Entity entity = player.worldObj.getEntityByID(entityId);
        if (entity == null || entity.isDead) {
            return;
        }
        // 只有本模组的 NPC 可以触发该音效
        if (!(entity instanceof EntityDBCNinjin)) {
            return;
        }
        // 距离校验：不接受远处的实体 ID
        if (player.getDistanceSqToEntity(entity) > MAX_DISTANCE_SQ) {
            return;
        }
        player.worldObj.playSoundAtEntity(entity, SPARK_SOUND, 0.0375F, 0.85F);
    }

    public static class Handler implements IMessageHandler<MessageSendEntityToSpark, IMessage> {
        @Override
        public IMessage onMessage(MessageSendEntityToSpark message, MessageContext ctx) {
            // 注意：FML 1.7.10 的消息处理器运行在网络线程上，
            // 这里只做与线程无关的校验，世界访问推迟到服务端主线程。
            if (message == null || ctx == null || ctx.getServerHandler() == null) {
                return null;
            }
            final EntityPlayer player = ctx.getServerHandler().playerEntity;
            if (player == null || player.worldObj == null || player.isDead) {
                return null;
            }
            final int entityId = message.toSend;
            if (entityId <= 0) { // 拒绝非法实体 ID
                return null;
            }
            if (PENDING_TASKS.size() >= MAX_PENDING_TASKS) { // 过载保护
                return null;
            }
            if (!allowRequest(player)) { // 每玩家限流
                return null;
            }
            PENDING_TASKS.add(() -> playSparkSound(player, entityId));
            return null; // no response in this case
        }
    }
}
