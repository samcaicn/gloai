package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class an implements Runnable {
    private final f a;
    private final CaptureSourceInterface.SourceType b;
    private final VideoProducerDef.ProducerMode c;
    private final CaptureSourceInterface.CaptureParams d;

    private an(f fVar, CaptureSourceInterface.SourceType sourceType, VideoProducerDef.ProducerMode producerMode, CaptureSourceInterface.CaptureParams captureParams) {
        this.a = fVar;
        this.b = sourceType;
        this.c = producerMode;
        this.d = captureParams;
    }

    public static Runnable a(f fVar, CaptureSourceInterface.SourceType sourceType, VideoProducerDef.ProducerMode producerMode, CaptureSourceInterface.CaptureParams captureParams) {
        return new an(fVar, sourceType, producerMode, captureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b(this.a, this.b, this.c, this.d);
    }
}
