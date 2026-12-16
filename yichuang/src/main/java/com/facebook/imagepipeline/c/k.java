package com.facebook.imagepipeline.c;

import com.bytedance.applog.throttle.CongestionController;

/* compiled from: DefaultEncodedMemoryCacheParamsSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k implements com.facebook.common.internal.k<q> {
    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public q get() {
        int b = b();
        return new q(b, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, b, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, b / 8);
    }

    private int b() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return 1048576;
        }
        return min < 33554432 ? 2097152 : 4194304;
    }
}
