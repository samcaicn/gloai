package com.tencent.liteav.videoproducer.capture;

import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bj implements Runnable {
    private final bg a;
    private final Surface b;

    private bj(bg bgVar, Surface surface) {
        this.a = bgVar;
        this.b = surface;
    }

    public static Runnable a(bg bgVar, Surface surface) {
        return new bj(bgVar, surface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg.a(this.a, this.b);
    }
}
