package com.bytedance.applog.monitor;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.store.Event;
import com.bytedance.applog.store.EventMisc;
import com.bytedance.applog.store.EventV3;
import com.bytedance.applog.store.Launch;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.store.Terminate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AppLogMonitor {
    private static final long DELAY_LOAD_MILLS = 10000;
    private static final String TAG = "AppLogMonitor";
    private static final List<String> logTags = Collections.singletonList(TAG);
    private final AppLogInstance appLogInstance;
    private Monitor sMonitor;

    public AppLogMonitor(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    public synchronized void init(String str, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Log.i(TAG, "[init]: context:" + context2);
        init(str, context2, Monitor.INTERVAL_REPORT);
    }

    public synchronized void init(String str, Context context, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.sMonitor == null) {
            Monitor monitor = new Monitor(null, new IMonitorUploader() { // from class: com.bytedance.applog.monitor.AppLogMonitor.1
                @Override // com.bytedance.applog.monitor.IMonitorUploader
                public boolean onUpload(List<ReportData> list) {
                    List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (list2 == null || list2.size() == 0) {
                        return false;
                    }
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        ReportData reportData = (ReportData) ZeusTransformUtils.preCheckCast(it.next(), ReportData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (reportData != null) {
                            if (AppLogMonitor.this.appLogInstance.isDebugMode()) {
                                AppLogMonitor.this.appLogInstance.getLogger().debug(AppLogMonitor.logTags, "[onUpload]: reportData.event:" + reportData.event + ",reportData.jsonObject: {}", reportData.jsonObject);
                            }
                            AppLogMonitor.this.appLogInstance.onEventV3(reportData.event, reportData.jsonObject);
                        }
                    }
                    return true;
                }
            }, str + "@");
            this.sMonitor = monitor;
            monitor.setContext(context2, DELAY_LOAD_MILLS);
            this.sMonitor.setReportInterval(j);
            this.sMonitor.setLogger(this.appLogInstance.getLogger());
        }
    }

    public synchronized void init(Context context, Monitor monitor) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.appLogInstance.getLogger().debug(8, "[init applog monitor] context: {}", context2);
        if (monitor == null) {
            return;
        }
        this.sMonitor = monitor;
        monitor.setContext(context2);
        this.sMonitor.setLogger(this.appLogInstance.getLogger());
    }

    public synchronized void init(Context context, IMonitorUploader iMonitorUploader) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IMonitorUploader iMonitorUploader2 = (IMonitorUploader) ZeusTransformUtils.wrapperContextForParams(iMonitorUploader, IMonitorUploader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.appLogInstance.getLogger().debug(8, "[init applog monitor with uploader] context: {}", context2);
        if (this.sMonitor != null) {
            this.appLogInstance.getLogger().warn(8, "[init applog monitor with uploader] monitor is already init.", new Object[0]);
            return;
        }
        if (AppLogHelper.isGlobalInstance(this.appLogInstance)) {
            str = "";
        } else {
            str = this.appLogInstance.getAppId() + "@";
        }
        Monitor monitor = new Monitor(null, iMonitorUploader2, str);
        this.sMonitor = monitor;
        monitor.setContext(context2);
        this.sMonitor.setLogger(this.appLogInstance.getLogger());
    }

    public boolean enabled() {
        return this.sMonitor != null;
    }

    public void record(MonitorKey monitorKey, MonitorState monitorState) {
        Monitor monitor = this.sMonitor;
        if (monitor == null) {
            return;
        }
        monitor.record(monitorKey.name(), monitorState.name());
    }

    public void recordCustomState(MonitorKey monitorKey, String str) {
        Monitor monitor = this.sMonitor;
        if (monitor == null) {
            return;
        }
        monitor.recordCustomState(monitorKey.name(), str);
    }

    public void record(BaseData baseData, MonitorState monitorState) {
        Monitor monitor = this.sMonitor;
        if (monitor == null) {
            return;
        }
        monitor.record(extractKey(baseData).name(), monitorState.name());
    }

    public void recordCount(MonitorKey monitorKey, MonitorState monitorState, int i) {
        Monitor monitor = this.sMonitor;
        if (monitor == null) {
            return;
        }
        monitor.recordCount(monitorKey.name(), monitorState.name(), i);
    }

    public void recordTime(MonitorKey monitorKey, MonitorState monitorState, long j) {
        Monitor monitor = this.sMonitor;
        if (monitor == null) {
            return;
        }
        monitor.recordTime(monitorKey.name(), monitorState.name(), j);
    }

    public void recordResult(List<Pack> list, List<Pack> list2) {
        List<Pack> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Pack> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.sMonitor == null) {
            return;
        }
        recordCountInPack(list3, MonitorState.success);
        recordCountInPack(list4, MonitorState.f_net);
    }

    public void recordCountInPack(Pack pack, MonitorState monitorState) {
        if (this.sMonitor == null || pack == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(pack);
        recordCountInPack(arrayList, monitorState);
    }

    public void recordCountInPack(List<Pack> list, MonitorState monitorState) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.sMonitor == null || list2 == null || list2.size() == 0) {
            return;
        }
        this.sMonitor.recordCount(MonitorKey.pack.name(), monitorState.name(), list2.size());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Pack pack = (Pack) ZeusTransformUtils.preCheckCast(it.next(), Pack.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                JSONObject jSONObject = new JSONObject(pack.getEventCountJSON());
                int optInt = jSONObject.optInt("LAUNCH");
                int optInt2 = jSONObject.optInt("TERMINATE");
                int optInt3 = jSONObject.optInt(Pack.JSON_PARAM_EVENT_V1_COUNT);
                int optInt4 = jSONObject.optInt("EVENT_V3");
                int optInt5 = jSONObject.optInt(Pack.JSON_PARAM_MISC_COUNT);
                int optInt6 = jSONObject.optInt(Pack.JSON_PARAM_IMPRESSION_COUNT);
                String name = (monitorState == MonitorState.f_net ? getFailNetState(pack) : monitorState).name();
                this.sMonitor.recordCount(MonitorKey.launch.name(), name, optInt);
                this.sMonitor.recordCount(MonitorKey.terminate.name(), name, optInt2);
                this.sMonitor.recordCount(MonitorKey.event.name(), name, optInt3);
                this.sMonitor.recordCount(MonitorKey.event_v3.name(), name, optInt4);
                this.sMonitor.recordCount(MonitorKey.log_data.name(), name, optInt5);
                this.sMonitor.recordCount(MonitorKey.item_impression.name(), name, optInt6);
            } catch (Exception e) {
                this.appLogInstance.getLogger().error(logTags, "recordCountInPack failed", e, new Object[0]);
            }
        }
    }

    private MonitorState getFailNetState(Pack pack) {
        MonitorState monitorState = MonitorState.f_net;
        if (pack.failHttpCode < 0) {
            return MonitorState.f_net_minus;
        }
        if (pack.failHttpCode == 0) {
            return MonitorState.f_net_zero;
        }
        if (pack.failHttpCode == 10) {
            return MonitorState.f_net_10;
        }
        if (pack.failHttpCode == 11) {
            return MonitorState.f_net_11;
        }
        if (pack.failHttpCode == 12) {
            return MonitorState.f_net_12;
        }
        if (pack.failHttpCode == 13) {
            return MonitorState.f_net_13;
        }
        if (pack.failHttpCode == 14) {
            return MonitorState.f_net_14;
        }
        if (pack.failHttpCode == 15) {
            return MonitorState.f_net_15;
        }
        if (pack.failHttpCode < 200) {
            return MonitorState.f_net_1xx;
        }
        if (pack.failHttpCode < 300) {
            return MonitorState.f_net_2xx;
        }
        if (pack.failHttpCode < 400) {
            return MonitorState.f_net_3xx;
        }
        if (pack.failHttpCode < 500) {
            return MonitorState.f_net_4xx;
        }
        return pack.failHttpCode < 600 ? MonitorState.f_net_5xx : monitorState;
    }

    private MonitorKey extractKey(BaseData baseData) {
        if (baseData == null) {
            return MonitorKey.monitor_default;
        }
        if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
            return MonitorKey.event;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
            return MonitorKey.event_v3;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventMisc.class)) {
            return MonitorKey.log_data;
        }
        if (ZeusTransformUtils.instanceOf(baseData, Launch.class)) {
            return MonitorKey.launch;
        }
        if (ZeusTransformUtils.instanceOf(baseData, Terminate.class)) {
            return MonitorKey.terminate;
        }
        if (ZeusTransformUtils.instanceOf(baseData, Pack.class)) {
            return MonitorKey.pack;
        }
        return MonitorKey.monitor_default;
    }

    public static String extractEventName(BaseData baseData) {
        if (baseData == null) {
            return "";
        }
        if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
            return ((Event) ZeusTransformUtils.preCheckCast(baseData, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).tag;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
            return ((EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEvent();
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventMisc.class)) {
            return ((EventMisc) ZeusTransformUtils.preCheckCast(baseData, EventMisc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLogType();
        }
        return ZeusTransformUtils.instanceOf(baseData, Launch.class) ? Api.KEY_LAUNCH : ZeusTransformUtils.instanceOf(baseData, Terminate.class) ? "terminate" : ZeusTransformUtils.instanceOf(baseData, Pack.class) ? "pack" : "unknown_event_type";
    }
}
