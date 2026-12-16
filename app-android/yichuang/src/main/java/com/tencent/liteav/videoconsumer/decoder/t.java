package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class t implements Runnable {
    private final s a;
    private final VideoDecoderDef.ConsumerScene b;

    private t(s sVar, VideoDecoderDef.ConsumerScene consumerScene) {
        this.a = sVar;
        this.b = consumerScene;
    }

    public static Runnable a(s sVar, VideoDecoderDef.ConsumerScene consumerScene) {
        return new t(sVar, consumerScene);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.q = this.b;
    }
}
