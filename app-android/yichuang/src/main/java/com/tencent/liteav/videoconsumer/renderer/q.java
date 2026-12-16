package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class q implements Runnable {
    private final h a;
    private final TakeSnapshotListener b;

    private q(h hVar, TakeSnapshotListener takeSnapshotListener) {
        this.a = hVar;
        this.b = takeSnapshotListener;
    }

    public static Runnable a(h hVar, TakeSnapshotListener takeSnapshotListener) {
        return new q(hVar, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
