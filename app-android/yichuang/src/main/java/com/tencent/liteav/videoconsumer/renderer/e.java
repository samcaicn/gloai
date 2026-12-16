package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final a a;
    private final int b;
    private final int c;

    private e(a aVar, int i, int i2) {
        this.a = aVar;
        this.b = i;
        this.c = i2;
    }

    public static Runnable a(a aVar, int i, int i2) {
        return new e(aVar, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        int i = this.b;
        int i2 = this.c;
        com.tencent.liteav.base.util.n nVar = aVar.d;
        nVar.a = i;
        nVar.b = i2;
        aVar.a(aVar.b, i, i2, false, false);
    }
}
