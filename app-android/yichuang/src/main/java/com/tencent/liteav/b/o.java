package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class o implements Runnable {
    private final a a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    private o(a aVar, int i, int i2, int i3, int i4) {
        this.a = aVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static Runnable a(a aVar, int i, int i2, int i3, int i4) {
        return new o(aVar, i, i2, i3, i4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b, this.c, this.d, this.e);
    }
}
