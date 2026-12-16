package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class u implements Runnable {
    private final h a;
    private final boolean b;

    private u(h hVar, boolean z) {
        this.a = hVar;
        this.b = z;
    }

    public static Runnable a(h hVar, boolean z) {
        return new u(hVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
