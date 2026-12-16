package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final a a;

    private j(a aVar) {
        this.a = aVar;
    }

    public static Runnable a(a aVar) {
        return new j(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a);
    }
}
