package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class v implements Runnable {
    private final VideoPreprocessor a;
    private final int b;

    private v(VideoPreprocessor videoPreprocessor, int i) {
        this.a = videoPreprocessor;
        this.b = i;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, int i) {
        return new v(videoPreprocessor, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.c.setHomeOrientation(this.b);
    }
}
