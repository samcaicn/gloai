package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class a implements Runnable {
    private final BeautyProcessor a;
    private final int b;

    private a(BeautyProcessor beautyProcessor, int i) {
        this.a = beautyProcessor;
        this.b = i;
    }

    public static Runnable a(BeautyProcessor beautyProcessor, int i) {
        return new a(beautyProcessor, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.updateBeautyInternal(this.b, r0.mBeautyLevel, r0.mWhitenessLevel, r0.mRuddyLevel, this.a.mSharpnessLevel);
    }
}
