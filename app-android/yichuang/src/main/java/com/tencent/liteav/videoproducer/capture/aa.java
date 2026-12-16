package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aa implements Runnable {
    private final t a;
    private final CaptureSourceInterface.CaptureParams b;

    private aa(t tVar, CaptureSourceInterface.CaptureParams captureParams) {
        this.a = tVar;
        this.b = captureParams;
    }

    public static Runnable a(t tVar, CaptureSourceInterface.CaptureParams captureParams) {
        return new aa(tVar, captureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.a(this.a, this.b);
    }
}
