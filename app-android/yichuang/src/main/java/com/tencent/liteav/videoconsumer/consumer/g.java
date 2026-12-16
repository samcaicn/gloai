package com.tencent.liteav.videoconsumer.consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final a a;
    private final boolean b;

    private g(a aVar, boolean z) {
        this.a = aVar;
        this.b = z;
    }

    public static Runnable a(a aVar, boolean z) {
        return new g(aVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
