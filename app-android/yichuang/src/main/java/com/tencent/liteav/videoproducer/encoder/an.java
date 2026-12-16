package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class an implements Runnable {
    private final ai a;
    private final int b;

    private an(ai aiVar, int i) {
        this.a = aiVar;
        this.b = i;
    }

    public static Runnable a(ai aiVar, int i) {
        return new an(aiVar, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
