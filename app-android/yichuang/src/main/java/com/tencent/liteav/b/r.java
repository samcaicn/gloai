package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class r implements Runnable {
    private final a a;
    private final boolean b;

    private r(a aVar, boolean z) {
        this.a = aVar;
        this.b = z;
    }

    public static Runnable a(a aVar, boolean z) {
        return new r(aVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.c(this.a, this.b);
    }
}
