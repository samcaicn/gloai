package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ba implements Runnable {
    private final ai a;

    private ba(ai aiVar) {
        this.a = aiVar;
    }

    public static Runnable a(ai aiVar) {
        return new ba(aiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f();
    }
}
