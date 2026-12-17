package com.bytedance.android.livesdk.chatroom;

import android.os.SystemClock;
import org.json.JSONObject;

/* compiled from: LiveDecorationMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends com.bytedance.android.live.core.monitor.a {
    private long a = 0;

    public void a() {
        this.a = SystemClock.uptimeMillis();
    }

    public long b() {
        long uptimeMillis = this.a > 0 ? SystemClock.uptimeMillis() - this.a : 0L;
        this.a = 0L;
        return uptimeMillis;
    }

    public void c() {
        com.bytedance.android.live.core.monitor.f.a("ttlive_load_decoration_list_all", 0, b(), new JSONObject());
    }

    public void a(int i, String str) {
        b();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        com.bytedance.android.live.core.monitor.f.b("ttlive_load_decoration_list_all", 1, jSONObject);
        com.bytedance.android.live.core.monitor.f.a("ttlive_load_decoration_list_error", 1, jSONObject);
        com.bytedance.android.livesdk.u.a.a.a().a(com.bytedance.android.livesdk.u.a.b.a.n, "ttlive_load_decoration_list", 1, jSONObject);
    }
}
