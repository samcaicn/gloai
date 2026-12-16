package com.bytedance.lighten.loader;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.applog.throttle.CongestionController;

/* compiled from: BitmapMemoryCacheParamsSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> {
    private final ActivityManager a;
    private int b;

    public b(ActivityManager activityManager, int i) {
        this.a = activityManager;
        this.b = i;
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.c.q get() {
        return new com.facebook.imagepipeline.c.q(b(), 256, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
    }

    private int b() {
        int i = this.b;
        if (i > 0) {
            return i;
        }
        int min = Math.min(this.a.getMemoryClass() * 1048576, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
        if (min < 33554432) {
            return 4194304;
        }
        if (min < 67108864) {
            return 6291456;
        }
        if (Build.VERSION.SDK_INT < 11) {
            return 8388608;
        }
        return min / 4;
    }
}
