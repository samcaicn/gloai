package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final b a;
    private final int b;
    private final float[] c;

    private e(b bVar, int i, float[] fArr) {
        this.a = bVar;
        this.b = i;
        this.c = fArr;
    }

    public static Runnable a(b bVar, int i, float[] fArr) {
        return new e(bVar, i, fArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.lambda$setFloatVec2OnDraw$2(this.a, this.b, this.c);
    }
}
