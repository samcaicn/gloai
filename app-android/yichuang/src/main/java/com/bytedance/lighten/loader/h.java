package com.bytedance.lighten.loader;

import com.bytedance.applog.throttle.CongestionController;

/* compiled from: EncodedMemoryCacheParamsSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements com.facebook.common.internal.k<com.facebook.imagepipeline.c.q> {
    private int a;

    public h(int i) {
        this.a = i;
    }

    public h() {
    }

    @Override // com.facebook.common.internal.k
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.c.q get() {
        int b = b();
        return new com.facebook.imagepipeline.c.q(b, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, b, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, b / 8);
    }

    private int b() {
        int i = this.a;
        if (i > 0) {
            return i;
        }
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (min < 16777216) {
            return 1048576;
        }
        return min < 33554432 ? 2097152 : 4194304;
    }
}
