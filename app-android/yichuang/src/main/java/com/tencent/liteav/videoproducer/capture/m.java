package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class m implements Runnable {
    private final CameraCaptureSingleton a;
    private final CaptureCloudConfig b;

    private m(CameraCaptureSingleton cameraCaptureSingleton, CaptureCloudConfig captureCloudConfig) {
        this.a = cameraCaptureSingleton;
        this.b = captureCloudConfig;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, CaptureCloudConfig captureCloudConfig) {
        return new m(cameraCaptureSingleton, captureCloudConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$setCaptureCloudConfig$2(this.a, this.b);
    }
}
