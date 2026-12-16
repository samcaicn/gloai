package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class q implements Runnable {
    private final f a;
    private final VideoProducerDef.HomeOrientation b;

    private q(f fVar, VideoProducerDef.HomeOrientation homeOrientation) {
        this.a = fVar;
        this.b = homeOrientation;
    }

    public static Runnable a(f fVar, VideoProducerDef.HomeOrientation homeOrientation) {
        return new q(fVar, homeOrientation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
