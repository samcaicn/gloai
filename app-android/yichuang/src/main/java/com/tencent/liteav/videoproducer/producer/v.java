package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class v implements Runnable {
    private final f a;
    private final VideoProducerDef.StreamType b;
    private final int c;
    private final int d;

    private v(f fVar, VideoProducerDef.StreamType streamType, int i, int i2) {
        this.a = fVar;
        this.b = streamType;
        this.c = i;
        this.d = i2;
    }

    public static Runnable a(f fVar, VideoProducerDef.StreamType streamType, int i, int i2) {
        return new v(fVar, streamType, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c, this.d);
    }
}
