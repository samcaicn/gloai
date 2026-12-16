package com.bytedance.applog.manager;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.monitor.AppLogMonitor;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.store.BaseData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AppLogCache {
    private static final List<String> logTags = Collections.singletonList("AppLogCache");
    private final AppLogInstance appLogInstance;
    private final LinkedList<BaseData> sDatas = new LinkedList<>();
    private final LinkedList<String> sStrings = new LinkedList<>();
    private volatile int maxCacheEventNum = 1000;

    public AppLogCache(AppLogInstance appLogInstance) {
        this.appLogInstance = appLogInstance;
    }

    public void cache(BaseData baseData) {
        synchronized (this.sDatas) {
            if (this.sDatas.size() > this.maxCacheEventNum) {
                BaseData baseData2 = (BaseData) ZeusTransformUtils.preCheckCast(this.sDatas.poll(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.appLogInstance.getMonitor().record(baseData2, MonitorState.f_cache);
                this.appLogInstance.getMonitor().recordCustomState(MonitorKey.f_cache_event, AppLogMonitor.extractEventName(baseData2));
                this.appLogInstance.getLogger().warn(logTags, "AppLogCache overflow remove data: {}", baseData2);
            }
            this.sDatas.add(baseData);
        }
    }

    public void cache(String[] strArr) {
        synchronized (this.sStrings) {
            if (this.sStrings.size() > this.maxCacheEventNum) {
                String str = (String) ZeusTransformUtils.preCheckCast(this.sStrings.poll(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                BaseData fromIpc = BaseData.fromIpc(str);
                this.appLogInstance.getMonitor().record(fromIpc, MonitorState.f_cache);
                this.appLogInstance.getMonitor().recordCustomState(MonitorKey.f_cache_event, AppLogMonitor.extractEventName(fromIpc));
                this.appLogInstance.getLogger().warn(logTags, "AppLogCache overflow2 remove data: " + str, new Object[0]);
            }
            this.sStrings.addAll(Arrays.asList(strArr));
        }
    }

    public int dumpData(ArrayList<BaseData> arrayList) {
        int size;
        synchronized (this.sDatas) {
            size = this.sDatas.size();
            arrayList.addAll(this.sDatas);
            this.sDatas.clear();
        }
        return size;
    }

    public String[] getArray() {
        int size = this.sStrings.size();
        if (size <= 0) {
            return null;
        }
        String[] strArr = new String[size];
        this.sStrings.toArray(strArr);
        this.sStrings.clear();
        return strArr;
    }

    public void setMaxCacheEventNum(int i) {
        this.maxCacheEventNum = Math.max(i, 200);
    }
}
