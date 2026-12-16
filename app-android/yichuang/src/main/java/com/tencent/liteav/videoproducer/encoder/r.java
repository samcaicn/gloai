package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class r implements Runnable {
    private final p a;
    private final String b;

    private r(p pVar, String str) {
        this.a = pVar;
        this.b = str;
    }

    public static Runnable a(p pVar, String str) {
        return new r(pVar, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b);
    }
}
