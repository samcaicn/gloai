package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class x implements Runnable {
    private final f a;
    private final GLConstants.MirrorMode b;

    private x(f fVar, GLConstants.MirrorMode mirrorMode) {
        this.a = fVar;
        this.b = mirrorMode;
    }

    public static Runnable a(f fVar, GLConstants.MirrorMode mirrorMode) {
        return new x(fVar, mirrorMode);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
