package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.videobase.DisplayTarget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class p implements Runnable {
    private final h a;
    private final DisplayTarget b;
    private final boolean c;

    private p(h hVar, DisplayTarget displayTarget, boolean z) {
        this.a = hVar;
        this.b = displayTarget;
        this.c = z;
    }

    public static Runnable a(h hVar, DisplayTarget displayTarget, boolean z) {
        return new p(hVar, displayTarget, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b, this.c);
    }
}
