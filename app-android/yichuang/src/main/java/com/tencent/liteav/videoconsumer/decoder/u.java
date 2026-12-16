package com.tencent.liteav.videoconsumer.decoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class u implements Runnable {
    private final s a;
    private final Object b;
    private final ax c;

    private u(s sVar, Object obj, ax axVar) {
        this.a = sVar;
        this.b = obj;
        this.c = axVar;
    }

    public static Runnable a(s sVar, Object obj, ax axVar) {
        return new u(sVar, obj, axVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.a(this.a, this.b, this.c);
    }
}
