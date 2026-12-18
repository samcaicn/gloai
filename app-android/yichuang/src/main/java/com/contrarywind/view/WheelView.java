package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.j_.c.b;
import glide.j_.d.c;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class WheelView extends View {
    public static final String[] U = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    public float A;
    public float B;
    public float C;
    public float D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public float M;
    public long N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public float S;
    public boolean T;
    public DividerType a;
    public Context b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f262c;

    /* renamed from: d, reason: collision with root package name */
    public GestureDetector f263d;

    /* renamed from: e, reason: collision with root package name */
    public b f264e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f265f;
    public boolean g;
    public ScheduledExecutorService h;
    public ScheduledFuture<?> i;
    public Paint j;
    public Paint k;
    public Paint l;
    public glide.j_.a.a m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public Typeface t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.f264e.a(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    public void b() {
        ScheduledFuture<?> scheduledFuture = this.i;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.i.cancel(true);
        this.i = null;
    }

    public final String c(Object obj) {
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        if (obj instanceof glide.j_.b.a) {
            return ((glide.j_.b.a) obj).a();
        }
        if (obj instanceof Integer) {
            return d(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    public final String d(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : U[i];
    }

    public final int e(int i) {
        if (i < 0) {
            return e(i + this.m.a());
        }
        return i > this.m.a() + (-1) ? e(i - this.m.a()) : i;
    }

    public int f(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += (int) Math.ceil(r2[i2]);
        }
        return i;
    }

    public final void g(Context context) {
        this.b = context;
        this.f262c = new glide.j_.d.b(this);
        GestureDetector gestureDetector = new GestureDetector(context, new glide.j_.c.a(this));
        this.f263d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.z = true;
        this.D = 0.0f;
        this.E = -1;
        h();
    }

    public final glide.j_.a.a getAdapter() {
        return this.m;
    }

    public final int getCurrentItem() {
        int i;
        glide.j_.a.a aVar = this.m;
        if (aVar == null) {
            return 0;
        }
        if (this.z && ((i = this.F) < 0 || i >= aVar.a())) {
            return Math.max(0, Math.min(Math.abs(Math.abs(this.F) - this.m.a()), this.m.a() - 1));
        }
        return Math.max(0, Math.min(this.F, this.m.a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f262c;
    }

    public int getInitPosition() {
        return this.E;
    }

    public float getItemHeight() {
        return this.s;
    }

    public int getItemsCount() {
        glide.j_.a.a aVar = this.m;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.D;
    }

    public final void h() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(this.u);
        this.j.setAntiAlias(true);
        this.j.setTypeface(this.t);
        this.j.setTextSize(this.o);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTextScaleX(1.1f);
        this.k.setTypeface(this.t);
        this.k.setTextSize(this.o);
        Paint paint3 = new Paint();
        this.l = paint3;
        paint3.setColor(this.w);
        this.l.setAntiAlias(true);
        setLayerType(1, null);
    }

    public void i(boolean z) {
        this.g = z;
    }

    public boolean j() {
        return this.z;
    }

    public final void k() {
        float f2 = this.y;
        if (f2 < 1.0f) {
            this.y = 1.0f;
        } else if (f2 > 4.0f) {
            this.y = 4.0f;
        }
    }

    public final void l() {
        Rect rect = new Rect();
        for (int i = 0; i < this.m.a(); i++) {
            String c2 = c(this.m.getItem(i));
            this.k.getTextBounds(c2, 0, c2.length(), rect);
            int width = rect.width();
            if (width > this.p) {
                this.p = width;
            }
        }
        this.k.getTextBounds("星期", 0, 2, rect);
        int height = rect.height() + 2;
        this.q = height;
        this.s = this.y * height;
    }

    public final void m(String str) {
        String str2;
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.Q = 0;
            return;
        }
        if (i == 5) {
            this.Q = (this.J - rect.width()) - ((int) this.S);
            return;
        }
        if (i != 17) {
            return;
        }
        if (!this.f265f && (str2 = this.n) != null && !str2.equals(BuildConfig.FLAVOR) && this.g) {
            this.Q = (int) ((this.J - rect.width()) * 0.25d);
        } else {
            this.Q = (int) ((this.J - rect.width()) * 0.5d);
        }
    }

    public final void n(String str) {
        String str2;
        Rect rect = new Rect();
        this.j.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.R = 0;
            return;
        }
        if (i == 5) {
            this.R = (this.J - rect.width()) - ((int) this.S);
            return;
        }
        if (i != 17) {
            return;
        }
        if (!this.f265f && (str2 = this.n) != null && !str2.equals(BuildConfig.FLAVOR) && this.g) {
            this.R = (int) ((this.J - rect.width()) * 0.25d);
        } else {
            this.R = (int) ((this.J - rect.width()) * 0.5d);
        }
    }

    public final void o() {
        if (this.f264e != null) {
            postDelayed(new a(), 200L);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f2;
        float f3;
        String c2;
        int i;
        if (this.m == null) {
            return;
        }
        int min = Math.min(Math.max(0, this.E), this.m.a() - 1);
        this.E = min;
        try {
            this.G = min + (((int) (this.D / this.s)) % this.m.a());
        } catch (ArithmeticException unused) {
            Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
        }
        if (!this.z) {
            if (this.G < 0) {
                this.G = 0;
            }
            if (this.G > this.m.a() - 1) {
                this.G = this.m.a() - 1;
            }
        } else {
            if (this.G < 0) {
                this.G = this.m.a() + this.G;
            }
            if (this.G > this.m.a() - 1) {
                this.G -= this.m.a();
            }
        }
        float f4 = this.D % this.s;
        DividerType dividerType = this.a;
        if (dividerType == DividerType.WRAP) {
            if (TextUtils.isEmpty(this.n)) {
                i = (this.J - this.p) / 2;
            } else {
                i = (this.J - this.p) / 4;
            }
            float f5 = i - 12;
            float f6 = f5 <= 0.0f ? 10.0f : f5;
            float f7 = this.J - f6;
            float f8 = this.A;
            float f9 = f6;
            canvas.drawLine(f9, f8, f7, f8, this.l);
            float f10 = this.B;
            canvas.drawLine(f9, f10, f7, f10, this.l);
        } else if (dividerType == DividerType.CIRCLE) {
            this.l.setStyle(Paint.Style.STROKE);
            this.l.setStrokeWidth(this.x);
            if (TextUtils.isEmpty(this.n)) {
                f2 = (this.J - this.p) / 2.0f;
            } else {
                f2 = (this.J - this.p) / 4.0f;
            }
            float f11 = f2 - 12.0f;
            float f12 = f11 > 0.0f ? f11 : 10.0f;
            canvas.drawCircle(this.J / 2.0f, this.I / 2.0f, Math.max((this.J - f12) - f12, this.s) / 1.8f, this.l);
        } else {
            float f13 = this.A;
            canvas.drawLine(0.0f, f13, this.J, f13, this.l);
            float f14 = this.B;
            canvas.drawLine(0.0f, f14, this.J, f14, this.l);
        }
        if (!TextUtils.isEmpty(this.n) && this.g) {
            canvas.drawText(this.n, (this.J - f(this.k, this.n)) - this.S, this.C, this.k);
        }
        int i2 = 0;
        while (true) {
            int i3 = this.H;
            if (i2 >= i3) {
                return;
            }
            int i4 = this.G - ((i3 / 2) - i2);
            boolean z = this.z;
            Object obj = BuildConfig.FLAVOR;
            if (z) {
                obj = this.m.getItem(e(i4));
            } else if (i4 >= 0 && i4 <= this.m.a() - 1) {
                obj = this.m.getItem(i4);
            }
            canvas.save();
            double d2 = ((this.s * i2) - f4) / this.K;
            float f15 = (float) (90.0d - ((d2 / 3.141592653589793d) * 180.0d));
            if (f15 <= 90.0f && f15 >= -90.0f) {
                if (!this.g && !TextUtils.isEmpty(this.n) && !TextUtils.isEmpty(c(obj))) {
                    c2 = c(obj) + this.n;
                } else {
                    c2 = c(obj);
                }
                float pow = (float) Math.pow(Math.abs(f15) / 90.0f, 2.2d);
                q(c2);
                m(c2);
                n(c2);
                f3 = f4;
                float cos = (float) ((this.K - (Math.cos(d2) * this.K)) - ((Math.sin(d2) * this.q) / 2.0d));
                canvas.translate(0.0f, cos);
                float f16 = this.A;
                if (cos <= f16 && this.q + cos >= f16) {
                    canvas.save();
                    canvas.clipRect(0.0f, 0.0f, this.J, this.A - cos);
                    canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                    s(pow, f15);
                    canvas.drawText(c2, this.R, this.q, this.j);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0.0f, this.A - cos, this.J, (int) this.s);
                    canvas.scale(1.0f, ((float) Math.sin(d2)) * 1.0f);
                    canvas.drawText(c2, this.Q, this.q - this.S, this.k);
                    canvas.restore();
                } else {
                    float f17 = this.B;
                    if (cos <= f17 && this.q + cos >= f17) {
                        canvas.save();
                        canvas.clipRect(0.0f, 0.0f, this.J, this.B - cos);
                        canvas.scale(1.0f, ((float) Math.sin(d2)) * 1.0f);
                        canvas.drawText(c2, this.Q, this.q - this.S, this.k);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0.0f, this.B - cos, this.J, (int) this.s);
                        canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                        s(pow, f15);
                        canvas.drawText(c2, this.R, this.q, this.j);
                        canvas.restore();
                    } else {
                        if (cos >= f16) {
                            int i5 = this.q;
                            if (i5 + cos <= f17) {
                                canvas.drawText(c2, this.Q, i5 - this.S, this.k);
                                this.F = this.G - ((this.H / 2) - i2);
                            }
                        }
                        canvas.save();
                        canvas.clipRect(0, 0, this.J, (int) this.s);
                        canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                        s(pow, f15);
                        canvas.drawText(c2, this.R + (this.r * pow), this.q, this.j);
                        canvas.restore();
                        canvas.restore();
                        this.k.setTextSize(this.o);
                    }
                }
                canvas.restore();
                this.k.setTextSize(this.o);
            } else {
                f3 = f4;
                canvas.restore();
            }
            i2++;
            f4 = f3;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.O = i;
        p();
        setMeasuredDimension(this.J, this.I);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = this.f263d.onTouchEvent(motionEvent);
        float f2 = (-this.E) * this.s;
        float a2 = ((this.m.a() - 1) - this.E) * this.s;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.N = System.currentTimeMillis();
            b();
            this.M = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.M - motionEvent.getRawY();
            this.M = motionEvent.getRawY();
            float f3 = this.D + rawY;
            this.D = f3;
            if (!this.z) {
                float f4 = this.s;
                if ((f3 - (f4 * 0.25f) < f2 && rawY < 0.0f) || ((f4 * 0.25f) + f3 > a2 && rawY > 0.0f)) {
                    this.D = f3 - rawY;
                    z = true;
                }
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i = this.K;
            double acos = Math.acos((i - y) / i) * this.K;
            float f5 = this.s;
            this.L = (int) (((((int) ((acos + (f5 / 2.0f)) / f5)) - (this.H / 2)) * f5) - (((this.D % f5) + f5) % f5));
            if (System.currentTimeMillis() - this.N > 120) {
                t(ACTION.DAGGLE);
            } else {
                t(ACTION.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void p() {
        if (this.m == null) {
            return;
        }
        l();
        int i = (int) (this.s * (this.H - 1));
        this.I = (int) ((i * 2) / 3.141592653589793d);
        this.K = (int) (i / 3.141592653589793d);
        this.J = View.MeasureSpec.getSize(this.O);
        int i2 = this.I;
        float f2 = this.s;
        this.A = (i2 - f2) / 2.0f;
        float f3 = (i2 + f2) / 2.0f;
        this.B = f3;
        this.C = (f3 - ((f2 - this.q) / 2.0f)) - this.S;
        if (this.E == -1) {
            if (this.z) {
                this.E = (this.m.a() + 1) / 2;
            } else {
                this.E = 0;
            }
        }
        this.G = this.E;
    }

    public final void q(String str) {
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.o;
        for (int width = rect.width(); width > this.J; width = rect.width()) {
            i--;
            this.k.setTextSize(i);
            this.k.getTextBounds(str, 0, str.length(), rect);
        }
        this.j.setTextSize(i);
    }

    public final void r(float f2) {
        b();
        this.i = this.h.scheduleWithFixedDelay(new glide.j_.d.a(this, f2), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public final void s(float f2, float f3) {
        int i = this.r;
        this.j.setTextSkewX((i > 0 ? 1 : i < 0 ? -1 : 0) * (f3 <= 0.0f ? 1 : -1) * 0.5f * f2);
        this.j.setAlpha(this.T ? (int) (((90.0f - Math.abs(f3)) / 90.0f) * 255.0f) : 255);
    }

    public final void setAdapter(glide.j_.a.a aVar) {
        this.m = aVar;
        p();
        invalidate();
    }

    public void setAlphaGradient(boolean z) {
        this.T = z;
    }

    public final void setCurrentItem(int i) {
        this.F = i;
        this.E = i;
        this.D = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.z = z;
    }

    public void setDividerColor(int i) {
        this.w = i;
        this.l.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.a = dividerType;
    }

    public void setDividerWidth(int i) {
        this.x = i;
        this.l.setStrokeWidth(i);
    }

    public void setGravity(int i) {
        this.P = i;
    }

    public void setIsOptions(boolean z) {
        this.f265f = z;
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.H = i + 2;
    }

    public void setLabel(String str) {
        this.n = str;
    }

    public void setLineSpacingMultiplier(float f2) {
        if (f2 != 0.0f) {
            this.y = f2;
            k();
        }
    }

    public final void setOnItemSelectedListener(b bVar) {
        this.f264e = bVar;
    }

    public void setTextColorCenter(int i) {
        this.v = i;
        this.k.setColor(i);
    }

    public void setTextColorOut(int i) {
        this.u = i;
        this.j.setColor(i);
    }

    public final void setTextSize(float f2) {
        if (f2 > 0.0f) {
            int i = (int) (this.b.getResources().getDisplayMetrics().density * f2);
            this.o = i;
            this.j.setTextSize(i);
            this.k.setTextSize(this.o);
        }
    }

    public void setTextXOffset(int i) {
        this.r = i;
        if (i != 0) {
            this.k.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f2) {
        this.D = f2;
    }

    public final void setTypeface(Typeface typeface) {
        this.t = typeface;
        this.j.setTypeface(typeface);
        this.k.setTypeface(this.t);
    }

    public void t(ACTION action) {
        b();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f2 = this.D;
            float f3 = this.s;
            int i = (int) (((f2 % f3) + f3) % f3);
            this.L = i;
            if (i > f3 / 2.0f) {
                this.L = (int) (f3 - i);
            } else {
                this.L = -i;
            }
        }
        this.i = this.h.scheduleWithFixedDelay(new c(this, this.L), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f265f = false;
        this.g = true;
        this.h = Executors.newSingleThreadScheduledExecutor();
        this.t = Typeface.MONOSPACE;
        this.y = 1.6f;
        this.H = 11;
        this.L = 0;
        this.M = 0.0f;
        this.N = 0L;
        this.P = 17;
        this.Q = 0;
        this.R = 0;
        this.T = false;
        this.o = getResources().getDimensionPixelSize(R.dimen.pickerview_textsize);
        float f2 = getResources().getDisplayMetrics().density;
        if (f2 < 1.0f) {
            this.S = 2.4f;
        } else if (1.0f <= f2 && f2 < 2.0f) {
            this.S = 4.0f;
        } else if (2.0f <= f2 && f2 < 3.0f) {
            this.S = 6.0f;
        } else if (f2 >= 3.0f) {
            this.S = f2 * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.pickerview, 0, 0);
            this.P = obtainStyledAttributes.getInt(R.styleable.pickerview_wheelview_gravity, 17);
            this.u = obtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_textColorOut, -5723992);
            this.v = obtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.w = obtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_dividerColor, -2763307);
            this.x = obtainStyledAttributes.getDimensionPixelSize(R.styleable.pickerview_wheelview_dividerWidth, 2);
            this.o = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.pickerview_wheelview_textSize, this.o);
            this.y = obtainStyledAttributes.getFloat(R.styleable.pickerview_wheelview_lineSpacingMultiplier, this.y);
            obtainStyledAttributes.recycle();
        }
        k();
        g(context);
    }
}
