package com.bytedance.applog.engine;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.engine.Engine;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.priority.EventPriority;
import com.bytedance.applog.priority.EventPriorityItem;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.DbStore;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.throttle.BackoffController;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Sender extends BaseWorker {
    private static final long INTERVAL_PACK = 10000;
    private static final long INTERVAL_PLAY = 50000;
    private static final String TAG = "Sender";
    private static final List<String> logTags = Collections.singletonList(TAG);
    private long doWorkTimeout;
    private final CongestionController mCongestionController;
    private final EventPriorityItem mEventPriorityItem;
    private final String mName;
    private final long[] mRetryIntervals;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Sender(Engine engine) {
        super(engine);
        this.mRetryIntervals = new long[]{INTERVAL_PACK};
        this.doWorkTimeout = 0L;
        this.mEventPriorityItem = null;
        this.mName = TAG;
        this.mCongestionController = new CongestionController(TAG, engine.getConfig(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Sender(Engine engine, EventPriorityItem eventPriorityItem) {
        super(engine);
        long[] jArr = {INTERVAL_PACK};
        this.mRetryIntervals = jArr;
        this.doWorkTimeout = 0L;
        this.mEventPriorityItem = eventPriorityItem;
        String str = "Sender_p_" + eventPriorityItem.getPriority();
        this.mName = str;
        long eventInterval = eventPriorityItem.getEventInterval();
        if (eventInterval < INTERVAL_PACK) {
            jArr[0] = eventInterval;
        }
        this.mCongestionController = new CongestionController(str, engine.getConfig(), eventPriorityItem);
    }

    public CongestionController getCongestionController() {
        return this.mCongestionController;
    }

    public void setWorkTimeout(long j) {
        this.doWorkTimeout = j;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public boolean needNet() {
        return !this.mImmediately;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long nextInterval() {
        if (this.mEventPriorityItem != null) {
            EventPriority eventPriority = this.mEngine.getConfig().getEventPriority();
            if (eventPriority != null && eventPriority.isPreferBatchEventInterval()) {
                long eventInterval = this.mEngine.getConfig().getEventInterval();
                if (eventInterval <= this.mEventPriorityItem.getEventInterval()) {
                    return eventInterval;
                }
            }
            return this.mEventPriorityItem.getEventInterval();
        }
        return this.mEngine.getConfig().getEventInterval();
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long[] getRetryIntervals() {
        return this.mRetryIntervals;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8 A[Catch: all -> 0x0102, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x0030, B:8:0x0046, B:10:0x0050, B:16:0x006a, B:18:0x0070, B:19:0x007f, B:21:0x0091, B:23:0x009f, B:25:0x00a9, B:26:0x00ac, B:28:0x00b0, B:31:0x00b7, B:32:0x00c2, B:34:0x00c8, B:38:0x00cc, B:39:0x00bd, B:40:0x00e1, B:41:0x00f1), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc A[Catch: all -> 0x0102, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0029, B:6:0x0030, B:8:0x0046, B:10:0x0050, B:16:0x006a, B:18:0x0070, B:19:0x007f, B:21:0x0091, B:23:0x009f, B:25:0x00a9, B:26:0x00ac, B:28:0x00b0, B:31:0x00b7, B:32:0x00c2, B:34:0x00c8, B:38:0x00cc, B:39:0x00bd, B:40:0x00e1, B:41:0x00f1), top: B:2:0x0001 }] */
    @Override // com.bytedance.applog.engine.BaseWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean doWork(int r12) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.engine.Sender.doWork(int):boolean");
    }

    private Engine.PackSendResult send(ConfigManager configManager, String[] strArr, List<Pack> list, int i, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Engine.PackSendResult packSendResult = new Engine.PackSendResult();
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pack pack = (Pack) ZeusTransformUtils.preCheckCast(it.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (isWorkingTimeout(j)) {
                getAppLog().getLogger().debug(logTags, "{} work is timeout, break send pack", this.mName);
                break;
            }
            Map<String, String> commonHttpHeaders = this.mEngine.getUriConfig().getCommonHttpHeaders();
            String pack2 = pack.toString();
            if (pack.data == null || pack.data.length == 0) {
                packSendResult.mSended.add(pack);
                getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_send_check);
                getAppLog().getLogger().warn(logTags, "{} send empty pack: {}", this.mName, pack2);
            } else {
                if (!this.mCongestionController.isCanSend()) {
                    getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_congestion_control);
                    getAppLog().getLogger().warn(logTags, "{} CongestionController not allowed to send: {}", this.mName, pack2);
                    break;
                }
                BackoffController backoffController = getBackoffController(configManager);
                if (backoffController != null && backoffController.backoffLogRequestAsRatio(i)) {
                    getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_backoff_ratio);
                    getAppLog().getLogger().warn(logTags, "{} backoff request as ratio not allowed to send: {}", this.mName, pack2);
                } else if (getAppLog().getAdjustTerminate() && pack.interceptExpiredTerminate(this.mEngine.getSession())) {
                    getAppLog().getLogger().warn(logTags, "{} adjust terminate not allowed to send: {}", this.mName, pack2);
                } else {
                    IAppLogLogger logger = getAppLog().getLogger();
                    List<String> list3 = logTags;
                    logger.debug(list3, "{} send pack start: {}", this.mName, pack2);
                    int send = getAppLog().getApi().send(strArr, pack.data, this.mEngine, pack.getPackKeyAndIv(), pack.encodeType, pack.encodeHeaders, commonHttpHeaders, true);
                    pack.failHttpCode = send;
                    getAppLog().getLogger().debug(list3, "{} send pack end: {}, resp code: {}", this.mName, pack2, Integer.valueOf(send));
                    if (Api.checkIfJamMsg(send)) {
                        this.mCongestionController.handleException();
                        packSendResult.mFailed.add(pack);
                        getAppLog().getMonitor().recordCustomState(MonitorKey.log_send, "f_result_code:" + send);
                        sendPackUpload2Devtools(this.mEngine.getAppLog().getAppId(), pack.getEventLocalIds(), false);
                        break;
                    }
                    if (send == 200) {
                        this.mCongestionController.handleSuccess();
                        packSendResult.mSended.add(pack);
                        sendPackUpload2Devtools(this.mEngine.getAppLog().getAppId(), pack.getEventLocalIds(), true);
                    } else {
                        packSendResult.mFailed.add(pack);
                        EventPriorityItem eventPriorityItem = this.mEventPriorityItem;
                        if (eventPriorityItem != null) {
                            eventPriorityItem.checkPriorityUrisValid(send);
                        }
                        getAppLog().getMonitor().recordCustomState(MonitorKey.log_send, "f_result_code:" + send);
                        sendPackUpload2Devtools(this.mEngine.getAppLog().getAppId(), pack.getEventLocalIds(), false);
                    }
                }
            }
        }
        return packSendResult;
    }

    private void trySendPack(int i, long j) {
        List<Pack> sortPackList = sortPackList(this.mEngine.getDbStore(), i);
        if (sortPackList.size() > 0) {
            Engine.PackSendResult send = send(this.mEngine.getConfig(), getAppLog().getApiParamsUtil().getSendLogUris(this.mEngine, false, this.mEventPriorityItem), sortPackList, i, j);
            getAppLog().getLogger().debug(logTags, this.mName + " " + send.mSended.size() + " " + sortPackList.size(), new Object[0]);
            this.mEngine.doUpdatePackSendResult(send);
        }
    }

    private List<Pack> sortPackList(DbStore dbStore, int i) {
        DataIsolateKey isolateKey;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int maxPackOnceReport = getAppLog().getMaxPackOnceReport();
        if (i == 4) {
            maxPackOnceReport = 8;
        } else if (i == 12) {
            maxPackOnceReport = 16;
        }
        Iterator<Pack> it = dbStore.queryPack(maxPackOnceReport, this.mEventPriorityItem).iterator();
        while (it.hasNext()) {
            Pack pack = (Pack) ZeusTransformUtils.preCheckCast(it.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (getAppLog().getDataIsolateKey() != null && getAppLog().getDataIsolateCallback() != null && (isolateKey = pack.getIsolateKey()) != null && !getAppLog().getDataIsolateCallback().allowIsolateDataReport(isolateKey, pack.getIsolateKeyValue())) {
                getAppLog().getLogger().debug(logTags, "Pack:{} is not allowed send by isolate rule [{}, {}]", pack, isolateKey, pack.getIsolateKeyValue());
            } else if (pack.hasForegroundLaunch()) {
                arrayList2.add(pack);
            } else if (pack.hasTerminate()) {
                arrayList3.add(pack);
            } else {
                arrayList.add(pack);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.addAll(arrayList3);
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(!arrayList.isEmpty() ? 1 : 0, arrayList2);
        }
        return arrayList;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public String getName() {
        return this.mName;
    }

    private boolean isWorkingTimeout(long j) {
        return this.doWorkTimeout > 0 && System.currentTimeMillis() - j >= this.doWorkTimeout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tryUpdateCongestionMaxRequestFrequency(EventPriorityItem eventPriorityItem, int i) {
        if (eventPriorityItem == this.mEventPriorityItem) {
            this.mCongestionController.updateMaxRequestFrequency(i);
        }
    }

    private BackoffController getBackoffController(ConfigManager configManager) {
        EventPriorityItem eventPriorityItem = this.mEventPriorityItem;
        if (eventPriorityItem != null) {
            return eventPriorityItem.getBackoffController();
        }
        return configManager.getDefaultBackoffController();
    }

    public static void sendPackUpload2Devtools(String str, Set<String> set, boolean z) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (set2 == null || set2.isEmpty() || LogUtils.isDisabled()) {
            return;
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new EventBus.DataFetcher(str, set2, z) { // from class: com.bytedance.applog.engine.Sender.1
            final /* synthetic */ String val$appId;
            final /* synthetic */ Set val$eventIds;
            final /* synthetic */ boolean val$success;

            {
                this.val$eventIds = (Set) ZeusTransformUtils.wrapperContextForParams(set2, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.val$success = z;
            }

            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("$$APP_ID", this.val$appId);
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = this.val$eventIds.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                    jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                    jSONObject.put("$$UPLOAD_STATUS", this.val$success ? "success" : "failed");
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }
}
