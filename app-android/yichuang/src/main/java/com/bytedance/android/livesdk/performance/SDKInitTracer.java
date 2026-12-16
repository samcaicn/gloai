package com.bytedance.android.livesdk.performance;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: SDKInitTracer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0018\u001a\u00020\u0019R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/performance/SDKInitTracer;", "", "()V", "endTime", "", "getEndTime", "()J", "setEndTime", "(J)V", "initComponentsTime", "getInitComponentsTime", "setInitComponentsTime", "initHostServiceTime", "getInitHostServiceTime", "setInitHostServiceTime", "initSdkLauncherEndTime", "getInitSdkLauncherEndTime", "setInitSdkLauncherEndTime", "initSdkLauncherTime", "getInitSdkLauncherTime", "setInitSdkLauncherTime", "startTime", "getStartTime", "setStartTime", "reportInitDuration", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.performance.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SDKInitTracer {
    public static final SDKInitTracer a = new SDKInitTracer();
    private static long b;
    private static long c;
    private static long d;
    private static long e;
    private static long f;
    private static long g;

    private SDKInitTracer() {
    }

    public final long a() {
        return b;
    }

    public final void a(long j) {
        b = j;
    }

    public final long b() {
        return c;
    }

    public final void b(long j) {
        c = j;
    }

    public final long c() {
        return d;
    }

    public final void c(long j) {
        d = j;
    }

    public final long d() {
        return e;
    }

    public final void d(long j) {
        e = j;
    }

    public final long e() {
        return f;
    }

    public final void e(long j) {
        f = j;
    }

    public final long f() {
        return g;
    }

    public final void f(long j) {
        g = j;
    }

    public final void g() {
        new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(a.a, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 20000L);
    }

    /* compiled from: SDKInitTracer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.performance.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        public static final a a = new a();

        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Api.KEY_DURATION, String.valueOf(SDKInitTracer.a.f() - SDKInitTracer.a.a()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("prepare_duration", String.valueOf(SDKInitTracer.a.b() - SDKInitTracer.a.a()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("init_host_service_duration", String.valueOf(SDKInitTracer.a.c() - SDKInitTracer.a.b()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("init_components_duration", String.valueOf(SDKInitTracer.a.d() - SDKInitTracer.a.c()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("init_sdk_launcher_duration", String.valueOf(SDKInitTracer.a.e() - SDKInitTracer.a.d()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("other_duration", String.valueOf(SDKInitTracer.a.f() - SDKInitTracer.a.e()));
            Log.i("SDKInitTracer", hashMap.toString());
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_init_duration", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new Object[0]);
        }
    }
}
