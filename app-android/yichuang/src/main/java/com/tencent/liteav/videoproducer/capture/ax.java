package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ax implements Runnable {
    private final aw a;

    private ax(aw awVar) {
        this.a = awVar;
    }

    public static Runnable a(aw awVar) {
        return new ax(awVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d();
    }
}
