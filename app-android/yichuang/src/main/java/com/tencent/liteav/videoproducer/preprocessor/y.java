package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final VideoPreprocessor a;
    private final com.tencent.liteav.videobase.a.a b;

    private y(VideoPreprocessor videoPreprocessor, com.tencent.liteav.videobase.a.a aVar) {
        this.a = videoPreprocessor;
        this.b = aVar;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, com.tencent.liteav.videobase.a.a aVar) {
        return new y(videoPreprocessor, aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.a(this.b);
    }
}
