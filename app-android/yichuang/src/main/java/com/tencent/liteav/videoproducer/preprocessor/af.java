package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class af implements Runnable {
    private final VideoPreprocessor a;
    private final float b;

    private af(VideoPreprocessor videoPreprocessor, float f) {
        this.a = videoPreprocessor;
        this.b = f;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, float f) {
        return new af(videoPreprocessor, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.a(this.b);
    }
}
