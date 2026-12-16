package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ad implements Runnable {
    private final VideoPreprocessor a;
    private final String b;
    private final boolean c;

    private ad(VideoPreprocessor videoPreprocessor, String str, boolean z) {
        this.a = videoPreprocessor;
        this.b = str;
        this.c = z;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, String str, boolean z) {
        return new ad(videoPreprocessor, str, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.a(this.b, this.c);
    }
}
