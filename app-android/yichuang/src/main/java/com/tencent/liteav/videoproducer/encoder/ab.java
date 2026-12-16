package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ab implements Runnable {
    private final x a;
    private final ServerVideoProducerConfig b;

    private ab(x xVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        this.a = xVar;
        this.b = serverVideoProducerConfig;
    }

    public static Runnable a(x xVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        return new ab(xVar, serverVideoProducerConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.i = this.b;
    }
}
