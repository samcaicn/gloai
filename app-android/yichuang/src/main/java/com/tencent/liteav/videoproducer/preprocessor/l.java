package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videoproducer.preprocessor.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class l implements Runnable {
    private final h a;
    private final float b;

    private l(h hVar, float f) {
        this.a = hVar;
        this.b = f;
    }

    public static Runnable a(h hVar, float f) {
        return new l(hVar, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        float f = this.b;
        if (f < 0.0f) {
            hVar.c(h.b.b);
            return;
        }
        com.tencent.liteav.beauty.b.f fVar = (com.tencent.liteav.beauty.b.f) hVar.a(h.b.b);
        if (fVar != null) {
            fVar.a.a(f, 0.0f);
            fVar.b.a(0.0f, f);
        }
    }
}
