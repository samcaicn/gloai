package com.bytedance.android.livesdk.feed.l_;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: LiveFeedMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends com.bytedance.android.live.core.monitor.a {
    private long a = 0;
    private long b = 0;

    public void a() {
        this.a = SystemClock.uptimeMillis();
    }

    public long b() {
        long uptimeMillis = this.a > 0 ? SystemClock.uptimeMillis() - this.a : 0L;
        this.a = 0L;
        return uptimeMillis;
    }

    public void a(String str) {
        a(b(), str);
    }

    public static void a(long j, String str) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "request_type", str);
        glide.a("ttlive_request_feed_api_all", 0, j, jSONObject);
    }

    public void a(String str, Throwable th) {
        b();
        a(-1L, str, th);
    }

    public static void a(long j, String str, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        int b = ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class) ? ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b() : 0;
        String message = th != null ? th.getMessage() : "";
        a(jSONObject, "error_code", b);
        a(jSONObject, "error_msg", message);
        a(jSONObject, "request_type", str);
        glide.b("ttlive_request_feed_api_all", 1, jSONObject);
        glide.a("ttlive_request_feed_api_error", 1, jSONObject);
    }

    public void c() {
        this.b = SystemClock.uptimeMillis();
    }

    public long d() {
        long uptimeMillis = this.b > 0 ? SystemClock.uptimeMillis() - this.b : 0L;
        this.b = 0L;
        return uptimeMillis;
    }

    public void b(String str) {
        b(d(), str);
    }

    public static void b(long j, String str) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, IHostAction.BUNDLE_URL, str);
        glide.a("ttlive_feed_image_load_all", 0, j, jSONObject);
    }

    public void a(Throwable th, String str) {
        d();
        a(-1L, th, str);
    }

    public static void a(long j, Throwable th, String str) {
        JSONObject jSONObject = new JSONObject();
        int b = ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class) ? ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b() : 0;
        String message = th != null ? th.getMessage() : "";
        a(jSONObject, "error_code", b);
        a(jSONObject, "error_msg", message);
        a(jSONObject, IHostAction.BUNDLE_URL, str);
        glide.b("ttlive_feed_image_load_all", 1, jSONObject);
        glide.a("ttlive_feed_image_load_error", 1, jSONObject);
    }

    public static void a(float f) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "feed_fps", f);
        glide.b("ttlive_feed_list_fps_all", 0, jSONObject);
    }
}
