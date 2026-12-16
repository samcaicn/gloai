package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bm implements Runnable {
    private final bg a;

    private bm(bg bgVar) {
        this.a = bgVar;
    }

    public static Runnable a(bg bgVar) {
        return new bm(bgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg.d(this.a);
    }
}
