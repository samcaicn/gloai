package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class r implements Runnable {
    private final f a;

    private r(f fVar) {
        this.a = fVar;
    }

    public static Runnable a(f fVar) {
        return new r(fVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b(this.a);
    }
}
