package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aj implements Runnable {
    private final f a;
    private final boolean b;

    private aj(f fVar, boolean z) {
        this.a = fVar;
        this.b = z;
    }

    public static Runnable a(f fVar, boolean z) {
        return new aj(fVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        boolean z = this.b;
        fVar.s.d = r1 ? GLConstants.Orientation.PORTRAIT : GLConstants.Orientation.LANDSCAPE;
    }
}
