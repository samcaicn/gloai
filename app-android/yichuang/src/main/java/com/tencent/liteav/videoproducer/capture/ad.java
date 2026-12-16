package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videoproducer.capture.t;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ad implements Runnable {
    private final t.AnonymousClass1 a;
    private final PixelFrame b;

    private ad(t.AnonymousClass1 anonymousClass1, PixelFrame pixelFrame) {
        this.a = anonymousClass1;
        this.b = pixelFrame;
    }

    public static Runnable a(t.AnonymousClass1 anonymousClass1, PixelFrame pixelFrame) {
        return new ad(anonymousClass1, pixelFrame);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.AnonymousClass1.a(this.a, this.b);
    }
}
