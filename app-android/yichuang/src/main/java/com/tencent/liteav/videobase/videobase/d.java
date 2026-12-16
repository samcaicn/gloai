package com.tencent.liteav.videobase.videobase;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final DisplayTarget a;

    private d(DisplayTarget displayTarget) {
        this.a = displayTarget;
    }

    public static Runnable a(DisplayTarget displayTarget) {
        return new d(displayTarget);
    }

    @Override // java.lang.Runnable
    public final void run() {
        DisplayTarget.lambda$removeVideoView$2(this.a);
    }
}
