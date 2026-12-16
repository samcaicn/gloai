package com.tencent.liteav.b;

import com.tencent.liteav.videobase.videobase.DisplayTarget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class m implements Runnable {
    private final a a;
    private final DisplayTarget b;
    private final boolean c;

    private m(a aVar, DisplayTarget displayTarget, boolean z) {
        this.a = aVar;
        this.b = displayTarget;
        this.c = z;
    }

    public static Runnable a(a aVar, DisplayTarget displayTarget, boolean z) {
        return new m(aVar, displayTarget, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b, this.c);
    }
}
