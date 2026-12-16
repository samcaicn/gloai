package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final CameraCaptureSingleton a;
    private final af b;

    private e(CameraCaptureSingleton cameraCaptureSingleton, af afVar) {
        this.a = cameraCaptureSingleton;
        this.b = afVar;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, af afVar) {
        return new e(cameraCaptureSingleton, afVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$onCameraError$11(this.a, this.b);
    }
}
