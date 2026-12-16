package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ap implements Runnable {
    private final aj a;

    private ap(aj ajVar) {
        this.a = ajVar;
    }

    public static Runnable a(aj ajVar) {
        return new ap(ajVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj.a(this.a);
    }
}
