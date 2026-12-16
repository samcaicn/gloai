package com.bytedance.android.latch.internal;

import android.os.SystemClock;
import com.bytedance.android.latch.LatchOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LatchMonitorWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ*\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0013J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;", "", "pageUrl", "", "monitor", "Lcom/bytedance/android/latch/LatchOptions$Monitor;", "logger", "Lcom/bytedance/android/latch/LatchOptions$Logger;", "(Ljava/lang/String;Lcom/bytedance/android/latch/LatchOptions$Monitor;Lcom/bytedance/android/latch/LatchOptions$Logger;)V", "initialTs", "", "allFinished", "", "initJsFinished", "jsError", "occasion", "", "message", "extra", "", "monitorDuration", "prefetchJsReturned", "readyToRunScript", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchMonitorWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final long f2062a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2063b;

    /* renamed from: c, reason: collision with root package name */
    private final LatchOptions.c f2064c;
    private final LatchOptions.b d;

    public LatchMonitorWrapper(String str, LatchOptions.c cVar, LatchOptions.b bVar) {
        LatchOptions.c cVar2 = (LatchOptions.c) ZeusTransformUtils.wrapperContextForParams(cVar, LatchOptions.c.class, "com.byted.broadcast.lite");
        LatchOptions.b bVar2 = (LatchOptions.b) ZeusTransformUtils.wrapperContextForParams(bVar, LatchOptions.b.class, "com.byted.broadcast.lite");
        l.d(str, "pageUrl");
        l.d(cVar2, "monitor");
        l.d(bVar2, "logger");
        this.f2063b = str;
        this.f2064c = cVar2;
        this.d = bVar2;
        this.f2062a = SystemClock.elapsedRealtime();
    }

    public final void a() {
        a(1);
    }

    public final void b() {
        a(2);
    }

    public final void c() {
        a(3);
    }

    public final void d() {
        a(5);
    }

    public final void a(int i, String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "message");
        l.d(map2, "extra");
        this.f2064c.a(this.f2063b, i, str, map2);
        LatchOptions.b.a.d(this.d, "Error occurred: " + str + ", occasion: " + i + ", pageUrl: " + this.f2063b + ", extra: " + map2, null, 2, null);
    }

    private final void a(int i) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f2062a;
        this.f2064c.a(this.f2063b, i, elapsedRealtime);
        LatchOptions.b.a.b(this.d, "Duration: " + elapsedRealtime + ", occasion: " + i, null, 2, null);
    }
}
