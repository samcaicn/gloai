package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class l implements Runnable {
    private final CameraCaptureSingleton a;
    private final ServerVideoProducerConfig b;

    private l(CameraCaptureSingleton cameraCaptureSingleton, ServerVideoProducerConfig serverVideoProducerConfig) {
        this.a = cameraCaptureSingleton;
        this.b = serverVideoProducerConfig;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, ServerVideoProducerConfig serverVideoProducerConfig) {
        return new l(cameraCaptureSingleton, serverVideoProducerConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$setServerConfig$1(this.a, this.b);
    }
}
