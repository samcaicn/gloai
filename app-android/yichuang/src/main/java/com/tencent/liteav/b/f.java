package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final a a;

    private f(a aVar) {
        this.a = aVar;
    }

    public static Runnable a(a aVar) {
        return new f(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.c(this.a);
    }
}
