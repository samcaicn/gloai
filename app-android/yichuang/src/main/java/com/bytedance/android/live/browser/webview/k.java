package com.bytedance.android.live.browser.webview;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebViewMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static long f3249a;

    /* renamed from: b, reason: collision with root package name */
    private static long f3250b;

    public static void a() {
        f3249a = System.currentTimeMillis();
    }

    public static void a(String str) {
        long currentTimeMillis = System.currentTimeMillis() - f3249a;
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = "other";
        }
        a(jSONObject, "from", str);
        com.bytedance.android.live.core.monitor.f.a("ttlive_webview_init_all", currentTimeMillis, jSONObject);
    }

    public static void b() {
        f3250b = System.currentTimeMillis();
    }

    public static void a(String str, String str2, int i) {
        long currentTimeMillis = System.currentTimeMillis() - f3250b;
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = "other";
        }
        a(jSONObject, "from", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        a(jSONObject, "url", str2);
        if (i == 0) {
            com.bytedance.android.live.core.monitor.f.a("ttlive_webview_offline_all", i, currentTimeMillis, jSONObject);
        } else {
            com.bytedance.android.live.core.monitor.f.b("ttlive_webview_offline_all", i, jSONObject);
        }
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException unused) {
        }
    }
}
