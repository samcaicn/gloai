package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ab implements Runnable {
    private final VideoPreprocessor a;
    private final int b;
    private final com.tencent.liteav.videobase.videobase.a c;
    private final GLConstants.PixelBufferType d;
    private final GLConstants.PixelFormatType e;
    private final boolean f;
    private final ah g;

    private ab(VideoPreprocessor videoPreprocessor, int i, com.tencent.liteav.videobase.videobase.a aVar, GLConstants.PixelBufferType pixelBufferType, GLConstants.PixelFormatType pixelFormatType, boolean z, ah ahVar) {
        this.a = videoPreprocessor;
        this.b = i;
        this.c = aVar;
        this.d = pixelBufferType;
        this.e = pixelFormatType;
        this.f = z;
        this.g = ahVar;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, int i, com.tencent.liteav.videobase.videobase.a aVar, GLConstants.PixelBufferType pixelBufferType, GLConstants.PixelFormatType pixelFormatType, boolean z, ah ahVar) {
        return new ab(videoPreprocessor, i, aVar, pixelBufferType, pixelFormatType, z, ahVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoPreprocessor.lambda$registerVideoProcessedListener$3(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
