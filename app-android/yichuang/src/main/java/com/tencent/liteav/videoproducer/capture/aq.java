package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aq implements Runnable {
    private final aj a;
    private final CaptureSourceInterface.CaptureParams b;

    private aq(aj ajVar, CaptureSourceInterface.CaptureParams captureParams) {
        this.a = ajVar;
        this.b = captureParams;
    }

    public static Runnable a(aj ajVar, CaptureSourceInterface.CaptureParams captureParams) {
        return new aq(ajVar, captureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj.a(this.a, this.b);
    }
}
