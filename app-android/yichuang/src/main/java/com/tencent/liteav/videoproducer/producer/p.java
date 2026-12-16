package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class p implements Runnable {
    private final f a;
    private final VideoProducerDef.GSensorMode b;

    private p(f fVar, VideoProducerDef.GSensorMode gSensorMode) {
        this.a = fVar;
        this.b = gSensorMode;
    }

    public static Runnable a(f fVar, VideoProducerDef.GSensorMode gSensorMode) {
        return new p(fVar, gSensorMode);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
