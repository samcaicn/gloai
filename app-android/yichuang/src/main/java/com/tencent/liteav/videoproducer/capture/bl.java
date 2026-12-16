package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bl implements Runnable {
    private final bg a;

    private bl(bg bgVar) {
        this.a = bgVar;
    }

    public static Runnable a(bg bgVar) {
        return new bl(bgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg.c(this.a);
    }
}
