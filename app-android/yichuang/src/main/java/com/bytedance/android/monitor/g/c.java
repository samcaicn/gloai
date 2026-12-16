package com.bytedance.android.monitor.g;

import com.bytedance.applog.server.Api;
import org.json.JSONObject;

/* compiled from: AbsHybridMonitorStatusService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c extends b implements com.bytedance.android.monitor.a.e {
    String b;

    public abstract void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2);

    @Override // com.bytedance.android.monitor.a.e
    public void a(String str) {
        this.b = str;
    }

    @Override // com.bytedance.android.monitor.a.e
    public void b(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            a(str, i, jSONObject, a(jSONObject2));
        } catch (Exception unused) {
        }
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitor.l.a.a(jSONObject, "tag", "ttlive_sdk");
        com.bytedance.android.monitor.l.a.a(jSONObject2, Api.KEY_AID, this.b);
        com.bytedance.android.monitor.l.a.a(jSONObject2, "extra", jSONObject);
        return jSONObject2;
    }
}
