package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class am implements Runnable {
    private final f a;
    private final PixelFrame b;
    private final CaptureSourceInterface c;

    private am(f fVar, PixelFrame pixelFrame, CaptureSourceInterface captureSourceInterface) {
        this.a = fVar;
        this.b = pixelFrame;
        this.c = captureSourceInterface;
    }

    public static Runnable a(f fVar, PixelFrame pixelFrame, CaptureSourceInterface captureSourceInterface) {
        return new am(fVar, pixelFrame, captureSourceInterface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c);
    }
}
