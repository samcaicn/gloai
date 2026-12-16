package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bf implements Runnable {
    private final ScreenCapturer a;
    private final boolean b;

    private bf(ScreenCapturer screenCapturer, boolean z) {
        this.a = screenCapturer;
        this.b = z;
    }

    public static Runnable a(ScreenCapturer screenCapturer, boolean z) {
        return new bf(screenCapturer, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScreenCapturer.a(this.a, this.b);
    }
}
