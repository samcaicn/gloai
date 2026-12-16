package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import com.tencent.liteav.videoproducer.capture.b.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final a.AnonymousClass4 a;
    private final CaptureRequest b;
    private final CameraCaptureSession c;

    private e(a.AnonymousClass4 anonymousClass4, CaptureRequest captureRequest, CameraCaptureSession cameraCaptureSession) {
        this.a = anonymousClass4;
        this.b = captureRequest;
        this.c = cameraCaptureSession;
    }

    public static Runnable a(a.AnonymousClass4 anonymousClass4, CaptureRequest captureRequest, CameraCaptureSession cameraCaptureSession) {
        return new e(anonymousClass4, captureRequest, cameraCaptureSession);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.AnonymousClass4.a(this.a, this.b, this.c);
    }
}
