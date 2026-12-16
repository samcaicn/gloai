package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class w implements Runnable {
    private final int a;
    private final int b;

    private w(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static Runnable a(int i, int i2) {
        return new w(i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraCaptureSingleton.getInstance().startAutoFocusAtPosition(this.a, this.b);
    }
}
