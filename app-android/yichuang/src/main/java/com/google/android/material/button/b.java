package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.android.material.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MaterialButtonHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final boolean a;
    private final MaterialButton b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private PorterDuff.Mode i;
    private ColorStateList j;
    private ColorStateList k;
    private ColorStateList l;
    private GradientDrawable p;
    private Drawable q;
    private GradientDrawable r;
    private Drawable s;
    private GradientDrawable t;
    private GradientDrawable u;
    private GradientDrawable v;
    private final Paint m = new Paint(1);
    private final Rect n = new Rect();
    private final RectF o = new RectF();
    private boolean w = false;

    static {
        a = Build.VERSION.SDK_INT >= 21;
    }

    public b(MaterialButton materialButton) {
        this.b = materialButton;
    }

    public void a(TypedArray typedArray) {
        this.c = typedArray.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_android_insetLeft, "styleable", "MaterialButton_android_insetLeft"), 0);
        this.d = typedArray.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_android_insetRight, "styleable", "MaterialButton_android_insetRight"), 0);
        this.e = typedArray.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_android_insetTop, "styleable", "MaterialButton_android_insetTop"), 0);
        this.f = typedArray.getDimensionPixelOffset(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_android_insetBottom, "styleable", "MaterialButton_android_insetBottom"), 0);
        this.g = typedArray.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_cornerRadius, "styleable", "MaterialButton_cornerRadius"), 0);
        this.h = typedArray.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_strokeWidth, "styleable", "MaterialButton_strokeWidth"), 0);
        this.i = h.a(typedArray.getInt(ZeusTransformUtils.mapRes(R.styleable.MaterialButton_backgroundTintMode, "styleable", "MaterialButton_backgroundTintMode"), -1), PorterDuff.Mode.SRC_IN);
        this.j = com.google.android.material.d.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), typedArray, ZeusTransformUtils.mapRes(R.styleable.MaterialButton_backgroundTint, "styleable", "MaterialButton_backgroundTint"));
        this.k = com.google.android.material.d.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), typedArray, ZeusTransformUtils.mapRes(R.styleable.MaterialButton_strokeColor, "styleable", "MaterialButton_strokeColor"));
        this.l = com.google.android.material.d.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), typedArray, ZeusTransformUtils.mapRes(R.styleable.MaterialButton_rippleColor, "styleable", "MaterialButton_rippleColor"));
        this.m.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(this.h);
        Paint paint = this.m;
        ColorStateList colorStateList = this.k;
        paint.setColor(colorStateList != null ? colorStateList.getColorForState(this.b.getDrawableState(), 0) : 0);
        int paddingStart = ViewCompat.getPaddingStart(this.b);
        int paddingTop = this.b.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(this.b);
        int paddingBottom = this.b.getPaddingBottom();
        this.b.setInternalBackground(a ? k() : i());
        ViewCompat.setPaddingRelative(this.b, paddingStart + this.c, paddingTop + this.e, paddingEnd + this.d, paddingBottom + this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.w = true;
        this.b.setSupportBackgroundTintList(this.j);
        this.b.setSupportBackgroundTintMode(this.i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Canvas canvas) {
        if (canvas == null || this.k == null || this.h <= 0) {
            return;
        }
        this.n.set(this.b.getBackground().getBounds());
        this.o.set(this.n.left + (this.h / 2.0f) + this.c, this.n.top + (this.h / 2.0f) + this.e, (this.n.right - (this.h / 2.0f)) - this.d, (this.n.bottom - (this.h / 2.0f)) - this.f);
        float f = this.g - (this.h / 2.0f);
        canvas.drawRoundRect(this.o, f, f, this.m);
    }

    private Drawable i() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.p = gradientDrawable;
        gradientDrawable.setCornerRadius(this.g + 1.0E-5f);
        this.p.setColor(-1);
        Drawable wrap = DrawableCompat.wrap(this.p);
        this.q = wrap;
        DrawableCompat.setTintList(wrap, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            DrawableCompat.setTintMode(this.q, mode);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.r = gradientDrawable2;
        gradientDrawable2.setCornerRadius(this.g + 1.0E-5f);
        this.r.setColor(-1);
        Drawable wrap2 = DrawableCompat.wrap(this.r);
        this.s = wrap2;
        DrawableCompat.setTintList(wrap2, this.l);
        return a(new LayerDrawable(new Drawable[]{this.q, this.s}));
    }

    private InsetDrawable a(Drawable drawable) {
        return new InsetDrawable(drawable, this.c, this.e, this.d, this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            if (a) {
                j();
                return;
            }
            Drawable drawable = this.q;
            if (drawable != null) {
                DrawableCompat.setTintList(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(PorterDuff.Mode mode) {
        if (this.i != mode) {
            this.i = mode;
            if (a) {
                j();
                return;
            }
            Drawable drawable = this.q;
            if (drawable == null || mode == null) {
                return;
            }
            DrawableCompat.setTintMode(drawable, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        return this.i;
    }

    private void j() {
        GradientDrawable gradientDrawable = this.t;
        if (gradientDrawable != null) {
            DrawableCompat.setTintList(gradientDrawable, this.j);
            PorterDuff.Mode mode = this.i;
            if (mode != null) {
                DrawableCompat.setTintMode(this.t, mode);
            }
        }
    }

    private Drawable k() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.t = gradientDrawable;
        gradientDrawable.setCornerRadius(this.g + 1.0E-5f);
        this.t.setColor(-1);
        j();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.u = gradientDrawable2;
        gradientDrawable2.setCornerRadius(this.g + 1.0E-5f);
        this.u.setColor(0);
        this.u.setStroke(this.h, this.k);
        InsetDrawable a2 = a(new LayerDrawable(new Drawable[]{this.t, this.u}));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.v = gradientDrawable3;
        gradientDrawable3.setCornerRadius(this.g + 1.0E-5f);
        this.v.setColor(-1);
        return new a(com.google.android.material.e.a.a(this.l), a2, this.v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2) {
        GradientDrawable gradientDrawable = this.v;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.c, this.e, i2 - this.d, i - this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        boolean z = a;
        if (z && (gradientDrawable2 = this.t) != null) {
            gradientDrawable2.setColor(i);
        } else {
            if (z || (gradientDrawable = this.p) == null) {
                return;
            }
            gradientDrawable.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = a;
            if (z && ZeusTransformUtils.instanceOf(this.b.getBackground(), RippleDrawable.class)) {
                ((RippleDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), RippleDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColor(colorStateList);
            } else {
                if (z || (drawable = this.s) == null) {
                    return;
                }
                DrawableCompat.setTintList(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList e() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            this.m.setColor(colorStateList != null ? colorStateList.getColorForState(this.b.getDrawableState(), 0) : 0);
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList f() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        if (this.h != i) {
            this.h = i;
            this.m.setStrokeWidth(i);
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.h;
    }

    private void l() {
        boolean z = a;
        if (z && this.u != null) {
            this.b.setInternalBackground(k());
        } else {
            if (z) {
                return;
            }
            this.b.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        GradientDrawable gradientDrawable;
        if (this.g != i) {
            this.g = i;
            boolean z = a;
            if (!z || this.t == null || this.u == null || this.v == null) {
                if (z || (gradientDrawable = this.p) == null || this.r == null) {
                    return;
                }
                float f = i + 1.0E-5f;
                gradientDrawable.setCornerRadius(f);
                this.r.setCornerRadius(f);
                this.b.invalidate();
                return;
            }
            if (Build.VERSION.SDK_INT == 21) {
                float f2 = i + 1.0E-5f;
                n().setCornerRadius(f2);
                m().setCornerRadius(f2);
            }
            float f3 = i + 1.0E-5f;
            this.t.setCornerRadius(f3);
            this.u.setCornerRadius(f3);
            this.v.setCornerRadius(f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.g;
    }

    private GradientDrawable m() {
        if (!a || this.b.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ZeusTransformUtils.preCheckCast(((LayerDrawable) ZeusTransformUtils.preCheckCast(((InsetDrawable) ZeusTransformUtils.preCheckCast(((RippleDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), RippleDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0), InsetDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(), LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(1), GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private GradientDrawable n() {
        if (!a || this.b.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ZeusTransformUtils.preCheckCast(((LayerDrawable) ZeusTransformUtils.preCheckCast(((InsetDrawable) ZeusTransformUtils.preCheckCast(((RippleDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), RippleDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0), InsetDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(), LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0), GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
