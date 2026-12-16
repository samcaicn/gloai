package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ay implements Runnable {
    private final ScreenCapturer a;

    private ay(ScreenCapturer screenCapturer) {
        this.a = screenCapturer;
    }

    public static Runnable a(ScreenCapturer screenCapturer) {
        return new ay(screenCapturer);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
    }
}
