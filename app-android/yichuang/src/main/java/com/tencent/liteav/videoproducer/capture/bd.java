package com.tencent.liteav.videoproducer.capture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bd implements Runnable {
    private final ScreenCapturer a;
    private final boolean b;
    private final boolean c;

    private bd(ScreenCapturer screenCapturer, boolean z, boolean z2) {
        this.a = screenCapturer;
        this.b = z;
        this.c = z2;
    }

    public static Runnable a(ScreenCapturer screenCapturer, boolean z, boolean z2) {
        return new bd(screenCapturer, z, z2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScreenCapturer.a(this.a, this.b, this.c);
    }
}
