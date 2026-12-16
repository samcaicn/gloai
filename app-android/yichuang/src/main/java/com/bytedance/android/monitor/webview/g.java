package com.bytedance.android.monitor.webview;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: TTLiveWebViewMonitorConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private JSONObject a;
    private JSONObject b;
    private JSONObject c;
    private JSONObject d;
    private JSONObject e;

    public static String b() {
        return "SlardarHybrid('config',{sendCommonParams:{},monitors:{StaticErrorMonitor:{ignore:[]},StaticPerformanceMonitor:{slowSession:8000,sampleRate:0.1},FPSMonitor:{interval:3000},MemoryMonitor:{interval:3000},PerformanceMonitor:{interval:100,checkPoint:['DOMContentLoaded','load']}}});";
    }

    public g(String str) {
        JSONObject a = com.bytedance.android.monitor.util.e.a(str);
        this.a = com.bytedance.android.monitor.util.e.c(a, "apmReportConfig");
        this.b = com.bytedance.android.monitor.util.e.c(a, "performanceReportConfig");
        this.c = com.bytedance.android.monitor.util.e.c(a, "errorMsgReportConfig");
        this.d = com.bytedance.android.monitor.util.e.c(a, "resourceTimingReportConfig");
        this.e = com.bytedance.android.monitor.util.e.c(a, "commonReportConfig");
    }

    public String a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject, "monitors", jSONObject2);
        com.bytedance.android.monitor.util.e.a(jSONObject, "sendCommonParams", this.e);
        a(jSONObject2, this.a);
        a(jSONObject2, this.b);
        a(jSONObject2, this.c);
        a(jSONObject2, this.d);
        return "SlardarHybrid('config', " + jSONObject.toString() + ")";
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.monitor.util.e.a(jSONObject, str, com.bytedance.android.monitor.util.e.e(jSONObject2, str));
        }
    }
}
