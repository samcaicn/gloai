package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ay implements Runnable {
    private final ai a;
    private final VideoEncodeParams b;
    private final VideoEncoderDef.VideoEncoderDataListener c;

    private ay(ai aiVar, VideoEncodeParams videoEncodeParams, VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener) {
        this.a = aiVar;
        this.b = videoEncodeParams;
        this.c = videoEncoderDataListener;
    }

    public static Runnable a(ai aiVar, VideoEncodeParams videoEncodeParams, VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener) {
        return new ay(aiVar, videoEncodeParams, videoEncoderDataListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b, this.c);
    }
}
