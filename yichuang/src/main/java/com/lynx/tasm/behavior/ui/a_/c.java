package com.lynx.tasm.behavior.ui.a_;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* compiled from: BackgroundLayerDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c extends Drawable {
    private Path a;

    public abstract void a(int i, int i2);

    public void a(Bitmap.Config config) {
    }

    public void a(boolean z) {
    }

    public abstract boolean a();

    public abstract int b();

    public abstract int c();

    public abstract void d();

    public abstract void e();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void a(Path path) {
        this.a = path;
    }

    public Path g() {
        return this.a;
    }
}
