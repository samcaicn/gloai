package com.tencent.liteav.videoproducer.producer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ac implements Runnable {
    private final f a;
    private final ServerVideoProducerConfig b;

    private ac(f fVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        this.a = fVar;
        this.b = serverVideoProducerConfig;
    }

    public static Runnable a(f fVar, ServerVideoProducerConfig serverVideoProducerConfig) {
        return new ac(fVar, serverVideoProducerConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a(this.a, this.b);
    }
}
