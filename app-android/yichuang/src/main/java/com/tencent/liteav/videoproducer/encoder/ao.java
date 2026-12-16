package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ao implements Runnable {
    private final ai a;
    private final int b;
    private final int c;

    private ao(ai aiVar, int i, int i2) {
        this.a = aiVar;
        this.b = i;
        this.c = i2;
    }

    public static Runnable a(ai aiVar, int i, int i2) {
        return new ao(aiVar, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b, this.c);
    }
}
