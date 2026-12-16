package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.t;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ac implements Runnable {
    private final t.AnonymousClass1 a;
    private final boolean b;

    private ac(t.AnonymousClass1 anonymousClass1, boolean z) {
        this.a = anonymousClass1;
        this.b = z;
    }

    public static Runnable a(t.AnonymousClass1 anonymousClass1, boolean z) {
        return new ac(anonymousClass1, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.AnonymousClass1.a(this.a, this.b);
    }
}
