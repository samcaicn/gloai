package com.bytedance.android.live.core.monitor;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveColdStartMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static long f3299a;

    public static void a() {
        f3299a = System.currentTimeMillis();
    }

    public static void b() {
        if (f3299a <= 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - f3299a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cold_start_cost_time", currentTimeMillis);
        } catch (JSONException unused) {
        }
        glide.b("ttlive_cold_start_enter_room_all", 0, jSONObject);
        f3299a = 0L;
    }
}
