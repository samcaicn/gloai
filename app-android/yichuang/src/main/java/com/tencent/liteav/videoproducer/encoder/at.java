package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class at implements Runnable {
    private final ai a;
    private final TakeSnapshotListener b;

    private at(ai aiVar, TakeSnapshotListener takeSnapshotListener) {
        this.a = aiVar;
        this.b = takeSnapshotListener;
    }

    public static Runnable a(ai aiVar, TakeSnapshotListener takeSnapshotListener) {
        return new at(aiVar, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
