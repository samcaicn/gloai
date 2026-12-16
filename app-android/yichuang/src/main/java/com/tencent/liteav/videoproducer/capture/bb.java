package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bb implements Runnable {
    private final ScreenCapturer a;

    private bb(ScreenCapturer screenCapturer) {
        this.a = screenCapturer;
    }

    public static Runnable a(ScreenCapturer screenCapturer) {
        return new bb(screenCapturer);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScreenCapturer.c(this.a);
    }
}
