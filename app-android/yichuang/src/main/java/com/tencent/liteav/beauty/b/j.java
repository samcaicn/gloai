package com.tencent.liteav.beauty.b;

import android.graphics.Bitmap;
import com.tencent.liteav.videobase.utils.OpenGlUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final i a;
    private final float b;
    private final float c;
    private final float d;
    private final Bitmap e;
    private final Bitmap f;

    private j(i iVar, float f, float f2, float f3, Bitmap bitmap, Bitmap bitmap2) {
        this.a = iVar;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = bitmap;
        this.f = bitmap2;
    }

    public static Runnable a(i iVar, float f, float f2, float f3, Bitmap bitmap, Bitmap bitmap2) {
        return new j(iVar, f, f2, f3, bitmap, bitmap2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.a;
        float f = this.b;
        float f2 = this.c;
        float f3 = this.d;
        Bitmap bitmap = this.e;
        Bitmap bitmap2 = this.f;
        iVar.e.put(0, f);
        iVar.e.put(1, f2);
        iVar.e.put(2, f3);
        if (bitmap == null) {
            OpenGlUtils.deleteTexture(iVar.b);
            iVar.b = -1;
            iVar.f.put(0, 0.0f);
        } else if (bitmap != iVar.a) {
            iVar.b = OpenGlUtils.loadTexture(bitmap, iVar.b, false);
            iVar.f.put(0, 1.0f);
        }
        if (bitmap2 == null) {
            OpenGlUtils.deleteTexture(iVar.d);
            iVar.d = -1;
            iVar.f.put(1, 0.0f);
        } else if (bitmap2 != iVar.c) {
            iVar.d = OpenGlUtils.loadTexture(bitmap2, iVar.d, false);
            iVar.f.put(1, 1.0f);
        }
        iVar.a = bitmap;
        iVar.c = bitmap2;
    }
}
