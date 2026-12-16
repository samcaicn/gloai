package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class t implements Runnable {
    private final f a;
    private final int b;
    private final VideoProducerDef.StreamType c;

    private t(f fVar, int i, VideoProducerDef.StreamType streamType) {
        this.a = fVar;
        this.b = i;
        this.c = streamType;
    }

    public static Runnable a(f fVar, int i, VideoProducerDef.StreamType streamType) {
        return new t(fVar, i, streamType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b(this.a, this.b, this.c);
    }
}
