package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class u implements Runnable {
    private final VideoPreprocessor a;
    private final float b;

    private u(VideoPreprocessor videoPreprocessor, float f) {
        this.a = videoPreprocessor;
        this.b = f;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, float f) {
        return new u(videoPreprocessor, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoPreprocessor.lambda$setGaussianBlurLevel$12(this.a, this.b);
    }
}
