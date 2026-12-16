package com.tencent.liteav.videoproducer.capture;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class al implements Runnable {
    private final aj a;
    private final Bitmap b;
    private final int c;
    private final int d;
    private final int e;

    private al(aj ajVar, Bitmap bitmap, int i, int i2, int i3) {
        this.a = ajVar;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public static Runnable a(aj ajVar, Bitmap bitmap, int i, int i2, int i3) {
        return new al(ajVar, bitmap, i, i2, i3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj.a(this.a, this.b, this.c, this.d, this.e);
    }
}
