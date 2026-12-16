package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class q implements Runnable {
    private final p a;

    private q(p pVar) {
        this.a = pVar;
    }

    public static Runnable a(p pVar) {
        return new q(pVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a);
    }
}
