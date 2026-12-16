package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final CameraCaptureSingleton a;
    private final float b;

    private c(CameraCaptureSingleton cameraCaptureSingleton, float f) {
        this.a = cameraCaptureSingleton;
        this.b = f;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, float f) {
        return new c(cameraCaptureSingleton, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setZoomInternal(this.b);
    }
}
