package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final t a;
    private final CaptureSourceInterface.CaptureParams b;
    private final CaptureSourceInterface.CaptureSourceListener c;
    private final Object d;

    private y(t tVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        this.a = tVar;
        this.b = captureParams;
        this.c = captureSourceListener;
        this.d = obj;
    }

    public static Runnable a(t tVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        return new y(tVar, captureParams, captureSourceListener, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.a(this.a, this.b, this.c, this.d);
    }
}
