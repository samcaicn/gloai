package com.tencent.liteav.videoproducer.capture;

import android.graphics.SurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final CameraCaptureSingleton a;
    private final SurfaceTexture b;

    private f(CameraCaptureSingleton cameraCaptureSingleton, SurfaceTexture surfaceTexture) {
        this.a = cameraCaptureSingleton;
        this.b = surfaceTexture;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, SurfaceTexture surfaceTexture) {
        return new f(cameraCaptureSingleton, surfaceTexture);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$onFrameAvailable$12(this.a, this.b);
    }
}
