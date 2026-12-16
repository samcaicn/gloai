package com.tencent.liteav.b;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final a a;
    private final GLConstants.GLScaleType b;

    private s(a aVar, GLConstants.GLScaleType gLScaleType) {
        this.a = aVar;
        this.b = gLScaleType;
    }

    public static Runnable a(a aVar, GLConstants.GLScaleType gLScaleType) {
        return new s(aVar, gLScaleType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
