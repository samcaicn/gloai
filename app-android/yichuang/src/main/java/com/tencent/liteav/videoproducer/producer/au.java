package com.tencent.liteav.videoproducer.producer;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class au implements Runnable {
    private final f a;
    private final Bitmap b;
    private final int c;

    private au(f fVar, Bitmap bitmap, int i) {
        this.a = fVar;
        this.b = bitmap;
        this.c = i;
    }

    public static Runnable a(f fVar, Bitmap bitmap, int i) {
        return new au(fVar, bitmap, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c);
    }
}
