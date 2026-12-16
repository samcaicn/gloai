package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ar implements Runnable {
    private final f a;
    private final float b;

    private ar(f fVar, float f) {
        this.a = fVar;
        this.b = f;
    }

    public static Runnable a(f fVar, float f) {
        return new ar(fVar, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
