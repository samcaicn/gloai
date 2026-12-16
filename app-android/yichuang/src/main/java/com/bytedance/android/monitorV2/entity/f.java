package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.a.a;
import com.bytedance.android.monitorV2.util.h;
import com.bytedance.applog.server.Api;
import org.json.JSONObject;

/* compiled from: NativeCommon.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends a {
    public String e;
    public JSONObject f;
    public long h;
    public Boolean i;
    public String a = null;
    public String b = h.a();
    public String c = null;
    public long d = 0;
    public JSONObject g = new JSONObject();

    @Override // com.bytedance.android.monitorV2.a.a
    public void a(JSONObject jSONObject) {
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "navigation_id", this.b);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "url", this.a);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_type", this.c);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_SDK_VERSION, "1.5.3-rc.10");
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "virtual_aid", this.e);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "context", this.f);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_SDK_VERSION, "1.5.3-rc.10");
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "debug_context", this.g);
        long j = this.h;
        if (j != 0) {
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_init_ts", j);
        }
        Boolean bool = this.i;
        if (bool != null) {
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_reuse", (Object) bool);
        }
        com.bytedance.android.monitorV2.util.f.a(this.g, "monitor_package", "monitorV2");
    }

    public void a(String str, Object obj) {
        if (this.f == null) {
            this.f = new JSONObject();
        }
        com.bytedance.android.monitorV2.util.f.a(this.f, str, String.valueOf(obj));
    }

    public void b(JSONObject jSONObject) {
        if (this.f == null) {
            this.f = new JSONObject();
        }
        com.bytedance.android.monitorV2.util.f.a(this.f, jSONObject);
    }
}
