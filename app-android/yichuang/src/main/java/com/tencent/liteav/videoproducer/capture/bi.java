package com.tencent.liteav.videoproducer.capture;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.liteav.videoproducer.capture.bg;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bi implements Runnable {
    private final bg a;
    private final Surface b;
    private final int c;
    private final int d;
    private final MediaProjection e;
    private final bg.b f;

    private bi(bg bgVar, Surface surface, int i, int i2, MediaProjection mediaProjection, bg.b bVar) {
        this.a = bgVar;
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = mediaProjection;
        this.f = bVar;
    }

    public static Runnable a(bg bgVar, Surface surface, int i, int i2, MediaProjection mediaProjection, bg.b bVar) {
        return new bi(bgVar, surface, i, i2, mediaProjection, bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bg.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
