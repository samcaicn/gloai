package com.bytedance.geckox.policy.queue;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PriorityTagQueue {
    private BlockingQueue<Runnable> mQueue = new PriorityBlockingQueue();

    public BlockingQueue<Runnable> getQueue() {
        return this.mQueue;
    }

    public void cancelUpdateTask(int i, Map<String, List<String>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = this.mQueue.iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(it.next(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!ZeusTransformUtils.instanceOf(runnable, PriorityTagTask.class)) {
                return;
            }
            PriorityTagTask priorityTagTask = (PriorityTagTask) ZeusTransformUtils.preCheckCast(runnable, PriorityTagTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = priorityTagTask.taskProps.accessKey;
            if (map2.keySet().contains(str) && ((List) ZeusTransformUtils.preCheckCast(map2.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(priorityTagTask.taskProps.group) && i == priorityTagTask.taskProps.reqType) {
                GeckoLogger.d(GeckoClient.TAG, "cancel update task in queue", priorityTagTask.taskProps);
                this.mQueue.remove(priorityTagTask);
            }
        }
    }
}
