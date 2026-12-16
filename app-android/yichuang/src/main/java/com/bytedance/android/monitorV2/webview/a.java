package com.bytedance.android.monitorV2.webview;

import com.bytedance.apm.ApmAgent;
import org.json.JSONObject;

/* compiled from: HybridMonitorDefault.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    @Override // com.bytedance.android.monitorV2.webview.b
    public void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            ApmAgent.monitorEvent(str, (JSONObject) null, (JSONObject) null, jSONObject2);
            com.bytedance.android.monitorV2.l.b.b("WebViewMonitorDefault", "apm upload: " + str);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }
}
