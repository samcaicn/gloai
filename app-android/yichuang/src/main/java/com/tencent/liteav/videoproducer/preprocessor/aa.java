package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videobase.frame.PixelFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aa implements Runnable {
    private final VideoPreprocessor a;
    private final PixelFrame b;
    private final long c;

    private aa(VideoPreprocessor videoPreprocessor, PixelFrame pixelFrame, long j) {
        this.a = videoPreprocessor;
        this.b = pixelFrame;
        this.c = j;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, PixelFrame pixelFrame, long j) {
        return new aa(videoPreprocessor, pixelFrame, j);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoPreprocessor.lambda$processFrame$2(this.a, this.b, this.c);
    }
}
