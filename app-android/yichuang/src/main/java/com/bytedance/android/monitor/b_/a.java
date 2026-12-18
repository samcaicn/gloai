package com.bytedance.android.monitor.b_;

import org.json.JSONObject;

/* compiled from: BaseMonitorData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a implements f {
    public abstract void a(JSONObject jSONObject);

    @Override // com.bytedance.android.monitor.b_.f
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject);
        return jSONObject;
    }
}
