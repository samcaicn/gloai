package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class av implements Runnable {
    private final at a;

    private av(at atVar) {
        this.a = atVar;
    }

    public static Runnable a(at atVar) {
        return new av(atVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
    }
}
