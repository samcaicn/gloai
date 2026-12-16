package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class r implements Runnable {
    private final h a;
    private final GLConstants.GLScaleType b;

    private r(h hVar, GLConstants.GLScaleType gLScaleType) {
        this.a = hVar;
        this.b = gLScaleType;
    }

    public static Runnable a(h hVar, GLConstants.GLScaleType gLScaleType) {
        return new r(hVar, gLScaleType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
