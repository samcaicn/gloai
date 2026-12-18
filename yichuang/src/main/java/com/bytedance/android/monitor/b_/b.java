package com.bytedance.android.monitor.b_;

import org.json.JSONObject;

/* compiled from: BaseNativeInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b extends a {
    public String a;

    public b(String str) {
        this.a = null;
        this.a = str;
    }

    @Override // com.bytedance.android.monitor.b_.a, com.bytedance.android.monitor.b_.f
    public JSONObject a() {
        JSONObject a = super.a();
        com.bytedance.android.monitor.util.e.a(a, "event_type", this.a);
        return a;
    }
}
