package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class z implements Runnable {
    private final f a;
    private final Rotation b;

    private z(f fVar, Rotation rotation) {
        this.a = fVar;
        this.b = rotation;
    }

    public static Runnable a(f fVar, Rotation rotation) {
        return new z(fVar, rotation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
