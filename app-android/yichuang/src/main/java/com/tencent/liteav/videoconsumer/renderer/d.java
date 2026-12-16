package com.tencent.liteav.videoconsumer.renderer;

import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final a a;
    private final Surface b;

    private d(a aVar, Surface surface) {
        this.a = aVar;
        this.b = surface;
    }

    public static Runnable a(a aVar, Surface surface) {
        return new d(aVar, surface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        Surface surface = this.b;
        aVar.c();
        aVar.b = surface;
        if (surface == null) {
            aVar.e();
        } else {
            com.tencent.liteav.base.util.n nVar = aVar.d;
            aVar.a(surface, nVar.a, nVar.b, false, false);
        }
    }
}
