package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ak implements Runnable {
    private final f a;
    private final boolean b;

    private ak(f fVar, boolean z) {
        this.a = fVar;
        this.b = z;
    }

    public static Runnable a(f fVar, boolean z) {
        return new ak(fVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b(this.a, this.b);
    }
}
