package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class au implements Runnable {
    private final ai a;
    private final boolean b;
    private final int c;

    private au(ai aiVar, boolean z, int i) {
        this.a = aiVar;
        this.b = z;
        this.c = i;
    }

    public static Runnable a(ai aiVar, boolean z, int i) {
        return new au(aiVar, z, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b, this.c);
    }
}
