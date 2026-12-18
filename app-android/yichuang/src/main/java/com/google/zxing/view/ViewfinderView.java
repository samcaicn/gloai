package com.google.zxing.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.R;
import glide.m_.c.g;
import glide.m_.c.j.c;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class ViewfinderView extends View {
    public static int n = 0;
    public static int o = 0;
    public final Paint a;
    public Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final int j;
    public final float k;
    public Collection<g> l;
    public Collection<g> m;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ViewfinderView);
        this.f = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_laser_color, 65280);
        this.g = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_corner_color, 65280);
        this.e = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_frame_color, 16777215);
        this.h = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_result_point_color, -1056964864);
        this.c = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_mask_color, 1610612736);
        this.d = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_result_color, -1342177280);
        this.j = obtainStyledAttributes.getColor(R.styleable.ViewfinderView_label_text_color, -1862270977);
        this.i = obtainStyledAttributes.getString(R.styleable.ViewfinderView_label_text);
        this.k = obtainStyledAttributes.getFloat(R.styleable.ViewfinderView_label_text_size, 36.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.l = new HashSet(5);
    }

    public void a(g gVar) {
        this.l.add(gVar);
    }

    public final void b(Canvas canvas, Rect rect) {
        this.a.setColor(this.g);
        canvas.drawRect(rect.left, rect.top, r0 + 8, r1 + 40, this.a);
        canvas.drawRect(rect.left, rect.top, r0 + 40, r1 + 8, this.a);
        int i = rect.right;
        canvas.drawRect(i - 8, rect.top, i, r1 + 40, this.a);
        int i2 = rect.right;
        canvas.drawRect(i2 - 40, rect.top, i2, r1 + 8, this.a);
        canvas.drawRect(rect.left, r1 - 8, r0 + 40, rect.bottom, this.a);
        canvas.drawRect(rect.left, r1 - 40, r0 + 8, rect.bottom, this.a);
        canvas.drawRect(r0 - 8, r1 - 40, rect.right, rect.bottom, this.a);
        canvas.drawRect(r0 - 40, r10 - 8, rect.right, rect.bottom, this.a);
    }

    public final void c(Canvas canvas, Rect rect, int i, int i2) {
        this.a.setColor(this.b != null ? this.d : this.c);
        float f = i;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.a);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.a);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.a);
        canvas.drawRect(0.0f, rect.bottom + 1, f, i2, this.a);
    }

    public final void d(Canvas canvas, Rect rect) {
        this.a.setColor(this.e);
        canvas.drawRect(rect.left, rect.top, rect.right + 1, r0 + 2, this.a);
        canvas.drawRect(rect.left, rect.top + 2, r0 + 2, rect.bottom - 1, this.a);
        int i = rect.right;
        canvas.drawRect(i - 1, rect.top, i + 1, rect.bottom - 1, this.a);
        float f = rect.left;
        int i2 = rect.bottom;
        canvas.drawRect(f, i2 - 1, rect.right + 1, i2 + 1, this.a);
    }

    public final void e(Canvas canvas, Rect rect) {
        this.a.setColor(this.f);
        int i = rect.left;
        LinearGradient linearGradient = new LinearGradient(i, n, i, r4 + 10, h(this.f), this.f, Shader.TileMode.MIRROR);
        float width = rect.left + (rect.width() / 2);
        float f = n + 5;
        int i2 = this.f;
        RadialGradient radialGradient = new RadialGradient(width, f, 360.0f, i2, h(i2), Shader.TileMode.MIRROR);
        new SweepGradient(rect.left + (rect.width() / 2), n + 10, h(this.f), this.f);
        new ComposeShader(radialGradient, linearGradient, PorterDuff.Mode.ADD);
        this.a.setShader(radialGradient);
        if (n <= o) {
            canvas.drawOval(new RectF(rect.left + 20, n, rect.right - 20, r4 + 10), this.a);
            n += 5;
        } else {
            n = rect.top;
        }
        this.a.setShader(null);
    }

    public final void f(Canvas canvas, Rect rect) {
        this.a.setColor(this.j);
        this.a.setTextSize(this.k);
        this.a.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(this.i, rect.left + (rect.width() / 2), rect.bottom + 80, this.a);
    }

    public void g() {
        this.b = null;
        invalidate();
    }

    public int h(int i) {
        return Integer.valueOf("20" + Integer.toHexString(i).substring(2), 16).intValue();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect d = c.c().d();
        if (d == null) {
            return;
        }
        if (n == 0 || o == 0) {
            n = d.top;
            o = d.bottom;
        }
        c(canvas, d, canvas.getWidth(), canvas.getHeight());
        if (this.b != null) {
            this.a.setAlpha(255);
            canvas.drawBitmap(this.b, d.left, d.top, this.a);
            return;
        }
        d(canvas, d);
        b(canvas, d);
        f(canvas, d);
        e(canvas, d);
        Collection<g> collection = this.l;
        Collection<g> collection2 = this.m;
        if (collection.isEmpty()) {
            this.m = null;
        } else {
            this.l = new HashSet(5);
            this.m = collection;
            this.a.setAlpha(255);
            this.a.setColor(this.h);
            for (g gVar : collection) {
                canvas.drawCircle(d.left + gVar.c(), d.top + gVar.d(), 6.0f, this.a);
            }
        }
        if (collection2 != null) {
            this.a.setAlpha(127);
            this.a.setColor(this.h);
            for (g gVar2 : collection2) {
                canvas.drawCircle(d.left + gVar2.c(), d.top + gVar2.d(), 3.0f, this.a);
            }
        }
        postInvalidateDelayed(10L, d.left, d.top, d.right, d.bottom);
    }
}
