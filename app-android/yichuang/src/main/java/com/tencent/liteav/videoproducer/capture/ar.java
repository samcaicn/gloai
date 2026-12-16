package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.aj;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ar implements Runnable {
    private final aj.AnonymousClass1 a;

    private ar(aj.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public static Runnable a(aj.AnonymousClass1 anonymousClass1) {
        return new ar(anonymousClass1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj.this.n.a();
    }
}
