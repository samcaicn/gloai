package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bh implements Runnable {
    private final bg a;

    private bh(bg bgVar) {
        this.a = bgVar;
    }

    public static Runnable a(bg bgVar) {
        return new bh(bgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(false);
    }
}
