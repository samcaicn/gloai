package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ax implements Runnable {
    private final ai a;
    private final ServerVideoProducerConfig b;

    private ax(ai aiVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        this.a = aiVar;
        this.b = serverVideoProducerConfig;
    }

    public static Runnable a(ai aiVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        return new ax(aiVar, serverVideoProducerConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.n = this.b;
    }
}
