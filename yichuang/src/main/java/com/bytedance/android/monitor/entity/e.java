package com.bytedance.android.monitor.entity;

import com.bytedance.android.monitor.b_.a;
import com.bytedance.android.monitor.util.g;
import com.bytedance.applog.server.Api;
import org.json.JSONObject;

/* compiled from: NativeCommon.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends a {
    public String f;
    public JSONObject g;
    public long h;
    public Boolean k;
    public String a = null;
    public String b = g.a();
    public String c = null;
    public String d = null;
    public long e = 0;
    public long i = 0;
    public long j = 0;

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        com.bytedance.android.monitor.util.e.a(jSONObject, "navigation_id", this.b);
        com.bytedance.android.monitor.util.e.a(jSONObject, "url", this.a);
        com.bytedance.android.monitor.util.e.a(jSONObject, "container_type", this.c);
        com.bytedance.android.monitor.util.e.a(jSONObject, "click_start", this.e);
        com.bytedance.android.monitor.util.e.a(jSONObject, Api.KEY_SDK_VERSION, "1.2.2-rc.0");
        com.bytedance.android.monitor.util.e.a(jSONObject, "virtual_aid", this.f);
        com.bytedance.android.monitor.util.e.a(jSONObject, "context", this.g);
        com.bytedance.android.monitor.util.e.a(jSONObject, "debug_context", new JSONObject());
        long j = this.h;
        if (j != 0) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "container_init_ts", j);
        }
        Boolean bool = this.k;
        if (bool != null) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "container_reuse", (Object) bool);
        }
    }
}
