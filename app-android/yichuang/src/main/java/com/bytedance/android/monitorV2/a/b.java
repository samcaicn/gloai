package com.bytedance.android.monitorV2.a;

import com.bytedance.android.monitorV2.util.f;
import org.json.JSONObject;

/* compiled from: BaseNativeInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b extends a {
    public String a;

    public b(String str) {
        this.a = null;
        this.a = str;
    }

    @Override // com.bytedance.android.monitorV2.a.a
    public JSONObject a() {
        JSONObject a = super.a();
        f.a(a, "event_type", this.a);
        return a;
    }

    public String toString() {
        return "BaseNativeInfo{eventType='" + this.a + "'}";
    }
}
