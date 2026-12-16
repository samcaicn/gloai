package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.t;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ae implements Runnable {
    private final t.AnonymousClass1 a;

    private ae(t.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public static Runnable a(t.AnonymousClass1 anonymousClass1) {
        return new ae(anonymousClass1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.AnonymousClass1.a(this.a);
    }
}
