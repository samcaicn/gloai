package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ad implements Runnable {
    private final x a;

    private ad(x xVar) {
        this.a = xVar;
    }

    public static Runnable a(x xVar) {
        return new ad(xVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        if (xVar.f.fullIFrame) {
            xVar.f();
        }
    }
}
