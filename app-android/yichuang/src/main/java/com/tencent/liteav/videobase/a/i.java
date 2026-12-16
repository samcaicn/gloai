package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class i implements Runnable {
    private final h a;

    private i(h hVar) {
        this.a = hVar;
    }

    public static Runnable a(h hVar) {
        return new i(hVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.initFiltersAndInterceptors();
    }
}
