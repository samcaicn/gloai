package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class am implements Runnable {
    private final ai a;
    private final int b;

    private am(ai aiVar, int i) {
        this.a = aiVar;
        this.b = i;
    }

    public static Runnable a(ai aiVar, int i) {
        return new am(aiVar, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.b(this.a, this.b);
    }
}
