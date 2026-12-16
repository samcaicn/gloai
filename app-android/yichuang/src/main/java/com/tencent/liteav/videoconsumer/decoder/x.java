package com.tencent.liteav.videoconsumer.decoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class x implements Runnable {
    private final s a;

    private x(s sVar) {
        this.a = sVar;
    }

    public static Runnable a(s sVar) {
        return new x(sVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.c(this.a);
    }
}
