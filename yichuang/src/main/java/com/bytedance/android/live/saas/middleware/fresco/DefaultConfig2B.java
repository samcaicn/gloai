package com.bytedance.android.live.saas.middleware.fresco;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.imagepipeline.c.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: DefaultConfig2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/fresco/DefaultConfig2B;", "", "()V", "MAX_CACHE_ENTRIES", "", "MAX_CACHE_ENTRY_SIZE", "MAX_EVICTION_QUEUE_ENTRIES", "MAX_EVICTION_QUEUE_SIZE", "getMaxCache", "applicationContext", "Landroid/app/Application;", "getMemoryCache", "Lcom/facebook/imagepipeline/cache/MemoryCacheParams;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultConfig2B {
    public static final DefaultConfig2B INSTANCE = new DefaultConfig2B();
    private static final int MAX_CACHE_ENTRIES = 256;
    private static final int MAX_CACHE_ENTRY_SIZE = Integer.MAX_VALUE;
    private static final int MAX_EVICTION_QUEUE_ENTRIES = Integer.MAX_VALUE;
    private static final int MAX_EVICTION_QUEUE_SIZE = Integer.MAX_VALUE;

    private DefaultConfig2B() {
    }

    public final int getMaxCache(Application applicationContext) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(applicationContext, Application.class, "com.byted.broadcast.lite");
        l.d(application, "applicationContext");
        Object systemService = application.getSystemService("activity");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.app.ActivityManager");
        }
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(systemService, ActivityManager.class, "com.byted.broadcast.lite");
        if (activityManager == null) {
            l.a();
        }
        int coerceAtMost = RangesKt.coerceAtMost(activityManager.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        if (coerceAtMost < 33554432) {
            return 4194304;
        }
        if (coerceAtMost < 67108864) {
            return 6291456;
        }
        if (Build.VERSION.SDK_INT < 11) {
            return 8388608;
        }
        return coerceAtMost / 8;
    }

    public final q getMemoryCache(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        l.d(application2, "applicationContext");
        return new q(getMaxCache(application2), MAX_CACHE_ENTRIES, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
