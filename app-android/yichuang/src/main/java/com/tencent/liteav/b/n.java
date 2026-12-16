package com.tencent.liteav.b;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class n implements Runnable {
    private final a a;
    private final TakeSnapshotListener b;

    private n(a aVar, TakeSnapshotListener takeSnapshotListener) {
        this.a = aVar;
        this.b = takeSnapshotListener;
    }

    public static Runnable a(a aVar, TakeSnapshotListener takeSnapshotListener) {
        return new n(aVar, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
