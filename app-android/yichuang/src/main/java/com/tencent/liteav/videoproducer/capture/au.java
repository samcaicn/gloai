package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class au implements Runnable {
    private final at a;
    private final CaptureSourceInterface.CaptureSourceListener b;
    private final Object c;
    private final CaptureSourceInterface.CaptureParams d;

    private au(at atVar, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj, CaptureSourceInterface.CaptureParams captureParams) {
        this.a = atVar;
        this.b = captureSourceListener;
        this.c = obj;
        this.d = captureParams;
    }

    public static Runnable a(at atVar, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj, CaptureSourceInterface.CaptureParams captureParams) {
        return new au(atVar, captureSourceListener, obj, captureParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        at.a(this.a, this.b, this.c, this.d);
    }
}
