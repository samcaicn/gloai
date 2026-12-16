package com.tencent.liteav.videoproducer.preprocessor;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ag implements Runnable {
    private final VideoPreprocessor a;
    private final Bitmap b;

    private ag(VideoPreprocessor videoPreprocessor, Bitmap bitmap) {
        this.a = videoPreprocessor;
        this.b = bitmap;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, Bitmap bitmap) {
        return new ag(videoPreprocessor, bitmap);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.mPreprocessor.a(1.0f, this.b, this.a.mLookupMixLevel, null, 0.0f);
    }
}
