package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ab implements Runnable {
    private final j a;
    private final VideoDecoderDef.ConsumerScene b;

    private ab(j jVar, VideoDecoderDef.ConsumerScene consumerScene) {
        this.a = jVar;
        this.b = consumerScene;
    }

    public static Runnable a(j jVar, VideoDecoderDef.ConsumerScene consumerScene) {
        return new ab(jVar, consumerScene);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        VideoDecoderDef.ConsumerScene consumerScene = this.b;
        jVar.t = consumerScene;
        VideoDecodeController videoDecodeController = jVar.f;
        if (videoDecodeController != null) {
            videoDecodeController.a(consumerScene);
        }
    }
}
