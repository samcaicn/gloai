package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.videobase.DisplayTarget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class h implements Runnable {
    private final f a;
    private final DisplayTarget b;
    private final boolean c;

    private h(f fVar, DisplayTarget displayTarget, boolean z) {
        this.a = fVar;
        this.b = displayTarget;
        this.c = z;
    }

    public static Runnable a(f fVar, DisplayTarget displayTarget, boolean z) {
        return new h(fVar, displayTarget, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c);
    }
}
