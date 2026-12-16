package com.tencent.liteav.b;

import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final a a;
    private final com.tencent.liteav.videoconsumer.renderer.a b;
    private final ByteBuffer c;
    private final int d;
    private final int e;
    private final TakeSnapshotListener f;

    private g(a aVar, com.tencent.liteav.videoconsumer.renderer.a aVar2, ByteBuffer byteBuffer, int i, int i2, TakeSnapshotListener takeSnapshotListener) {
        this.a = aVar;
        this.b = aVar2;
        this.c = byteBuffer;
        this.d = i;
        this.e = i2;
        this.f = takeSnapshotListener;
    }

    public static Runnable a(a aVar, com.tencent.liteav.videoconsumer.renderer.a aVar2, ByteBuffer byteBuffer, int i, int i2, TakeSnapshotListener takeSnapshotListener) {
        return new g(aVar, aVar2, byteBuffer, i, i2, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
