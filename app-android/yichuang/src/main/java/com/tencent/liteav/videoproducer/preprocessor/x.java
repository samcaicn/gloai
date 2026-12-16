package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class x implements Runnable {
    private final h a;

    private x(h hVar) {
        this.a = hVar;
    }

    public static Runnable a(h hVar) {
        return new x(hVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
    }
}
