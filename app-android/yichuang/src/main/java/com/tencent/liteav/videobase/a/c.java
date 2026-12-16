package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final b a;
    private final int b;
    private final float c;

    private c(b bVar, int i, float f) {
        this.a = bVar;
        this.b = i;
        this.c = f;
    }

    public static Runnable a(b bVar, int i, float f) {
        return new c(bVar, i, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.lambda$setFloatOnDraw$0(this.a, this.b, this.c);
    }
}
