package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ar implements Runnable {
    private final ai a;

    private ar(ai aiVar) {
        this.a = aiVar;
    }

    public static Runnable a(ai aiVar) {
        return new ar(aiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g();
    }
}
