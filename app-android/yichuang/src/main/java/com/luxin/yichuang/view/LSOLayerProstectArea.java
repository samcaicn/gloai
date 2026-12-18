package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOLayerProstectArea extends View {
    public static int A = 4;
    public static int x = 0;
    public static int y = 1;
    public static int z = 3;
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public Rect d;
    public RectF e;

    /* renamed from: f, reason: collision with root package name */
    public RectF f183f;
    public RectF g;
    public RectF h;
    public RectF i;
    public RectF j;
    public RectF k;
    public Paint l;
    public Paint m;
    public int n;
    public float o;
    public float p;
    public Point q;
    public Matrix r;
    public RectF s;
    public float t;
    public float u;
    public a v;
    public String w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();

        void delete();
    }

    public LSOLayerProstectArea(Context context) {
        super(context);
        this.l = new Paint();
        this.m = new Paint();
        this.q = new Point(0, 0);
        this.t = 0.0f;
        this.u = 0.0f;
        this.w = "绿色物品展示区";
        f(context);
    }

    public LSOLayerProstectArea(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Paint();
        this.m = new Paint();
        this.q = new Point(0, 0);
        this.t = 0.0f;
        this.u = 0.0f;
        this.w = "绿色物品展示区";
        f(context);
    }

    public LSOLayerProstectArea(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new Paint();
        this.m = new Paint();
        this.q = new Point(0, 0);
        this.t = 0.0f;
        this.u = 0.0f;
        this.w = "绿色物品展示区";
        f(context);
    }

    public static void i(Point point, float f2, float f3, float f4) {
        double d = f4;
        float sin = (float) Math.sin(Math.toRadians(d));
        float cos = (float) Math.cos(Math.toRadians(d));
        int i = point.x;
        int i2 = point.y;
        point.set((int) ((((i - f2) * cos) + f2) - ((i2 - f3) * sin)), (int) (f3 + ((i2 - f3) * cos) + ((i - f2) * sin)));
    }

    public final void a() {
        RectF rectF = this.k;
        rectF.left -= 10.0f;
        rectF.right += 10.0f;
        rectF.top -= 10.0f;
        rectF.bottom += 10.0f;
    }

    public final boolean b(RectF rectF, float f2, float f3) {
        float f4 = rectF.left;
        float f5 = rectF.right;
        if (f4 < f5) {
            float f6 = rectF.top;
            float f7 = rectF.bottom;
            if (f6 < f7 && f2 >= f4 - 10.0f && f2 < f5 + 10.0f && f3 >= f6 - 10.0f && f3 < f7 + 10.0f) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        a aVar = this.v;
        if (aVar != null) {
            aVar.delete();
        }
    }

    public final boolean d(float f2, float f3) {
        this.q.set((int) f2, (int) f3);
        i(this.q, this.k.centerX(), this.k.centerY(), 0.0f);
        RectF rectF = this.k;
        Point point = this.q;
        return rectF.contains(point.x, point.y);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        canvas.drawRect(this.k, this.l);
        canvas.drawBitmap(this.a, this.d, this.g, (Paint) null);
        canvas.drawBitmap(this.b, this.d, this.e, (Paint) null);
        canvas.drawBitmap(this.c, this.d, this.f183f, (Paint) null);
        canvas.drawText(this.w, this.k.centerX(), (this.k.centerY() - ((this.m.getFontMetrics().bottom - this.m.getFontMetrics().top) / 2.0f)) - this.m.getFontMetrics().top, this.m);
    }

    public void e() {
        RectF rectF = this.k;
        float f2 = rectF.right;
        float f3 = rectF.left;
        float f4 = rectF.bottom;
        float f5 = rectF.top;
        float f6 = (int) (f2 - f3);
        float f7 = (int) (f4 - f5);
        this.s = new RectF(f3, f5, f3 + f6, f5 + f7);
        Matrix matrix = new Matrix();
        this.r = matrix;
        RectF rectF2 = this.s;
        matrix.postTranslate(rectF2.left, rectF2.top);
        RectF rectF3 = this.s;
        this.r.postScale(f6 / ((int) this.k.width()), f7 / ((int) this.k.height()), rectF3.left, rectF3.top);
        this.d = new Rect(0, 0, this.b.getWidth(), this.b.getHeight());
        RectF rectF4 = this.k;
        float f8 = rectF4.left;
        float f9 = rectF4.top;
        this.g = new RectF(f8 - 30.0f, f9 - 30.0f, f8 + 30.0f, f9 + 30.0f);
        RectF rectF5 = this.k;
        float f10 = rectF5.right;
        float f11 = rectF5.top;
        this.e = new RectF(f10 - 30.0f, f11 - 30.0f, f10 + 30.0f, f11 + 30.0f);
        RectF rectF6 = this.k;
        float f12 = rectF6.right;
        float f13 = rectF6.bottom;
        this.f183f = new RectF(f12 - 30.0f, f13 - 30.0f, f12 + 30.0f, f13 + 30.0f);
        this.j = new RectF(this.f183f);
        this.i = new RectF(this.e);
        this.h = new RectF(this.g);
    }

    public final void f(Context context) {
        this.l.setColor(-1);
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setAntiAlias(true);
        this.l.setStrokeWidth(6.0f);
        this.m.setColor(-1);
        this.m.setAntiAlias(true);
        this.m.setTextSize(60.0f);
        this.m.setTextAlign(Paint.Align.CENTER);
        if (this.a == null) {
            this.a = BitmapFactory.decodeResource(context.getResources(), 2131231550);
        }
        if (this.b == null) {
            this.b = BitmapFactory.decodeResource(context.getResources(), 2131231295);
        }
        if (this.c == null) {
            this.c = BitmapFactory.decodeResource(context.getResources(), 2131232285);
        }
        this.k = new RectF(c.y() / 4, c.x() / 4, (c.y() / 4) * 3, (c.x() / 4) * 3);
        e();
    }

    public final void g() {
        a aVar = this.v;
        if (aVar != null) {
            aVar.a();
        }
    }

    public RectF getareaBox() {
        return this.k;
    }

    public final void h() {
        this.t = 0.0f;
    }

    public final void j(RectF rectF, float f2) {
        float width = rectF.width();
        float height = rectF.height();
        float f3 = ((f2 * width) - width) / 2.0f;
        float f4 = ((f2 * height) - height) / 2.0f;
        float f5 = rectF.left - f3;
        rectF.left = f5;
        float f6 = rectF.top - f4;
        rectF.top = f6;
        float f7 = rectF.right + f3;
        rectF.right = f7;
        rectF.bottom += f4;
        if (f5 < 15.0f) {
            rectF.left = 15.0f;
        }
        if (f6 < 15.0f) {
            rectF.top = 15.0f;
        }
        if (f7 > getWidth() - 15) {
            rectF.right = getWidth() - 15;
        }
        if (rectF.bottom > getHeight() - 15) {
            rectF.bottom = getHeight() - 15;
        }
    }

    public final void k(float f2, float f3) {
        float centerX = f2 - this.s.centerX();
        float centerY = f3 - this.s.centerY();
        float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
        if (this.t == 0.0f) {
            this.t = sqrt;
            this.u = sqrt;
        }
        float f4 = sqrt / this.u;
        float width = this.s.width() * f4;
        float height = this.s.height() * f4;
        Rect rect = new Rect();
        Paint paint = this.m;
        String str = this.w;
        paint.getTextBounds(str, 0, str.length(), rect);
        if (width > rect.width() && height > getHeight() / 12.0f) {
            this.u = sqrt;
            this.r.postScale(f4, f4, this.s.centerX(), this.s.centerY());
            j(this.s, f4);
            this.k.set(this.s);
            a();
            m();
        }
    }

    public final void l(float f2, float f3) {
        this.r.postTranslate(f2, f3);
        this.s.offset(f2, f3);
        this.k.offset(f2, f3);
        this.e.offset(f2, f3);
        this.f183f.offset(f2, f3);
        this.g.offset(f2, f3);
        this.j.offset(f2, f3);
        this.i.offset(f2, f3);
        this.h.offset(f2, f3);
    }

    public final void m() {
        RectF rectF = this.f183f;
        RectF rectF2 = this.k;
        rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
        RectF rectF3 = this.e;
        RectF rectF4 = this.k;
        rectF3.offsetTo(rectF4.right - 30.0f, rectF4.top - 30.0f);
        RectF rectF5 = this.g;
        RectF rectF6 = this.k;
        rectF5.offsetTo(rectF6.left - 30.0f, rectF6.top - 30.0f);
    }

    public final void n(float f2, float f3) {
        RectF rectF = this.s;
        RectF rectF2 = this.k;
        float f4 = rectF2.left - f2;
        rectF.left = f4;
        float f5 = rectF2.top - f3;
        rectF.top = f5;
        float f6 = rectF2.right + f2;
        rectF.right = f6;
        rectF.bottom = rectF2.bottom + f3;
        if (f4 < 0.0f) {
            rectF.left = 0.0f;
        }
        if (f5 < 0.0f) {
            rectF.top = 0.0f;
        }
        if (f6 > getWidth()) {
            this.s.right = getWidth();
        }
        if (this.s.bottom > getHeight()) {
            this.s.bottom = getHeight();
        }
        float centerX = f2 - this.s.centerX();
        float centerY = f3 - this.s.centerY();
        float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
        if (this.t == 0.0f) {
            this.t = sqrt;
            this.u = sqrt;
        }
        float f7 = sqrt / this.u;
        float width = this.s.width() * f7;
        float height = this.s.height() * f7;
        Rect rect = new Rect();
        Paint paint = this.m;
        String str = this.w;
        paint.getTextBounds(str, 0, str.length(), rect);
        if (width > rect.width() && height > getHeight() / 12.0f) {
            this.k.set(this.s);
            RectF rectF3 = this.k;
            float f8 = rectF3.left;
            float f9 = rectF3.top;
            this.g = new RectF(f8 - 30.0f, f9 - 30.0f, f8 + 30.0f, f9 + 30.0f);
            RectF rectF4 = this.k;
            float f10 = rectF4.right;
            float f11 = rectF4.top;
            this.e = new RectF(f10 - 30.0f, f11 - 30.0f, f10 + 30.0f, f11 + 30.0f);
            RectF rectF5 = this.k;
            float f12 = rectF5.right;
            float f13 = rectF5.bottom;
            this.f183f = new RectF(f12 - 30.0f, f13 - 30.0f, f12 + 30.0f, f13 + 30.0f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        int i = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.n;
                    if (i2 == y) {
                        l(x2 - this.o, y2 - this.p);
                        invalidate();
                        this.o = x2;
                        this.p = y2;
                    } else if (i2 == z) {
                        n(x2 - this.o, y2 - this.p);
                        invalidate();
                        this.o = x2;
                        this.p = y2;
                    } else if (i2 == A) {
                        k(x2, y2);
                        invalidate();
                    }
                } else if (i != 3) {
                    if (i == 5) {
                        this.n = A;
                        return onTouchEvent;
                    }
                    if (i != 6) {
                        return onTouchEvent;
                    }
                }
            }
            h();
            int i3 = this.n;
            if (i3 == A || i3 == z || i3 == y) {
                g();
            }
            this.n = x;
            return false;
        }
        if (this.e.contains(x2, y2)) {
            c();
            return onTouchEvent;
        }
        if (b(this.f183f, x2, y2)) {
            this.n = z;
            this.o = x2;
            this.p = y2;
        } else {
            if (!d(x2, y2)) {
                setVisibility(8);
                return onTouchEvent;
            }
            this.n = y;
            this.o = x2;
            this.p = y2;
            invalidate();
        }
        return true;
    }

    public void setAreaBox(RectF rectF) {
        if (rectF != null) {
            this.k = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
            e();
        }
    }

    public void setOnLayerTouchListener(a aVar) {
        this.v = aVar;
    }
}
