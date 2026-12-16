package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class q implements Runnable {
    private final CameraCaptureSingleton a;
    private final int b;
    private final int c;

    private q(CameraCaptureSingleton cameraCaptureSingleton, int i, int i2) {
        this.a = cameraCaptureSingleton;
        this.b = i;
        this.c = i2;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, int i, int i2) {
        return new q(cameraCaptureSingleton, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$startAutoFocusAtPosition$6(this.a, this.b, this.c);
    }
}
