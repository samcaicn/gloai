package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videoproducer.encoder.VideoEncodeParams;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final f a;
    private final VideoProducerDef.StreamType b;
    private final GLConstants.Orientation c;
    private final VideoEncodeParams d;

    private s(f fVar, VideoProducerDef.StreamType streamType, GLConstants.Orientation orientation, VideoEncodeParams videoEncodeParams) {
        this.a = fVar;
        this.b = streamType;
        this.c = orientation;
        this.d = videoEncodeParams;
    }

    public static Runnable a(f fVar, VideoProducerDef.StreamType streamType, GLConstants.Orientation orientation, VideoEncodeParams videoEncodeParams) {
        return new s(fVar, streamType, orientation, videoEncodeParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b, this.c, this.d);
    }
}
