package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class p implements Runnable {
    private final a a;
    private final float b;

    private p(a aVar, float f) {
        this.a = aVar;
        this.b = f;
    }

    public static Runnable a(a aVar, float f) {
        return new p(aVar, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
