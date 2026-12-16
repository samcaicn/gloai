package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final CameraCaptureSingleton a;

    private j(CameraCaptureSingleton cameraCaptureSingleton) {
        this.a = cameraCaptureSingleton;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton) {
        return new j(cameraCaptureSingleton);
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.resumeInternal(this.a.mCurrentCaptureParams);
    }
}
