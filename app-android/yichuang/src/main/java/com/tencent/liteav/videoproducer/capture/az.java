package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class az implements Runnable {
    private final ScreenCapturer a;
    private final CaptureSourceInterface.CaptureParams b;

    private az(ScreenCapturer screenCapturer, CaptureSourceInterface.CaptureParams captureParams) {
        this.a = screenCapturer;
        this.b = captureParams;
    }

    public static Runnable a(ScreenCapturer screenCapturer, CaptureSourceInterface.CaptureParams captureParams) {
        return new az(screenCapturer, captureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScreenCapturer.a(this.a, this.b);
    }
}
