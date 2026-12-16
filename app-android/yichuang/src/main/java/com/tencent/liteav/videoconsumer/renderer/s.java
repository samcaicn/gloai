package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final h a;
    private final Rotation b;

    private s(h hVar, Rotation rotation) {
        this.a = hVar;
        this.b = rotation;
    }

    public static Runnable a(h hVar, Rotation rotation) {
        return new s(hVar, rotation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
