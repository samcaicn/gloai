package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final BeautyProcessor a;
    private final boolean b;

    private g(BeautyProcessor beautyProcessor, boolean z) {
        this.a = beautyProcessor;
        this.b = z;
    }

    public static Runnable a(BeautyProcessor beautyProcessor, boolean z) {
        return new g(beautyProcessor, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeautyProcessor.lambda$setPerformanceMode$6(this.a, this.b);
    }
}
