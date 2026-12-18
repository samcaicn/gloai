package com.lynx.tasm.ui.image.a_;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.cache.a.i;
import com.facebook.imagepipeline.b_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundImagePostprocessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends com.facebook.imagepipeline.k.a {
    private int a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f84d;

    /* renamed from: f, reason: collision with root package name */
    private int f85f;

    /* renamed from: g, reason: collision with root package name */
    private int f86g;
    private i h;
    private boolean i;
    private Bitmap.Config j;

    public a(String str, boolean z, int i, int i2, int i3, int i4, int i5, int i6, Bitmap.Config config) {
        this.i = true;
        this.j = null;
        this.i = z;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.f86g = i4;
        this.f84d = i5;
        this.f85f = i6;
        this.j = config;
        a(str);
    }

    public void a(String str) {
        this.h = new i(str + this.i + this.a + this.b + this.f85f + this.f86g + this.c + this.f84d + this.j);
    }

    public com.facebook.cache.a.d b() {
        return this.h;
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, f fVar) {
        try {
            Bitmap.Config config = this.j;
            if (config == null) {
                config = bitmap.getConfig();
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (config == null) {
                config = e;
            }
            com.facebook.common.g.a a = fVar.a(width, height, config);
            a((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, "com.byted.broadcast.lite"), bitmap);
            return com.facebook.common.g.a.b(a);
        } catch (RuntimeException unused) {
            Bitmap.Config config2 = bitmap.getConfig();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            if (config2 == null) {
                config2 = e;
            }
            com.facebook.common.g.a a2 = fVar.a(width2, height2, config2);
            try {
                new Canvas((Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, "com.byted.broadcast.lite")).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                return com.facebook.common.g.a.b(a2);
            } finally {
                com.facebook.common.g.a.c(a2);
            }
        }
    }
}
