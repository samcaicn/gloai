package com.six.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.six.common.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NiceImageView extends AppCompatImageView {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f309f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public Xfermode m;
    public int n;
    public int o;
    public float p;
    public float[] q;
    public float[] r;
    public RectF s;
    public RectF t;
    public Paint u;
    public Path v;
    public Path w;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = -1;
        this.f309f = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.NiceImageView, 0, 0);
        for (int i2 = 0; i2 < obtainStyledAttributes.getIndexCount(); i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == R.styleable.NiceImageView_is_cover_src) {
                this.b = obtainStyledAttributes.getBoolean(index, this.b);
            } else if (index == R.styleable.NiceImageView_is_circle) {
                this.a = obtainStyledAttributes.getBoolean(index, this.a);
            } else if (index == R.styleable.NiceImageView_border_width) {
                this.c = obtainStyledAttributes.getDimensionPixelSize(index, this.c);
            } else if (index == R.styleable.NiceImageView_border_color) {
                this.d = obtainStyledAttributes.getColor(index, this.d);
            } else if (index == R.styleable.NiceImageView_inner_border_width) {
                this.e = obtainStyledAttributes.getDimensionPixelSize(index, this.e);
            } else if (index == R.styleable.NiceImageView_inner_border_color) {
                this.f309f = obtainStyledAttributes.getColor(index, this.f309f);
            } else if (index == R.styleable.NiceImageView_corner_radius) {
                this.g = obtainStyledAttributes.getDimensionPixelSize(index, this.g);
            } else if (index == R.styleable.NiceImageView_corner_top_left_radius) {
                this.h = obtainStyledAttributes.getDimensionPixelSize(index, this.h);
            } else if (index == R.styleable.NiceImageView_corner_top_right_radius) {
                this.i = obtainStyledAttributes.getDimensionPixelSize(index, this.i);
            } else if (index == R.styleable.NiceImageView_corner_bottom_left_radius) {
                this.j = obtainStyledAttributes.getDimensionPixelSize(index, this.j);
            } else if (index == R.styleable.NiceImageView_corner_bottom_right_radius) {
                this.k = obtainStyledAttributes.getDimensionPixelSize(index, this.k);
            } else if (index == R.styleable.NiceImageView_mask_color) {
                this.l = obtainStyledAttributes.getColor(index, this.l);
            }
        }
        obtainStyledAttributes.recycle();
        this.q = new float[8];
        this.r = new float[8];
        this.t = new RectF();
        this.s = new RectF();
        this.u = new Paint();
        this.v = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.m = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.m = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.w = new Path();
        }
        a();
        c();
    }

    public final void a() {
        if (this.a) {
            return;
        }
        int i = 0;
        if (this.g <= 0) {
            float[] fArr = this.q;
            int i2 = this.h;
            float f2 = i2;
            fArr[1] = f2;
            fArr[0] = f2;
            int i3 = this.i;
            float f3 = i3;
            fArr[3] = f3;
            fArr[2] = f3;
            int i4 = this.k;
            float f4 = i4;
            fArr[5] = f4;
            fArr[4] = f4;
            int i5 = this.j;
            float f5 = i5;
            fArr[7] = f5;
            fArr[6] = f5;
            float[] fArr2 = this.r;
            int i6 = this.c;
            float f6 = i2 - (i6 / 2.0f);
            fArr2[1] = f6;
            fArr2[0] = f6;
            float f7 = i3 - (i6 / 2.0f);
            fArr2[3] = f7;
            fArr2[2] = f7;
            float f8 = i4 - (i6 / 2.0f);
            fArr2[5] = f8;
            fArr2[4] = f8;
            float f9 = i5 - (i6 / 2.0f);
            fArr2[7] = f9;
            fArr2[6] = f9;
            return;
        }
        while (true) {
            float[] fArr3 = this.q;
            if (i >= fArr3.length) {
                return;
            }
            int i7 = this.g;
            fArr3[i] = i7;
            this.r[i] = i7 - (this.c / 2.0f);
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z) {
        if (z) {
            this.g = 0;
        }
        a();
        h();
        invalidate();
    }

    public final void c() {
        if (this.a) {
            return;
        }
        this.e = 0;
    }

    public final void d(Canvas canvas) {
        if (!this.a) {
            int i = this.c;
            if (i > 0) {
                f(canvas, i, this.d, this.t, this.q);
                return;
            }
            return;
        }
        int i2 = this.c;
        if (i2 > 0) {
            e(canvas, i2, this.d, this.p - (i2 / 2.0f));
        }
        int i3 = this.e;
        if (i3 > 0) {
            e(canvas, i3, this.f309f, (this.p - this.c) - (i3 / 2.0f));
        }
    }

    public final void e(Canvas canvas, int i, int i2, float f2) {
        g(i, i2);
        this.v.addCircle(this.n / 2.0f, this.o / 2.0f, f2, Path.Direction.CCW);
        canvas.drawPath(this.v, this.u);
    }

    public final void f(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        g(i, i2);
        this.v.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.v, this.u);
    }

    public final void g(int i, int i2) {
        this.v.reset();
        this.u.setStrokeWidth(i);
        this.u.setColor(i2);
        this.u.setStyle(Paint.Style.STROKE);
    }

    public final void h() {
        if (this.a) {
            return;
        }
        RectF rectF = this.t;
        int i = this.c;
        rectF.set(i / 2.0f, i / 2.0f, this.n - (i / 2.0f), this.o - (i / 2.0f));
    }

    public final void i() {
        if (!this.a) {
            this.s.set(0.0f, 0.0f, this.n, this.o);
            if (this.b) {
                this.s = this.t;
                return;
            }
            return;
        }
        float min = Math.min(this.n, this.o) / 2.0f;
        this.p = min;
        RectF rectF = this.s;
        int i = this.n;
        int i2 = this.o;
        rectF.set((i / 2.0f) - min, (i2 / 2.0f) - min, (i / 2.0f) + min, (i2 / 2.0f) + min);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(boolean z) {
        this.a = z;
        c();
        i();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.s, null, 31);
        if (!this.b) {
            int i = this.n;
            int i2 = this.c;
            int i3 = this.e;
            int i4 = this.o;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super/*android.widget.ImageView*/.onDraw(canvas);
        this.u.reset();
        this.v.reset();
        if (this.a) {
            this.v.addCircle(this.n / 2.0f, this.o / 2.0f, this.p, Path.Direction.CCW);
        } else {
            this.v.addRoundRect(this.s, this.r, Path.Direction.CCW);
        }
        this.u.setAntiAlias(true);
        this.u.setStyle(Paint.Style.FILL);
        this.u.setXfermode(this.m);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.v, this.u);
        } else {
            this.w.addRect(this.s, Path.Direction.CCW);
            this.w.op(this.v, Path.Op.DIFFERENCE);
            canvas.drawPath(this.w, this.u);
            this.w.reset();
        }
        this.u.setXfermode(null);
        int i5 = this.l;
        if (i5 != 0) {
            this.u.setColor(i5);
            canvas.drawPath(this.v, this.u);
        }
        canvas.restore();
        d(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super/*android.widget.ImageView*/.onSizeChanged(i, i2, i3, i4);
        this.n = i;
        this.o = i2;
        h();
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderColor(@ColorInt int i) {
        this.d = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        float f2 = i;
        this.c = c.i(f2);
        this.c = c.i(f2);
        b(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.j = c.i(i);
        b(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.k = c.i(i);
        b(true);
    }

    public void setCornerRadius(int i) {
        this.g = c.i(i);
        b(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.h = c.i(i);
        b(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.i = c.i(i);
        b(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setInnerBorderColor(@ColorInt int i) {
        this.f309f = i;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setInnerBorderWidth(int i) {
        this.e = c.i(i);
        c();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaskColor(@ColorInt int i) {
        this.l = i;
        invalidate();
    }
}
