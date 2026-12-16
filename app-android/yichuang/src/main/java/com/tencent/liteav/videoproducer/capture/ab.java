package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ab implements Runnable {
    private final t a;

    private ab(t tVar) {
        this.a = tVar;
    }

    public static Runnable a(t tVar) {
        return new ab(tVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.b(this.a);
    }
}
