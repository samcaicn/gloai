package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videoproducer.preprocessor.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class p implements Runnable {
    private final h a;
    private final GLConstants.GLScaleType b;
    private final boolean c;

    private p(h hVar, GLConstants.GLScaleType gLScaleType, boolean z) {
        this.a = hVar;
        this.b = gLScaleType;
        this.c = z;
    }

    public static Runnable a(h hVar, GLConstants.GLScaleType gLScaleType, boolean z) {
        return new p(hVar, gLScaleType, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        GLConstants.GLScaleType gLScaleType = this.b;
        boolean z = this.c;
        com.tencent.liteav.beauty.b.h hVar2 = (com.tencent.liteav.beauty.b.h) hVar.b(h.b.d);
        if (hVar2 != null) {
            hVar2.a = gLScaleType;
            hVar2.b = z;
        }
    }
}
