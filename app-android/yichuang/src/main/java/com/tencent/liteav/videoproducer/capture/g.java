package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final CameraCaptureSingleton a;
    private final CaptureSourceInterface.CaptureSourceListener b;
    private final CameraCaptureParams c;

    private g(CameraCaptureSingleton cameraCaptureSingleton, CaptureSourceInterface.CaptureSourceListener captureSourceListener, CameraCaptureParams cameraCaptureParams) {
        this.a = cameraCaptureSingleton;
        this.b = captureSourceListener;
        this.c = cameraCaptureParams;
    }

    public static Runnable a(CameraCaptureSingleton cameraCaptureSingleton, CaptureSourceInterface.CaptureSourceListener captureSourceListener, CameraCaptureParams cameraCaptureParams) {
        return new g(cameraCaptureSingleton, captureSourceListener, cameraCaptureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.lambda$start$13(this.a, this.b, this.c);
    }
}
