package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bc implements Runnable {
    private final ai a;
    private final VideoEncoderDef.EncodeStrategy b;

    private bc(ai aiVar, VideoEncoderDef.EncodeStrategy encodeStrategy) {
        this.a = aiVar;
        this.b = encodeStrategy;
    }

    public static Runnable a(ai aiVar, VideoEncoderDef.EncodeStrategy encodeStrategy) {
        return new bc(aiVar, encodeStrategy);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
