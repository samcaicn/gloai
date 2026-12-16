package com.tencent.liteav.videoproducer.preprocessor;

import android.graphics.Bitmap;
import com.tencent.liteav.videoproducer.preprocessor.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final h a;
    private final Bitmap b;
    private final float c;
    private final float d;
    private final float e;

    private j(h hVar, Bitmap bitmap, float f, float f2, float f3) {
        this.a = hVar;
        this.b = bitmap;
        this.c = f;
        this.d = f2;
        this.e = f3;
    }

    public static Runnable a(h hVar, Bitmap bitmap, float f, float f2, float f3) {
        return new j(hVar, bitmap, f, f2, f3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        Bitmap bitmap = this.b;
        float f = this.c;
        float f2 = this.d;
        float f3 = this.e;
        if (bitmap == null) {
            hVar.c(h.b.e);
            return;
        }
        com.tencent.liteav.beauty.b.n nVar = (com.tencent.liteav.beauty.b.n) hVar.a(h.b.e);
        nVar.a();
        nVar.a(bitmap, f, f2, f3);
        com.tencent.liteav.beauty.a.h(hVar.a);
    }
}
