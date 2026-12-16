package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.frame.PixelFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ad implements Runnable {
    private final f a;
    private final PixelFrame b;
    private final int c;
    private final int d;

    private ad(f fVar, PixelFrame pixelFrame, int i, int i2) {
        this.a = fVar;
        this.b = pixelFrame;
        this.c = i;
        this.d = i2;
    }

    public static Runnable a(f fVar, PixelFrame pixelFrame, int i, int i2) {
        return new ad(fVar, pixelFrame, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c, this.d);
    }
}
