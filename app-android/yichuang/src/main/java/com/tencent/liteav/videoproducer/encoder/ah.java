package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ah implements Runnable {
    private final x a;

    private ah(x xVar) {
        this.a = xVar;
    }

    public static Runnable a(x xVar) {
        return new ah(xVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        xVar.e();
        xVar.c.removeCallbacks(xVar.n);
        xVar.a(xVar.d);
        xVar.d = null;
    }
}
