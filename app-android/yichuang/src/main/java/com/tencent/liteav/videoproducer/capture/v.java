package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class v implements Runnable {
    private final CaptureCloudConfig a;

    private v(CaptureCloudConfig captureCloudConfig) {
        this.a = captureCloudConfig;
    }

    public static Runnable a(CaptureCloudConfig captureCloudConfig) {
        return new v(captureCloudConfig);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.getInstance().setCaptureCloudConfig(this.a);
    }
}
