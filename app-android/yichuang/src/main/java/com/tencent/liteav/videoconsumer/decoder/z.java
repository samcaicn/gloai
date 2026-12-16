package com.tencent.liteav.videoconsumer.decoder;

import android.graphics.SurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class z implements Runnable {
    private final s a;
    private final SurfaceTexture b;

    private z(s sVar, SurfaceTexture surfaceTexture) {
        this.a = sVar;
        this.b = surfaceTexture;
    }

    public static Runnable a(s sVar, SurfaceTexture surfaceTexture) {
        return new z(sVar, surfaceTexture);
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.a(this.a, this.b);
    }
}
