package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.videoconsumer.consumer.ServerVideoConsumerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final s a;
    private final ServerVideoConsumerConfig b;

    private y(s sVar, ServerVideoConsumerConfig serverVideoConsumerConfig) {
        this.a = sVar;
        this.b = serverVideoConsumerConfig;
    }

    public static Runnable a(s sVar, ServerVideoConsumerConfig serverVideoConsumerConfig) {
        return new y(sVar, serverVideoConsumerConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.a(this.a, this.b);
    }
}
