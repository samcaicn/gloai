package com.bytedance.android.monitor.webview;

import com.bytedance.apm.ApmAgent;
import org.json.JSONObject;

/* compiled from: TTLiveWebViewMonitorDefault.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements a {
    @Override // com.bytedance.android.monitor.webview.a
    public void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            ApmAgent.monitorEvent(str, (JSONObject) null, (JSONObject) null, jSONObject2);
        } catch (Throwable th) {
            com.bytedance.android.monitor.util.c.a(th);
        }
    }
}
