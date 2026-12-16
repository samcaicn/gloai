package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ac implements Runnable {
    private final VideoPreprocessor a;
    private final int b;
    private final ah c;

    private ac(VideoPreprocessor videoPreprocessor, int i, ah ahVar) {
        this.a = videoPreprocessor;
        this.b = i;
        this.c = ahVar;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, int i, ah ahVar) {
        return new ac(videoPreprocessor, i, ahVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoPreprocessor.lambda$unregisterVideoProcessedListener$4(this.a, this.b, this.c);
    }
}
