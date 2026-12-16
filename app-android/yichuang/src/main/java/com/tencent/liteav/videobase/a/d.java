package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final b a;
    private final int b;
    private final float[] c;

    private d(b bVar, int i, float[] fArr) {
        this.a = bVar;
        this.b = i;
        this.c = fArr;
    }

    public static Runnable a(b bVar, int i, float[] fArr) {
        return new d(bVar, i, fArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.lambda$setFloatVec3OnDraw$1(this.a, this.b, this.c);
    }
}
