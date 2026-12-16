package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ap implements Runnable {
    private final f a;
    private final Rotation b;
    private final int c;

    private ap(f fVar, Rotation rotation, int i) {
        this.a = fVar;
        this.b = rotation;
        this.c = i;
    }

    public static Runnable a(f fVar, Rotation rotation, int i) {
        return new ap(fVar, rotation, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c);
    }
}
