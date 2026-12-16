package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final f a;
    private final GLConstants.GLScaleType b;

    private y(f fVar, GLConstants.GLScaleType gLScaleType) {
        this.a = fVar;
        this.b = gLScaleType;
    }

    public static Runnable a(f fVar, GLConstants.GLScaleType gLScaleType) {
        return new y(fVar, gLScaleType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
