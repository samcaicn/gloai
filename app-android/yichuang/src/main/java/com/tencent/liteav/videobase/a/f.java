package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final b a;
    private final int b;
    private final float[] c;

    private f(b bVar, int i, float[] fArr) {
        this.a = bVar;
        this.b = i;
        this.c = fArr;
    }

    public static Runnable a(b bVar, int i, float[] fArr) {
        return new f(bVar, i, fArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.lambda$setFloatVec4OnDraw$3(this.a, this.b, this.c);
    }
}
