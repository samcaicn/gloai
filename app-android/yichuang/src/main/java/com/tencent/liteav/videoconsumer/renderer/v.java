package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class v implements Runnable {
    private final h a;

    private v(h hVar) {
        this.a = hVar;
    }

    public static Runnable a(h hVar) {
        return new v(hVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.c(this.a);
    }
}
