package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class n implements Runnable {
    private final f a;
    private final String b;

    private n(f fVar, String str) {
        this.a = fVar;
        this.b = str;
    }

    public static Runnable a(f fVar, String str) {
        return new n(fVar, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
