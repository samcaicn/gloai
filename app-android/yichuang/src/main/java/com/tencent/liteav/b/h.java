package com.tencent.liteav.b;

import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class h implements Runnable {
    private final a a;
    private final Surface b;
    private final int c;
    private final int d;
    private final boolean e;
    private final boolean f;

    private h(a aVar, Surface surface, int i, int i2, boolean z, boolean z2) {
        this.a = aVar;
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
    }

    public static Runnable a(a aVar, Surface surface, int i, int i2, boolean z, boolean z2) {
        return new h(aVar, surface, i, i2, z, z2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
