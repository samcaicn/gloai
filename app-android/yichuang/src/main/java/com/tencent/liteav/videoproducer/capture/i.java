package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class i implements Runnable {
    private final CameraCaptureSingleton a;

    private i(CameraCaptureSingleton cameraCaptureSingleton) {
        this.a = cameraCaptureSingleton;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton) {
        return new i(cameraCaptureSingleton);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.pauseInternal();
    }
}
