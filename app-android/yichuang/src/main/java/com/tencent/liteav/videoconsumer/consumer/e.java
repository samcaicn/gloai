package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final a a;
    private final Rotation b;

    private e(a aVar, Rotation rotation) {
        this.a = aVar;
        this.b = rotation;
    }

    public static Runnable a(a aVar, Rotation rotation) {
        return new e(aVar, rotation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.n = this.b;
    }
}
