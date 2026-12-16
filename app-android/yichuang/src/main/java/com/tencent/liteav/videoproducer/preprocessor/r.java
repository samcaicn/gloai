package com.tencent.liteav.videoproducer.preprocessor;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class r implements Runnable {
    private final VideoPreprocessor a;
    private final float b;
    private final Bitmap c;
    private final float d;
    private final Bitmap e;
    private final float f;

    private r(VideoPreprocessor videoPreprocessor, float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        this.a = videoPreprocessor;
        this.b = f;
        this.c = bitmap;
        this.d = f2;
        this.e = bitmap2;
        this.f = f3;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        return new r(videoPreprocessor, f, bitmap, f2, bitmap2, f3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mPreprocessor.a(this.b, this.c, this.d, this.e, this.f);
    }
}
