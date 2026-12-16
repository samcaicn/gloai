package com.tencent.liteav.videoproducer.producer;

import android.graphics.Point;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aq implements Runnable {
    private final f a;
    private final Point b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;

    private aq(f fVar, Point point, int i, int i2, int i3, int i4) {
        this.a = fVar;
        this.b = point;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static Runnable a(f fVar, Point point, int i, int i2, int i3, int i4) {
        return new aq(fVar, point, i, i2, i3, i4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
