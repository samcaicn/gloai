package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class w implements Runnable {
    private final f a;
    private final VideoProducerDef.StreamType b;

    private w(f fVar, VideoProducerDef.StreamType streamType) {
        this.a = fVar;
        this.b = streamType;
    }

    public static Runnable a(f fVar, VideoProducerDef.StreamType streamType) {
        return new w(fVar, streamType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
