package com.tencent.liteav.videoproducer.preprocessor;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final VideoPreprocessor a;
    private final Bitmap b;
    private final float c;
    private final float d;
    private final float e;

    private s(VideoPreprocessor videoPreprocessor, Bitmap bitmap, float f, float f2, float f3) {
        this.a = videoPreprocessor;
        this.b = bitmap;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, Bitmap bitmap, float f, float f2, float f3) {
        return new s(videoPreprocessor, bitmap, f, f2, f3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.a(this.b, this.c, this.d, this.e);
    }
}
