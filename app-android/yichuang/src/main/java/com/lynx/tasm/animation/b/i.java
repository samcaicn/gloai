package com.lynx.tasm.animation.b;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.lynx.tasm.behavior.ui.LynxUI;

/* compiled from: PositionAndSizeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends Animation implements f {
    private final LynxUI a;
    private final View b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int n;
    private final Rect o;
    private float p;
    private float q;
    private float r;
    private float s;
    private int t;
    private int u;
    private int v;
    private int w;

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }

    public i(LynxUI lynxUI, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.a = lynxUI;
        this.b = lynxUI.getView();
        this.c = i5;
        this.d = i6;
        this.e = i7;
        this.f = i8;
        this.g = i9;
        this.h = i10;
        this.i = i11;
        this.j = i12;
        this.k = i13;
        this.l = i14;
        this.m = i15;
        this.n = i16;
        this.o = rect;
        b(i, i2, i3, i4);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.a.updateLayout(Math.round(this.p + (this.r * f)), Math.round(this.q + (this.s * f)), Math.round(this.t + (this.v * f)), Math.round(this.u + (this.w * f)), this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    @Override // com.lynx.tasm.animation.b.f
    public void a(int i, int i2, int i3, int i4) {
        b(i, i2, i3, i4);
    }

    private void b(int i, int i2, int i3, int i4) {
        this.p = this.a.getOriginLeft() - this.a.getTranslationX();
        this.q = this.a.getOriginTop() - this.a.getTranslationY();
        this.t = this.a.getWidth();
        int height = this.a.getHeight();
        this.u = height;
        this.r = i - this.p;
        this.s = i2 - this.q;
        this.v = i3 - this.t;
        this.w = i4 - height;
    }
}
