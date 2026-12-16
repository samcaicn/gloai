package com.bytedance.android.annie.service.prefetch;

import com.bytedance.android.annie.AnnieEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnniePrefetch.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/AnniePrefetch;", "", "()V", "TAG", "", "once", "Ljava/util/concurrent/atomic/AtomicBoolean;", "init", "", "config", "Lcom/bytedance/android/annie/service/prefetch/PrefetchConfig;", "initOnce", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnniePrefetch {

    /* renamed from: a, reason: collision with root package name */
    public static final AnniePrefetch f1735a = new AnniePrefetch();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f1736b = new AtomicBoolean(false);

    private AnniePrefetch() {
    }

    public static /* synthetic */ void a(AnniePrefetch anniePrefetch, PrefetchConfig prefetchConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            prefetchConfig = new PrefetchConfig();
        }
        anniePrefetch.a(prefetchConfig);
    }

    public final void a(PrefetchConfig prefetchConfig) {
        l.d(prefetchConfig, "config");
        ((IPrefetchService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IPrefetchService.class), IPrefetchService.class, "com.byted.broadcast.lite")).a(prefetchConfig);
    }
}
