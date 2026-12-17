package com.bytedance.android.livesdk.utils;

import android.os.SystemClock;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import org.json.JSONObject;

/* compiled from: LiveWsMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class at extends com.bytedance.android.live.core.monitor.a {
    private static final String a = com.bytedance.android.live.core.c.e.a("ttlive_ws_connect_status");
    private static final String b = com.bytedance.android.live.core.c.e.b("ttlive_ws_connect_status");
    private long c;
    private boolean d = false;

    public void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c = SystemClock.uptimeMillis();
    }

    public long b() {
        long uptimeMillis = this.c > 0 ? SystemClock.uptimeMillis() - this.c : 0L;
        this.c = 0L;
        this.d = false;
        return uptimeMillis;
    }

    public void a(long j) {
        long b2 = b();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        com.bytedance.android.live.core.monitor.f.a(a, 0, b2, jSONObject);
    }

    public void a(long j, int i, String str) {
        b();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        a(jSONObject, "error_code", i);
        a(jSONObject, "error_msg", str);
        com.bytedance.android.live.core.monitor.f.b(a, 1, jSONObject);
        com.bytedance.android.live.core.monitor.f.a(b, 1, jSONObject);
        com.bytedance.android.livesdk.log.a.a.a().a(com.bytedance.android.livesdk.log.a.b.Room.n, "ttlive_ws_connect_status", 1, jSONObject);
    }

    public void a(long j, String str) {
        b();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, IPerformanceManager.Params.room_id, j);
        a(jSONObject, "reason", str);
        com.bytedance.android.live.core.monitor.f.b(a, 2, jSONObject);
        com.bytedance.android.livesdk.log.a.a.a().a(com.bytedance.android.livesdk.log.a.b.Room.n, "ttlive_ws_connect_status", 2, jSONObject);
    }
}
