package com.tencent.liteav.audio.earmonitor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final a a;
    private final int b;

    private f(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public static Runnable a(a aVar, int i) {
        return new f(aVar, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.b(this.a, this.b);
    }
}
