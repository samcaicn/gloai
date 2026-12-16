package com.tencent.liteav.videoproducer.preprocessor;

import android.graphics.Bitmap;
import com.tencent.liteav.videoproducer.preprocessor.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class n implements Runnable {
    private final h a;
    private final Bitmap b;
    private final Bitmap c;
    private final float d;
    private final float e;
    private final float f;

    private n(h hVar, Bitmap bitmap, Bitmap bitmap2, float f, float f2, float f3) {
        this.a = hVar;
        this.b = bitmap;
        this.c = bitmap2;
        this.d = f;
        this.e = f2;
        this.f = f3;
    }

    public static Runnable a(h hVar, Bitmap bitmap, Bitmap bitmap2, float f, float f2, float f3) {
        return new n(hVar, bitmap, bitmap2, f, f2, f3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        Bitmap bitmap = this.b;
        Bitmap bitmap2 = this.c;
        float f = this.d;
        float f2 = this.e;
        float f3 = this.f;
        if (bitmap == null && bitmap2 == null) {
            hVar.c(h.b.c);
        } else {
            ((com.tencent.liteav.beauty.b.i) hVar.a(h.b.c)).a(f, bitmap, f2, bitmap2, f3);
            com.tencent.liteav.beauty.a.f(hVar.a);
        }
    }
}
