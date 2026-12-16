package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bb implements Runnable {
    private final ai a;

    private bb(ai aiVar) {
        this.a = aiVar;
    }

    public static Runnable a(ai aiVar) {
        return new bb(aiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.d(this.a);
    }
}
