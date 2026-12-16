package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final BeautyProcessor a;
    private final float b;

    private b(BeautyProcessor beautyProcessor, float f) {
        this.a = beautyProcessor;
        this.b = f;
    }

    public static Runnable a(BeautyProcessor beautyProcessor, float f) {
        return new b(beautyProcessor, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeautyProcessor.lambda$setBeautyLevel$1(this.a, this.b);
    }
}
