package com.bytedance.geckox.policy.queue;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.utils.ThreadPool;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UpdateTaskManager {
    private final AtomicBoolean paused = new AtomicBoolean(false);
    private final Object pauseLock = new Object();

    AtomicBoolean getPause() {
        return this.paused;
    }

    public void pauseUpdate() {
        GeckoLogger.d(GeckoClient.TAG, "gecko update pause");
        this.paused.set(true);
    }

    public void resumeUpdate() {
        GeckoLogger.d(GeckoClient.TAG, "gecko update resume");
        this.paused.set(false);
        synchronized (this.pauseLock) {
            this.pauseLock.notifyAll();
        }
    }

    public Object getPauseLock() {
        return this.pauseLock;
    }

    public boolean waitIfPaused() {
        AtomicBoolean pause = getPause();
        if (!pause.get()) {
            return false;
        }
        synchronized (getPauseLock()) {
            if (pause.get()) {
                try {
                    getPauseLock().wait();
                } catch (InterruptedException unused) {
                    return true;
                }
            }
        }
        return false;
    }

    public void cancelUpdateTask(String str, Map<String, List<GlobalConfigSettings.SyncItem>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        HashMap hashMap = null;
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str.equals(entry.getKey())) {
                List list = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list == null || list.isEmpty()) {
                    return;
                }
                HashMap hashMap2 = new HashMap();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    GlobalConfigSettings.SyncItem syncItem = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(it2.next(), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap2.put(syncItem.getAccessKey(), syncItem.getGroup());
                }
                hashMap = hashMap2;
            }
        }
        if (hashMap == null) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "cancel update task,accessKey and group", hashMap);
        ThreadPool.inst().getDefaultPriorityUpdateExecutor().cancelUpdateTask(7, hashMap);
    }
}
