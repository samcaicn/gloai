package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class l implements Runnable {
    private final f a;
    private final boolean b;

    private l(f fVar, boolean z) {
        this.a = fVar;
        this.b = z;
    }

    public static Runnable a(f fVar, boolean z) {
        return new l(fVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.d(this.a, this.b);
    }
}
