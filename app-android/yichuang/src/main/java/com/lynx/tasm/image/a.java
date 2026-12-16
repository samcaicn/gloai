package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: BitmapCanvas.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends Canvas {
    private Bitmap a;
    private float b;
    private float c;

    public a(Bitmap bitmap) {
        super(bitmap);
        this.b = 1.0f;
        this.c = 1.0f;
        this.a = bitmap;
    }

    public Bitmap a() {
        return this.a;
    }

    @Override // android.graphics.Canvas
    public void scale(float f2, float f3) {
        super.scale(f2, f3);
        this.b = f2;
        this.c = f3;
    }

    public float b() {
        return this.b;
    }
}
