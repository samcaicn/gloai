package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class o implements Runnable {
    private final CameraCaptureSingleton a;
    private final boolean b;

    private o(CameraCaptureSingleton cameraCaptureSingleton, boolean z) {
        this.a = cameraCaptureSingleton;
        this.b = z;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, boolean z) {
        return new o(cameraCaptureSingleton, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$turnOnTorch$4(this.a, this.b);
    }
}
