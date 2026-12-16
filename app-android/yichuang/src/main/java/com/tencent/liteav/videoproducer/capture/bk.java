package com.tencent.liteav.videoproducer.capture;

import android.media.projection.MediaProjection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bk implements Runnable {
    private final bg a;
    private final MediaProjection b;

    private bk(bg bgVar, MediaProjection mediaProjection) {
        this.a = bgVar;
        this.b = mediaProjection;
    }

    public static Runnable a(bg bgVar, MediaProjection mediaProjection) {
        return new bk(bgVar, mediaProjection);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg.a(this.a, this.b);
    }
}
