package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.frame.PixelFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ao implements Runnable {
    private final f a;
    private final int b;
    private final PixelFrame c;

    private ao(f fVar, int i, PixelFrame pixelFrame) {
        this.a = fVar;
        this.b = i;
        this.c = pixelFrame;
    }

    public static Runnable a(f fVar, int i, PixelFrame pixelFrame) {
        return new ao(fVar, i, pixelFrame);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c);
    }
}
