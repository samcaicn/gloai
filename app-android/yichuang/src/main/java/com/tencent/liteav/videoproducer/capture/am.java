package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class am implements Runnable {
    private final aj a;
    private final CaptureSourceInterface.CaptureParams b;
    private final CaptureSourceInterface.CaptureSourceListener c;
    private final Object d;

    private am(aj ajVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        this.a = ajVar;
        this.b = captureParams;
        this.c = captureSourceListener;
        this.d = obj;
    }

    public static Runnable a(aj ajVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        return new am(ajVar, captureParams, captureSourceListener, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj.a(this.a, this.b, this.c, this.d);
    }
}
