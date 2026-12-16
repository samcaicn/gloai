package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class az implements Runnable {
    private final ai a;

    private az(ai aiVar) {
        this.a = aiVar;
    }

    public static Runnable a(ai aiVar) {
        return new az(aiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.f(this.a);
    }
}
