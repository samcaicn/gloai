package com.tencent.liteav.videoproducer.producer;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ag implements Runnable {
    private final f a;
    private final Bitmap b;
    private final float c;
    private final float d;
    private final float e;

    private ag(f fVar, Bitmap bitmap, float f, float f2, float f3) {
        this.a = fVar;
        this.b = bitmap;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public static Runnable a(f fVar, Bitmap bitmap, float f, float f2, float f3) {
        return new ag(fVar, bitmap, f, f2, f3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c.setWatermark(this.b, this.c, this.d, this.e);
    }
}
