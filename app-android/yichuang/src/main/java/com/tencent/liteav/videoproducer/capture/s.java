package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final CameraCaptureSingleton a;
    private final float b;

    private s(CameraCaptureSingleton cameraCaptureSingleton, float f) {
        this.a = cameraCaptureSingleton;
        this.b = f;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, float f) {
        return new s(cameraCaptureSingleton, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$setZoomLevel$8(this.a, this.b);
    }
}
