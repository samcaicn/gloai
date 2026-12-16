package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final h a;
    private final a b;
    private final ByteBuffer c;
    private final int d;
    private final int e;
    private final TakeSnapshotListener f;

    private j(h hVar, a aVar, ByteBuffer byteBuffer, int i, int i2, TakeSnapshotListener takeSnapshotListener) {
        this.a = hVar;
        this.b = aVar;
        this.c = byteBuffer;
        this.d = i;
        this.e = i2;
        this.f = takeSnapshotListener;
    }

    public static Runnable a(h hVar, a aVar, ByteBuffer byteBuffer, int i, int i2, TakeSnapshotListener takeSnapshotListener) {
        return new j(hVar, aVar, byteBuffer, i, i2, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
