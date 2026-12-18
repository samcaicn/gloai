package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ColorBarView extends View {
    public static int[] p;
    public a a;
    public float b;
    public float c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public int f166f;
    public Bitmap g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public Paint m;
    public Paint n;
    public int o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public ColorBarView(Context context) {
        this(context, null);
    }

    private int getCurrentColor() {
        return this.o;
    }

    private RectF getThumbRect() {
        float f2 = this.j;
        float f3 = this.h;
        float f4 = this.c;
        float f5 = this.i;
        return new RectF(f2 - (f3 / 2.0f), (f4 / 2.0f) - (f5 / 2.0f), f2 + (f3 / 2.0f), (f4 / 2.0f) + (f5 / 2.0f));
    }

    public final void a() {
        this.o = Color.HSVToColor(new float[]{((this.j - (this.h / 2.0f)) / this.d) * 360.0f, 1.0f, 1.0f});
    }

    public final void b(Canvas canvas) {
        Paint paint = this.m;
        float f2 = this.k;
        float f3 = this.l;
        float f4 = this.e;
        paint.setShader(new LinearGradient(f2, (f4 / 2.0f) + f3, this.d + f2, f3 + (f4 / 2.0f), p, (float[]) null, Shader.TileMode.CLAMP));
        float f5 = this.k;
        float f6 = this.l;
        RectF rectF = new RectF(f5, f6, this.d + f5, this.e + f6);
        float f7 = this.e;
        canvas.drawRoundRect(rectF, f7 / 2.0f, f7 / 2.0f, this.m);
    }

    public final void c(Canvas canvas) {
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(this.o), Color.green(this.o), Color.blue(this.o), fArr);
        this.j = ((this.d * fArr[0]) / 360.0f) + (this.h / 2.0f);
        canvas.drawBitmap(this.g, (Rect) null, getThumbRect(), this.n);
    }

    public final void d(Context context) {
        e();
        Paint paint = new Paint();
        this.m = paint;
        paint.setAntiAlias(true);
        this.m.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.n = paint2;
        paint2.setAntiAlias(true);
        this.n.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void e() {
        p = new int[13];
        float[] fArr = {0.0f, 1.0f, 1.0f};
        int i = 0;
        while (true) {
            int[] iArr = p;
            if (i >= iArr.length) {
                return;
            }
            fArr[0] = (i * 30) % 360;
            iArr[i] = Color.HSVToColor(fArr);
            i++;
        }
    }

    public final void f() {
        this.g = BitmapFactory.decodeResource(getResources(), this.f166f);
    }

    public final int g(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return Math.max(Math.max((int) this.i, (int) this.e), size);
        }
        return mode == Integer.MIN_VALUE ? Math.max((int) this.i, ((int) this.e) + getPaddingTop() + getPaddingBottom()) : size;
    }

    public final int h(int i) {
        int mode = View.MeasureSpec.getMode(i);
        return mode == 1073741824 ? View.MeasureSpec.getSize(i) : mode == Integer.MIN_VALUE ? 200 : 0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        b(canvas);
        c(canvas);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(h(i), g(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        float width = this.i * (this.g.getWidth() / this.g.getHeight());
        this.h = width;
        this.d = this.b - width;
        this.k = width / 2.0f;
        this.l = (this.c / 2.0f) - (this.e / 2.0f);
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = (int) motionEvent.getX();
            this.j = x;
            float f2 = this.h;
            if (x <= f2 / 2.0f) {
                this.j = (f2 / 2.0f) + 1.0f;
            }
            float f3 = this.j;
            float f4 = this.d;
            if (f3 >= (f2 / 2.0f) + f4) {
                this.j = f4 + (f2 / 2.0f);
            }
        } else if (action == 2) {
            float x2 = (int) motionEvent.getX();
            this.j = x2;
            float f5 = this.h;
            if (x2 <= f5 / 2.0f) {
                this.j = (f5 / 2.0f) + 1.0f;
            }
            float f6 = this.j;
            float f7 = this.d;
            if (f6 >= (f5 / 2.0f) + f7) {
                this.j = f7 + (f5 / 2.0f);
            }
        }
        a();
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this.o);
        }
        invalidate();
        return true;
    }

    public void setCurrentColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setOnColorChangerListener(a aVar) {
        this.a = aVar;
    }

    public ColorBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f166f = R.drawable.icon_color_thumb;
        this.e = c.i(12.0f);
        this.i = c.i(20.0f);
        d(context);
        f();
    }
}
