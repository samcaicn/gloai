package com.bytedance.applog.engine;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.IHeaderCustomTimelyCallback;
import com.bytedance.applog.forward.EventForward;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.manager.DeviceManager;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.store.DbStore;
import com.bytedance.applog.store.ForwardEvent;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.util.SensitiveUtils;
import com.bytedance.applog.util.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ForwardSender extends BaseWorker {
    private static final List<String> logTags = Collections.singletonList("ForwardSender");
    private final EventForward mEventForward;

    @Override // com.bytedance.applog.engine.BaseWorker
    public String getName() {
        return "ForwardSender";
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public boolean needNet() {
        return true;
    }

    public ForwardSender(Engine engine, EventForward eventForward) {
        super(engine);
        this.mEventForward = eventForward;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long nextInterval() {
        EventForward eventForward = this.mEventForward;
        if (eventForward != null) {
            return eventForward.getInterval();
        }
        return this.mEngine.getConfig().getEventInterval();
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public long[] getRetryIntervals() {
        return RETRY_SAME;
    }

    @Override // com.bytedance.applog.engine.BaseWorker
    public synchronized boolean doWork(int i) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        Session session = this.mEngine.getSession();
        IAppLogLogger logger = getAppLog().getLogger();
        List<String> list = logTags;
        Object[] objArr = new Object[4];
        z = false;
        objArr[0] = getName();
        objArr[1] = Long.valueOf(currentTimeMillis);
        objArr[2] = session != null ? session.getId() : "null";
        objArr[3] = Integer.valueOf(i);
        logger.debug(list, "{} start doWork curTs={}, curSid={}, requestFrom={}", objArr);
        DbStore dbStore = this.mEngine.getDbStore();
        DeviceManager dm = this.mEngine.getDm();
        if (dm.isValidDidAndIid() && this.mEventForward != null) {
            JSONObject transferHeader = SensitiveUtils.transferHeader(dm.getCopiedHeader());
            if (dm.isValidDidAndIid(transferHeader)) {
                IHeaderCustomTimelyCallback headerCustomCallback = getAppLog().getHeaderCustomCallback();
                if (headerCustomCallback != null) {
                    headerCustomCallback.updateHeader(transferHeader);
                }
                List<ForwardEvent> queryForwardEvents = dbStore.queryForwardEvents();
                if (queryForwardEvents != null && !queryForwardEvents.isEmpty()) {
                    dbStore.deleteForwardEvents(queryForwardEvents);
                    trySendPack(queryForwardEvents, transferHeader, i);
                }
                z = true;
            } else {
                getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_device_none);
            }
        } else {
            getAppLog().getMonitor().record(MonitorKey.pack, MonitorState.f_device_none);
        }
        return z;
    }

    private void trySendPack(List<ForwardEvent> list, JSONObject jSONObject, int i) {
        boolean z;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mEventForward == null) {
            return;
        }
        Iterator it = list2.iterator();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            JSONArray jSONArray = new JSONArray();
            Pack pack = new Pack();
            pack.setData(getAppLog().getAppId(), jSONObject, null, null, null, new JSONArray[]{null, jSONArray, null}, new long[]{0, 0, 0}, null, null, i);
            while (it.hasNext()) {
                ForwardEvent forwardEvent = (ForwardEvent) ZeusTransformUtils.preCheckCast(it.next(), ForwardEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONArray.put(forwardEvent.toPackJson());
                if (!LogUtils.isDisabled() && Utils.isNotEmpty(forwardEvent.localEventId)) {
                    hashSet.add(forwardEvent.localEventId);
                }
                if (jSONArray.length() == 200) {
                    break;
                }
            }
            pack.toBytes();
            arrayList.add(pack);
        }
        String encryptSendLogUri = getAppLog().getApiParamsUtil().encryptSendLogUri((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getAppLog().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.mEventForward.getUri());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            z &= getAppLog().getApi().trySendForward(encryptSendLogUri, (Pack) ZeusTransformUtils.preCheckCast(it2.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (LogUtils.isDisabled()) {
            return;
        }
        Sender.sendPackUpload2Devtools(this.mEngine.getAppLog().getAppId(), hashSet, z);
    }
}
