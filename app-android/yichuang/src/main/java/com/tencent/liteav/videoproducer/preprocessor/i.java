package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class i implements Runnable {
    private final h a;
    private final com.tencent.liteav.videobase.a.a b;

    private i(h hVar, com.tencent.liteav.videobase.a.a aVar) {
        this.a = hVar;
        this.b = aVar;
    }

    public static Runnable a(h hVar, com.tencent.liteav.videobase.a.a aVar) {
        return new i(hVar, aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        hVar.f = this.b;
        hVar.b();
    }
}
