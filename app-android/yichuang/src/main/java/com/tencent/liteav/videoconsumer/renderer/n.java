package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Matrix;
import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class n implements Runnable {
    private final h a;
    private final ByteBuffer b;
    private final int c;
    private final int d;
    private final Matrix e;
    private final TakeSnapshotListener f;

    private n(h hVar, ByteBuffer byteBuffer, int i, int i2, Matrix matrix, TakeSnapshotListener takeSnapshotListener) {
        this.a = hVar;
        this.b = byteBuffer;
        this.c = i;
        this.d = i2;
        this.e = matrix;
        this.f = takeSnapshotListener;
    }

    public static Runnable a(h hVar, ByteBuffer byteBuffer, int i, int i2, Matrix matrix, TakeSnapshotListener takeSnapshotListener) {
        return new n(hVar, byteBuffer, i, i2, matrix, takeSnapshotListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.b, this.c, this.d, this.e, this.f);
    }
}
