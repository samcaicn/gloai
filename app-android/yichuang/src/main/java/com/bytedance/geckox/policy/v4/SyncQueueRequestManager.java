package com.bytedance.geckox.policy.v4;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GeckoPipeline;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.loop.LoopInterceptorCallbackImpl;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.bytedance.geckox.utils.ThreadPool;
import com.bytedance.pipeline.Chain;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SyncQueueRequestManager {
    private static Map<String, Map<String, UpdateModel>> mOccasion4RequestMap;
    private Map<String, List<GlobalConfigSettings.SyncItem>> mOccasion4UpdateMap;
    private Map<String, List<GlobalConfigSettings.SyncItem>> mTriggerOccasionQueue;
    private AtomicBoolean mIsStarted = new AtomicBoolean(false);
    private AtomicInteger mQueueSize = new AtomicInteger(-1);
    private GeckoConfig mConfig = GeckoGlobalManager.inst().getDefaultGeckoConfig();

    static /* synthetic */ void access$100(SyncQueueRequestManager syncQueueRequestManager, int i, List list, int i2) {
        syncQueueRequestManager.executeQueueUpdate(i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i2);
    }

    static /* synthetic */ void access$300(SyncQueueRequestManager syncQueueRequestManager, List list) {
        syncQueueRequestManager.filterUnRegisterRequest((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void startUp(long j, GlobalConfigSettings.ReqMeta reqMeta) {
        if (this.mConfig == null) {
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = "sync queue enable";
        objArr[1] = Boolean.valueOf(reqMeta.getEnable() == 1);
        GeckoLogger.d(GeckoClient.TAG, objArr);
        if (!GeckoGlobalManager.inst().isGeckoEnable() || reqMeta == null || reqMeta.getQueue() == null || reqMeta.getQueue().isEmpty() || this.mIsStarted.get()) {
            return;
        }
        List<GlobalConfigSettings.RequestConfig> queue = reqMeta.getQueue();
        this.mIsStarted.set(true);
        filterAndStoreUpdate(queue);
        GeckoLogger.d(GeckoClient.TAG, "sync queue filter registered occasion", this.mOccasion4UpdateMap);
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        int i = -1;
        for (int i2 = 0; i2 < queue.size(); i2++) {
            GlobalConfigSettings.RequestConfig requestConfig = (GlobalConfigSettings.RequestConfig) ZeusTransformUtils.preCheckCast(queue.get(i2), GlobalConfigSettings.RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long delay = requestConfig.getDelay();
            if (delay <= currentTimeMillis) {
                arrayList.addAll(requestConfig.getSync());
                i = i2;
            } else {
                sendMessage((delay - currentTimeMillis) * 1000, requestConfig.getSync());
            }
        }
        this.mQueueSize.set(queue.size());
        if (arrayList.isEmpty()) {
            return;
        }
        ((GlobalConfigSettings.RequestConfig) ZeusTransformUtils.preCheckCast(queue.get(i), GlobalConfigSettings.RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDelay();
        sendMessage(0L, arrayList);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List, T] */
    private void sendMessage(long j, List<GlobalConfigSettings.SyncItem> list) {
        var r5 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        V4TimerTask v4TimerTask = new V4TimerTask();
        v4TimerTask.data = r5;
        HandlerTimerTaskManager.inst().schedule(v4TimerTask, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class V4TimerTask extends HandlerTask<List<GlobalConfigSettings.SyncItem>> {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 4;
        }

        private V4TimerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            SyncQueueRequestManager.access$100(SyncQueueRequestManager.this, 6, (List) ZeusTransformUtils.preCheckCast(this.data, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1);
        }
    }

    private void executeQueueUpdate(int i, List<GlobalConfigSettings.SyncItem> list, int i2) {
        Map<String, List<GlobalConfigSettings.SyncItem>> map;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i == 6 && this.mQueueSize.decrementAndGet() == 0 && (map = this.mTriggerOccasionQueue) != null && !map.isEmpty()) {
            HandlerTimerTaskManager.inst().schedule(new DelayTriggerTask(), 2000L);
        }
        ThreadPool.inst().getDefaultCheckUpdateExecutor().execute(new Runnable(this, list2, i2, i) { // from class: com.bytedance.geckox.policy.v4.SyncQueueRequestManager.1
            final /* synthetic */ SyncQueueRequestManager this$0;
            final /* synthetic */ List val$queue;
            final /* synthetic */ int val$reqType;
            final /* synthetic */ int val$updatePriority;

            {
                List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$queue = list3;
                this.val$updatePriority = i2;
                this.val$reqType = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    SyncQueueRequestManager.access$300(this.this$0, this.val$queue);
                    if (this.val$queue.isEmpty()) {
                        return;
                    }
                    GeckoLogger.d(GeckoClient.TAG, "sync queue filter unregistered gecko", this.this$0.mOccasion4UpdateMap);
                    Chain<Object> newPipelineV4 = GeckoPipeline.newPipelineV4(this.this$0.mConfig, (List<GlobalConfigSettings.SyncItem>) this.val$queue, new OptionCheckUpdateParams().setChannelUpdatePriority(this.val$updatePriority), new LoopInterceptorCallbackImpl());
                    newPipelineV4.setPipelineData(Constants.PipelineBundleKey.REQ_TYPE, Integer.valueOf(this.val$reqType));
                    GeckoLogger.d(GeckoClient.TAG, "sync queue execute check update,req type:" + this.val$reqType, this.val$queue);
                    newPipelineV4.proceed(null);
                } catch (Exception e) {
                    GeckoLogger.d(GeckoClient.TAG, "sync queue check update failed", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class DelayTriggerTask extends HandlerTask {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 7;
        }

        private DelayTriggerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            GeckoLogger.d(GeckoClient.TAG, "trigger update start delay 2s");
            ArrayList arrayList = new ArrayList();
            Iterator it = SyncQueueRequestManager.this.mTriggerOccasionQueue.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            SyncQueueRequestManager.this.mTriggerOccasionQueue.clear();
            SyncQueueRequestManager.access$100(SyncQueueRequestManager.this, 7, arrayList, 0);
        }
    }

    public static void registerAccessKeyUpdateOccasion(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (mOccasion4RequestMap == null) {
            mOccasion4RequestMap = new ConcurrentHashMap();
        }
        GeckoLogger.d(GeckoClient.TAG, "register accessKey update occasion:" + str, str2);
        Map map = (Map) ZeusTransformUtils.preCheckCast(mOccasion4RequestMap.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            Hashtable hashtable = new Hashtable();
            hashtable.put(str2, new UpdateModel());
            mOccasion4RequestMap.put(str, hashtable);
            return;
        }
        map.put(str2, new UpdateModel());
    }

    public static void registerGroupUpdateOccasion(String str, String str2, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (list2 == null || list2.isEmpty()) {
            registerAccessKeyUpdateOccasion(str, str2);
            return;
        }
        if (mOccasion4RequestMap == null) {
            mOccasion4RequestMap = new ConcurrentHashMap();
        }
        GeckoLogger.d(GeckoClient.TAG, "register group update occasion:" + str, str2, list2);
        Map map = (Map) ZeusTransformUtils.preCheckCast(mOccasion4RequestMap.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            Hashtable hashtable = new Hashtable();
            hashtable.put(str2, new UpdateModel(new CopyOnWriteArrayList(list2), null));
            mOccasion4RequestMap.put(str, hashtable);
            return;
        }
        UpdateModel updateModel = (UpdateModel) ZeusTransformUtils.preCheckCast(map.get(str2), UpdateModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (updateModel == null) {
            map.put(str2, new UpdateModel(new CopyOnWriteArrayList(list2), null));
            return;
        }
        if (updateModel.getGroups() == null && updateModel.getChannels() == null) {
            return;
        }
        if (updateModel.getGroups() == null) {
            updateModel.setGroups(new CopyOnWriteArrayList(list2));
        } else {
            updateModel.getGroups().addAll(list2);
        }
    }

    public static void registerChannelUpdateOccasion(String str, String str2, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (list2 == null || list2.isEmpty()) {
            registerAccessKeyUpdateOccasion(str, str2);
            return;
        }
        if (mOccasion4RequestMap == null) {
            mOccasion4RequestMap = new ConcurrentHashMap();
        }
        GeckoLogger.d(GeckoClient.TAG, "register channel update occasion:" + str, str2, list2);
        Map map = (Map) ZeusTransformUtils.preCheckCast(mOccasion4RequestMap.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            Hashtable hashtable = new Hashtable();
            hashtable.put(str2, new UpdateModel(null, new CopyOnWriteArrayList(list2)));
            mOccasion4RequestMap.put(str, hashtable);
            return;
        }
        UpdateModel updateModel = (UpdateModel) ZeusTransformUtils.preCheckCast(map.get(str2), UpdateModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (updateModel == null) {
            map.put(str2, new UpdateModel(null, new CopyOnWriteArrayList(list2)));
            return;
        }
        if (updateModel.getGroups() == null && updateModel.getChannels() == null) {
            return;
        }
        if (updateModel.getChannels() == null) {
            updateModel.setChannels(new CopyOnWriteArrayList(list2));
        } else {
            updateModel.getChannels().addAll(list2);
        }
    }

    private List<GlobalConfigSettings.SyncItem> triggerOccasion(String str, boolean z) {
        Map<String, List<GlobalConfigSettings.SyncItem>> map;
        List<GlobalConfigSettings.SyncItem> list;
        if (!GeckoGlobalManager.inst().isGeckoEnable() || TextUtils.isEmpty(str) || (map = this.mOccasion4UpdateMap) == null || map.isEmpty()) {
            return null;
        }
        if (z) {
            list = (List) ZeusTransformUtils.preCheckCast(this.mOccasion4UpdateMap.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map<String, Map<String, UpdateModel>> map2 = mOccasion4RequestMap;
            if (map2 != null) {
                map2.remove(str);
            }
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(this.mOccasion4UpdateMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        GeckoLogger.d(GeckoClient.TAG, "registered occasion is triggered:" + str, list);
        return list;
    }

    public boolean triggerUpdateOccasion(String str, int i, boolean z) {
        List<GlobalConfigSettings.SyncItem> triggerOccasion = triggerOccasion(str, z);
        if (triggerOccasion == null || triggerOccasion.isEmpty()) {
            return false;
        }
        executeQueueUpdate(str.startsWith(Constants.OCCASION_GECKO_REGISTER) ? 0 : 7, triggerOccasion, i);
        return true;
    }

    public boolean triggerUpdateOccasionLately(String str, int i, boolean z) {
        List<GlobalConfigSettings.SyncItem> triggerOccasion = triggerOccasion(str, z);
        if (triggerOccasion == null || triggerOccasion.isEmpty()) {
            return false;
        }
        GeckoLogger.d(GeckoClient.TAG, "trigger update occasion lately");
        if (this.mQueueSize.get() == 0) {
            executeQueueUpdate(7, triggerOccasion, i);
        } else {
            if (this.mTriggerOccasionQueue == null) {
                this.mTriggerOccasionQueue = new ConcurrentHashMap();
            }
            List<GlobalConfigSettings.SyncItem> list = (List) ZeusTransformUtils.preCheckCast(this.mTriggerOccasionQueue.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list == null) {
                list = new CopyOnWriteArrayList<>();
            }
            list.addAll(triggerOccasion);
            this.mTriggerOccasionQueue.put(str, list);
        }
        return true;
    }

    public void cancelTriggerUpdate(String str) {
        Map<String, List<GlobalConfigSettings.SyncItem>> map = this.mTriggerOccasionQueue;
        if (map == null) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "cancel trigger update,occasion:" + str, (List) ZeusTransformUtils.preCheckCast(map.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void filterAndStoreUpdate(List<GlobalConfigSettings.RequestConfig> list) {
        Map<String, Map<String, UpdateModel>> map;
        Iterator<Map.Entry<String, Map<String, UpdateModel>>> it;
        Map map2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty() || (map = mOccasion4RequestMap) == null) {
            return;
        }
        Iterator<Map.Entry<String, Map<String, UpdateModel>>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int size = list2.size() - 1;
            while (size >= 0) {
                List<GlobalConfigSettings.SyncItem> sync = ((GlobalConfigSettings.RequestConfig) ZeusTransformUtils.preCheckCast(list2.get(size), GlobalConfigSettings.RequestConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSync();
                int size2 = sync.size() - 1;
                while (size2 >= 0) {
                    GlobalConfigSettings.SyncItem syncItem = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(sync.get(size2), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String accessKey = syncItem.getAccessKey();
                    UpdateModel updateModel = (UpdateModel) ZeusTransformUtils.preCheckCast(map3.get(accessKey), UpdateModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (updateModel != null) {
                        if (updateModel.getGroups() == null && updateModel.getChannels() == null) {
                            GlobalConfigSettings.SyncItem syncItem2 = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(hashMap.get(accessKey), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (syncItem2 == null) {
                                hashMap.put(accessKey, new GlobalConfigSettings.SyncItem(accessKey, new ArrayList(syncItem.getGroup()), new ArrayList(syncItem.getTarget())));
                            } else {
                                syncItem2.getTarget().addAll(syncItem.getTarget());
                                syncItem2.getGroup().addAll(syncItem.getGroup());
                            }
                            sync.remove(size2);
                        } else {
                            List<String> group = syncItem.getGroup();
                            List<String> target = syncItem.getTarget();
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            if (updateModel.getGroups() != null && !updateModel.getGroups().isEmpty()) {
                                Iterator<String> it3 = updateModel.getGroups().iterator();
                                while (it3.hasNext()) {
                                    Iterator<Map.Entry<String, Map<String, UpdateModel>>> it4 = it2;
                                    Map map4 = map3;
                                    String str = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    if (group.contains(str)) {
                                        arrayList.add(str);
                                        group.remove(str);
                                    }
                                    it2 = it4;
                                    map3 = map4;
                                }
                            }
                            it = it2;
                            map2 = map3;
                            if (updateModel.getChannels() != null && !updateModel.getChannels().isEmpty()) {
                                Iterator<String> it5 = updateModel.getChannels().iterator();
                                while (it5.hasNext()) {
                                    String str2 = (String) ZeusTransformUtils.preCheckCast(it5.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                    if (target.contains(str2)) {
                                        arrayList2.add(str2);
                                        target.remove(str2);
                                    }
                                }
                            }
                            if ((group == null || group.isEmpty()) && (target == null || target.isEmpty())) {
                                sync.remove(size2);
                            }
                            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                                GlobalConfigSettings.SyncItem syncItem3 = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(hashMap.get(accessKey), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (syncItem3 == null) {
                                    hashMap.put(accessKey, new GlobalConfigSettings.SyncItem(accessKey, arrayList, arrayList2));
                                } else {
                                    syncItem3.getTarget().addAll(arrayList2);
                                    syncItem3.getGroup().addAll(arrayList);
                                }
                            }
                            size2--;
                            it2 = it;
                            map3 = map2;
                        }
                    }
                    it = it2;
                    map2 = map3;
                    size2--;
                    it2 = it;
                    map3 = map2;
                }
                Iterator<Map.Entry<String, Map<String, UpdateModel>>> it6 = it2;
                Map map5 = map3;
                if (sync.isEmpty()) {
                    list2.remove(size);
                }
                size--;
                it2 = it6;
                map3 = map5;
            }
            Iterator<Map.Entry<String, Map<String, UpdateModel>>> it7 = it2;
            if (!hashMap.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it8 = hashMap.entrySet().iterator();
                while (it8.hasNext()) {
                    arrayList3.add(((Map.Entry) ZeusTransformUtils.preCheckCast(it8.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue());
                }
                if (this.mOccasion4UpdateMap == null) {
                    this.mOccasion4UpdateMap = new HashMap();
                }
                List list3 = (List) ZeusTransformUtils.preCheckCast(this.mOccasion4UpdateMap.get(entry.getKey()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list3 != 0) {
                    list3.addAll(arrayList3);
                    arrayList3 = list3;
                }
                this.mOccasion4UpdateMap.put(entry.getKey(), arrayList3);
            }
            it2 = it7;
        }
    }

    private void filterUnRegisterRequest(List<GlobalConfigSettings.SyncItem> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int size = list2.size() - 1; size >= 0; size--) {
            GlobalConfigSettings.SyncItem syncItem = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(list2.get(size), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String accessKey = syncItem.getAccessKey();
            if ((syncItem.getGroup() == null || !syncItem.getGroup().contains(Constants.ON_DEMAND_GROUP)) && !GeckoGlobalManager.inst().getAccessKeyDirs().containsKey(accessKey) && !GeckoGlobalManager.inst().getCustomValueParams().containsKey(accessKey)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(syncItem);
                if (this.mOccasion4UpdateMap == null) {
                    this.mOccasion4UpdateMap = new HashMap();
                }
                this.mOccasion4UpdateMap.put("occasion_gecko_register-" + accessKey, arrayList);
                list2.remove(size);
            }
        }
    }

    public static Map<String, Map<String, UpdateModel>> getOccasion4RequestMap() {
        return mOccasion4RequestMap;
    }

    public Map<String, List<GlobalConfigSettings.SyncItem>> getOccasion4UpdateMap() {
        return this.mOccasion4UpdateMap;
    }
}
