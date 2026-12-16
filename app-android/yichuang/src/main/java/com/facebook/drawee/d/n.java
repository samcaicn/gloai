package com.facebook.drawee.d;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* compiled from: RoundedDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class n extends Drawable implements j, r {
    private s B;
    protected final Drawable a;
    float[] j;
    RectF o;
    Matrix u;
    Matrix v;
    protected boolean b = false;
    protected boolean c = false;
    protected float d = 0.0f;
    protected final Path e = new Path();
    protected boolean f = true;
    protected int g = 0;
    protected final Path h = new Path();
    private final float[] x = new float[8];
    final float[] i = new float[8];
    final RectF k = new RectF();
    final RectF l = new RectF();
    final RectF m = new RectF();
    final RectF n = new RectF();
    final Matrix p = new Matrix();
    final Matrix q = new Matrix();
    final Matrix r = new Matrix();
    final Matrix s = new Matrix();
    final Matrix t = new Matrix();
    final Matrix w = new Matrix();
    private float y = 0.0f;
    private boolean z = false;
    private boolean A = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Drawable drawable) {
        this.a = drawable;
    }

    @Override // com.facebook.drawee.d.j
    public void a(boolean z) {
        this.b = z;
        this.A = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(float f) {
        com.facebook.common.internal.h.b(f >= 0.0f);
        Arrays.fill(this.x, f);
        this.c = f != 0.0f;
        this.A = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.x, 0.0f);
            this.c = false;
        } else {
            com.facebook.common.internal.h.a(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.x, 0, 8);
            this.c = false;
            for (int i = 0; i < 8; i++) {
                this.c |= fArr[i] > 0.0f;
            }
        }
        this.A = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void a(int i, float f) {
        if (this.g == i && this.d == f) {
            return;
        }
        this.g = i;
        this.d = f;
        this.A = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.d.j
    public void b(float f) {
        if (this.y != f) {
            this.y = f;
            this.A = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.d.j
    public void b(boolean z) {
        if (this.z != z) {
            this.z = z;
            this.A = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.d.r
    public void a(s sVar) {
        this.B = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void b() {
        Matrix matrix;
        s sVar = this.B;
        if (sVar != null) {
            sVar.a(this.r);
            this.B.a(this.k);
        } else {
            this.r.reset();
            this.k.set(getBounds());
        }
        this.m.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.n.set(this.a.getBounds());
        this.p.setRectToRect(this.m, this.n, Matrix.ScaleToFit.FILL);
        if (this.z) {
            RectF rectF = this.o;
            if (rectF == null) {
                this.o = new RectF(this.k);
            } else {
                rectF.set(this.k);
            }
            RectF rectF2 = this.o;
            float f = this.d;
            rectF2.inset(f, f);
            if (this.u == null) {
                this.u = new Matrix();
            }
            this.u.setRectToRect(this.k, this.o, Matrix.ScaleToFit.FILL);
        } else {
            Matrix matrix2 = this.u;
            if (matrix2 != null) {
                matrix2.reset();
            }
        }
        if (!this.r.equals(this.s) || !this.p.equals(this.q) || ((matrix = this.u) != null && !matrix.equals(this.v))) {
            this.f = true;
            this.r.invert(this.t);
            this.w.set(this.r);
            if (this.z) {
                this.w.postConcat(this.u);
            }
            this.w.preConcat(this.p);
            this.s.set(this.r);
            this.q.set(this.p);
            if (this.z) {
                Matrix matrix3 = this.v;
                if (matrix3 == null) {
                    this.v = new Matrix(this.u);
                } else {
                    matrix3.set(this.u);
                }
            } else {
                Matrix matrix4 = this.v;
                if (matrix4 != null) {
                    matrix4.reset();
                }
            }
        }
        if (this.k.equals(this.l)) {
            return;
        }
        this.A = true;
        this.l.set(this.k);
    }

    public void c() {
        float[] fArr;
        if (this.A) {
            this.h.reset();
            RectF rectF = this.k;
            float f = this.d;
            rectF.inset(f / 2.0f, f / 2.0f);
            if (this.b) {
                this.h.addCircle(this.k.centerX(), this.k.centerY(), Math.min(this.k.width(), this.k.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i = 0;
                while (true) {
                    fArr = this.i;
                    if (i >= fArr.length) {
                        break;
                    }
                    fArr[i] = (this.x[i] + this.y) - (this.d / 2.0f);
                    i++;
                }
                this.h.addRoundRect(this.k, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.k;
            float f2 = this.d;
            rectF2.inset((-f2) / 2.0f, (-f2) / 2.0f);
            this.e.reset();
            float f3 = this.y + (this.z ? this.d : 0.0f);
            this.k.inset(f3, f3);
            if (this.b) {
                this.e.addCircle(this.k.centerX(), this.k.centerY(), Math.min(this.k.width(), this.k.height()) / 2.0f, Path.Direction.CW);
            } else if (this.z) {
                if (this.j == null) {
                    this.j = new float[8];
                }
                for (int i2 = 0; i2 < this.i.length; i2++) {
                    this.j[i2] = this.x[i2] - this.d;
                }
                this.e.addRoundRect(this.k, this.j, Path.Direction.CW);
            } else {
                this.e.addRoundRect(this.k, this.x, Path.Direction.CW);
            }
            float f4 = -f3;
            this.k.inset(f4, f4);
            this.e.setFillType(Path.FillType.WINDING);
            this.A = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.b || this.c || this.d > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, PorterDuff.Mode mode) {
        this.a.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.a.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("RoundedDrawable#draw");
        }
        this.a.draw(canvas);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }
}
