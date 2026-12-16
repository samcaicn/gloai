package com.tencent.liteav.videobase.videobase;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final DisplayTarget a;

    private c(DisplayTarget displayTarget) {
        this.a = displayTarget;
    }

    public static Runnable a(DisplayTarget displayTarget) {
        return new c(displayTarget);
    }

    @Override // java.lang.Runnable
    public final void run() {
        DisplayTarget.lambda$addVideoView$1(this.a);
    }
}
