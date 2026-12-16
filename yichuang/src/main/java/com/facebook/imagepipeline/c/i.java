package com.facebook.imagepipeline.c;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.applog.throttle.CongestionController;

/* compiled from: DefaultBitmapMemoryCacheParamsSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements com.facebook.common.internal.k<q> {
    private final ActivityManager a;

    public i(ActivityManager activityManager) {
        this.a = activityManager;
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public q get() {
        return new q(b(), 256, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
    }

    private int b() {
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
