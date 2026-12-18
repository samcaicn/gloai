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
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.a_.c_.v;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MoveGroup extends View {
    public static int A = 3;
    public static int B = 4;
    public static int C = 5;
    public static int D = 6;
    public static Bitmap E = null;
    public static Bitmap F = null;
    public static Bitmap G = null;
    public static Bitmap H = null;
    public static Bitmap I = null;
    public static Bitmap J = null;
    public static Bitmap K = null;
    public static boolean L = true;
    public static boolean M = false;
    public static int x = 0;
    public static int y = 1;
    public static int z = 2;
    public final Handler a;
    public Runnable b;
    public int c;
    public int d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f185f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Point l;
    public Context m;
    public c n;
    public v o;
    public FrameLayout p;
    public float q;
    public d r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoveGroup moveGroup = MoveGroup.this;
            moveGroup.c = moveGroup.getHeight();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public b(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Vibrator vibrator;
            if (!MoveGroup.this.n(this.a, this.b) || glide.r_.a.n.d.d || (vibrator = (Vibrator) MoveGroup.this.getContext().getSystemService("vibrator")) == null) {
                return;
            }
            vibrator.vibrate(200L);
            MoveGroup.this.performHapticFeedback(0, 2);
            MoveGroup.this.i = true;
            MoveGroup.this.invalidate();
            d dVar = MoveGroup.this.r;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c {
        public RectF a;
        public Rect b;
        public RectF c;
        public RectF d;
        public RectF e;

        /* renamed from: f, reason: collision with root package name */
        public RectF f186f;
        public RectF g;
        public RectF h;
        public Matrix i;
        public Paint k;
        public Paint m;
        public RectF n;
        public RectF o;
        public RectF p;
        public RectF q;
        public RectF r;
        public float j = 0.0f;
        public Paint l = new Paint();
        public float s = 0.0f;
        public float t = 0.0f;

        public c(Context context, int i, int i2) {
            this.k = new Paint();
            this.m = new Paint();
            this.l.setColor(-1);
            this.l.setStyle(Paint.Style.STROKE);
            this.l.setAntiAlias(true);
            this.l.setStrokeWidth(6.0f);
            Paint paint = new Paint();
            this.k = paint;
            paint.setColor(-65536);
            this.k.setAlpha(120);
            Paint paint2 = new Paint();
            this.m = paint2;
            paint2.setColor(-16711936);
            this.m.setAlpha(120);
            if (MoveGroup.F == null) {
                MoveGroup.F = BitmapFactory.decodeResource(context.getResources(), 2131231550);
            }
            if (MoveGroup.G == null) {
                MoveGroup.G = BitmapFactory.decodeResource(context.getResources(), 2131231847);
            }
            if (MoveGroup.E == null) {
                MoveGroup.E = BitmapFactory.decodeResource(context.getResources(), 2131231295);
            }
            if (MoveGroup.H == null) {
                MoveGroup.H = BitmapFactory.decodeResource(context.getResources(), 2131232285);
            }
            if (MoveGroup.I == null) {
                MoveGroup.I = BitmapFactory.decodeResource(context.getResources(), 2131231633);
            }
            if (MoveGroup.J == null) {
                MoveGroup.J = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record);
            }
            if (MoveGroup.K == null) {
                MoveGroup.K = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record_cancel);
            }
        }

        public final void c() {
            RectF rectF = this.h;
            rectF.left -= 10.0f;
            rectF.right += 10.0f;
            rectF.top -= 10.0f;
            rectF.bottom += 10.0f;
        }

        public void d(Canvas canvas) {
            canvas.save();
            canvas.rotate(this.j, this.h.centerX(), this.h.centerY());
            if (MoveGroup.L && !MoveGroup.M && MoveGroup.this.i) {
                canvas.drawRect(this.h, this.l);
                canvas.drawBitmap(MoveGroup.H, this.b, this.f186f, (Paint) null);
            }
            canvas.restore();
        }

        public void e(v vVar) {
            new Rect(0, 0, (int) vVar.c, (int) vVar.d);
            int i = (int) vVar.c;
            int i2 = (int) vVar.d;
            this.a = new RectF((int) vVar.a, (int) vVar.b, r2 + i, r4 + i2);
            Matrix matrix = new Matrix();
            this.i = matrix;
            RectF rectF = this.a;
            matrix.postTranslate(rectF.left, rectF.top);
            Matrix matrix2 = this.i;
            float f2 = i / ((int) vVar.c);
            float f3 = i2 / ((int) vVar.d);
            RectF rectF2 = this.a;
            matrix2.postScale(f2, f3, rectF2.left, rectF2.top);
            MoveGroup.L = true;
            this.h = new RectF(this.a);
            c();
            this.b = new Rect(0, 0, MoveGroup.E.getWidth(), MoveGroup.E.getHeight());
            RectF rectF3 = this.h;
            float f4 = rectF3.left;
            float f5 = rectF3.top;
            this.c = new RectF(f4 - 30.0f, f5 - 30.0f, f4 + 30.0f, f5 + 30.0f);
            RectF rectF4 = this.h;
            float f6 = rectF4.left;
            float f7 = rectF4.bottom;
            this.d = new RectF(f6 - 30.0f, f7 - 30.0f, f6 + 30.0f, f7 + 30.0f);
            RectF rectF5 = this.h;
            float f8 = rectF5.right;
            float f9 = rectF5.top;
            this.e = new RectF(f8 - 30.0f, f9 - 30.0f, f8 + 30.0f, f9 + 30.0f);
            RectF rectF6 = this.h;
            float f10 = rectF6.right;
            float f11 = rectF6.bottom;
            this.f186f = new RectF(f10 - 30.0f, f11 - 30.0f, f10 + 30.0f, f11 + 30.0f);
            RectF rectF7 = this.h;
            float f12 = rectF7.left;
            float f13 = rectF7.bottom;
            this.g = new RectF(f12 - 30.0f, f13 - 30.0f, f12 + 30.0f, f13 + 30.0f);
            this.n = new RectF(this.f186f);
            this.o = new RectF(this.e);
            this.p = new RectF(this.d);
            this.q = new RectF(this.c);
            this.r = new RectF(this.g);
            this.i.postRotate(this.j, this.a.centerX(), this.a.centerY());
            g();
        }

        public void f() {
            this.s = 0.0f;
        }

        public final void g() {
            h(this.n, this.a.centerX(), this.a.centerY(), this.j);
            h(this.q, this.a.centerX(), this.a.centerY(), this.j);
            h(this.o, this.a.centerX(), this.a.centerY(), this.j);
            h(this.p, this.a.centerX(), this.a.centerY(), this.j);
            h(this.r, this.a.centerX(), this.a.centerY(), this.j);
        }

        public void h(RectF rectF, float f2, float f3, float f4) {
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            double d = f4;
            float sin = (float) Math.sin(Math.toRadians(d));
            float cos = (float) Math.cos(Math.toRadians(d));
            float f5 = centerX - f2;
            float f6 = centerY - f3;
            rectF.offset(((f2 + (f5 * cos)) - (f6 * sin)) - centerX, ((f3 + (f6 * cos)) + (f5 * sin)) - centerY);
        }

        public void i(RectF rectF, float f2) {
            float width = rectF.width();
            float height = rectF.height();
            float f3 = ((f2 * width) - width) / 2.0f;
            float f4 = ((f2 * height) - height) / 2.0f;
            rectF.left -= f3;
            rectF.top -= f4;
            rectF.right += f3;
            rectF.bottom += f4;
        }

        public void j(float f2, float f3) {
            float centerX = f2 - this.a.centerX();
            float centerY = f3 - this.a.centerY();
            float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
            if (this.s == 0.0f) {
                this.s = sqrt;
                this.t = sqrt;
            }
            float f4 = sqrt / this.t;
            this.t = sqrt;
            MoveGroup.this.q *= f4;
            MoveGroup.this.p.setScaleX(MoveGroup.this.q);
            MoveGroup.this.p.setScaleY(MoveGroup.this.q);
            this.i.postScale(f4, f4, this.a.centerX(), this.a.centerY());
            i(this.a, f4);
            this.h.set(this.a);
            c();
            l();
            g();
            MoveGroup.this.j = true;
        }

        public void k(float f2, float f3) {
            int i = (int) f2;
            int i2 = (int) f3;
            MoveGroup.this.p.offsetLeftAndRight(i);
            MoveGroup.this.p.offsetTopAndBottom(i2);
            float f4 = i;
            float f5 = i2;
            this.i.postTranslate(f4, f5);
            this.a.offset(f4, f5);
            this.h.offset(f4, f5);
            this.e.offset(f4, f5);
            this.d.offset(f4, f5);
            this.c.offset(f4, f5);
            this.f186f.offset(f4, f5);
            this.g.offset(f4, f5);
            this.n.offset(f4, f5);
            this.o.offset(f4, f5);
            this.p.offset(f4, f5);
            this.q.offset(f4, f5);
            this.r.offset(f4, f5);
            RectF rectF = this.a;
            float width = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.a;
            float height = rectF2.top + (rectF2.height() / 2.0f);
            MoveGroup.this.o.a = width;
            MoveGroup.this.o.b = height;
            MoveGroup.this.j = true;
        }

        public final void l() {
            RectF rectF = this.f186f;
            RectF rectF2 = this.h;
            rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
            RectF rectF3 = this.c;
            RectF rectF4 = this.h;
            rectF3.offsetTo(rectF4.left - 30.0f, rectF4.top - 30.0f);
            RectF rectF5 = this.d;
            RectF rectF6 = this.h;
            rectF5.offsetTo(rectF6.left - 30.0f, rectF6.bottom - 30.0f);
            RectF rectF7 = this.e;
            RectF rectF8 = this.h;
            rectF7.offsetTo(rectF8.right - 30.0f, rectF8.top - 30.0f);
            RectF rectF9 = this.g;
            RectF rectF10 = this.h;
            rectF9.offsetTo(rectF10.left - 30.0f, rectF10.bottom - 30.0f);
            RectF rectF11 = this.n;
            RectF rectF12 = this.h;
            rectF11.offsetTo(rectF12.right - 30.0f, rectF12.bottom - 30.0f);
            RectF rectF13 = this.q;
            RectF rectF14 = this.h;
            rectF13.offsetTo(rectF14.left - 30.0f, rectF14.top - 30.0f);
            RectF rectF15 = this.p;
            RectF rectF16 = this.h;
            rectF15.offsetTo(rectF16.left - 30.0f, rectF16.bottom - 30.0f);
            RectF rectF17 = this.o;
            RectF rectF18 = this.h;
            rectF17.offsetTo(rectF18.right - 30.0f, rectF18.top - 30.0f);
            RectF rectF19 = this.r;
            RectF rectF20 = this.h;
            rectF19.offsetTo(rectF20.left - 30.0f, rectF20.bottom - 30.0f);
        }

        public void m(float f2) {
            MoveGroup.this.p.setRotation(MoveGroup.this.n.j + f2);
            this.j += f2;
            this.i.postRotate(f2, this.a.centerX(), this.a.centerY());
            g();
            MoveGroup.this.j = true;
        }

        public boolean n(float f2, float f3, float f4, float f5) {
            float centerX = this.a.centerX();
            float centerY = this.a.centerY();
            float centerX2 = this.n.centerX();
            float centerY2 = this.n.centerY();
            float f6 = f4 + centerX2;
            float f7 = f5 + centerY2;
            float f8 = centerX2 - centerX;
            float f9 = centerY2 - centerY;
            float f10 = f6 - centerX;
            float f11 = f7 - centerY;
            float sqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
            float sqrt2 = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            float f12 = sqrt2 / sqrt;
            MoveGroup.this.q *= f12;
            MoveGroup.this.p.setScaleX(MoveGroup.this.q);
            MoveGroup.this.p.setScaleY(MoveGroup.this.q);
            this.i.postScale(f12, f12, this.a.centerX(), this.a.centerY());
            i(this.a, f12);
            this.h.set(this.a);
            c();
            l();
            double d = ((f8 * f10) + (f9 * f11)) / (sqrt * sqrt2);
            if (d > 1.0d || d < -1.0d) {
                return false;
            }
            m(((f8 * f11) - (f10 * f9) > 0.0f ? 1 : -1) * ((float) Math.toDegrees(Math.acos(d))));
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a();

        void b(int i, int i2, int[] iArr, float f2, float f3);
    }

    public MoveGroup(@NonNull Context context) {
        this(context, null);
        this.m = context;
    }

    public MoveGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.m = context;
    }

    public MoveGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Handler(Looper.myLooper());
        this.c = 0;
        this.i = false;
        this.j = false;
        this.k = true;
        this.l = new Point(0, 0);
        this.q = 1.0f;
        this.w = true;
        this.m = context;
    }

    public float l(long j) {
        int i = j - this.t > 100 ? 12 : 24;
        this.t = j;
        return i;
    }

    public boolean m(RectF rectF, float f2, float f3) {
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

    public final boolean n(float f2, float f3) {
        this.l.set((int) f2, (int) f3);
        v(this.l, this.n.h.centerX(), this.n.h.centerY(), -this.n.j);
        RectF rectF = this.n.h;
        Point point = this.l;
        return rectF.contains(point.x, point.y);
    }

    public boolean o() {
        return this.i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c cVar = this.n;
        if (cVar != null) {
            cVar.d(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.n == null) {
            return onTouchEvent;
        }
        int action = motionEvent.getAction();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        if (!this.w || (!TextUtils.isEmpty(glide.r_.a.n.d.f375f) && !glide.r_.a.n.d.f375f.equals("前景") && glide.r_.a.n.d.d)) {
            return false;
        }
        int i = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (i == 0) {
            Runnable runnable2 = this.b;
            if (runnable2 != null) {
                this.a.removeCallbacks(runnable2);
                this.b = null;
            }
            b bVar = new b(x2, y2);
            this.b = bVar;
            this.a.removeCallbacks(bVar);
            this.a.postDelayed(this.b, 1000L);
            if (this.n.q.contains(x2, y2)) {
                this.n.f();
            } else if (this.n.o.contains(x2, y2)) {
                this.d = z;
            } else if (this.n.p.contains(x2, y2)) {
                L = true;
                this.d = D;
            } else if (m(this.n.n, x2, y2)) {
                L = true;
                this.d = A;
                this.e = x2;
                this.f185f = y2;
            } else if (this.n.r.contains(x2, y2) && this.k) {
                L = true;
                this.e = x2;
                this.f185f = y2;
                this.d = C;
                invalidate();
            } else {
                if (!n(x2, y2)) {
                    Runnable runnable3 = this.b;
                    if (runnable3 != null) {
                        this.a.removeCallbacks(runnable3);
                    }
                    invalidate();
                    return false;
                }
                L = true;
                this.d = y;
                this.e = x2;
                this.f185f = y2;
                invalidate();
            }
            return true;
        }
        if (i != 1) {
            if (i == 2) {
                if ((Math.abs(x2 - motionEvent.getX()) > 10.0f || Math.abs(y2 - motionEvent.getY()) > 10.0f) && (runnable = this.b) != null) {
                    this.a.removeCallbacks(runnable);
                }
                if (this.i) {
                    int i2 = this.d;
                    if (i2 == y) {
                        this.n.k(x2 - this.e, y2 - this.f185f);
                        invalidate();
                        this.e = x2;
                        this.f185f = y2;
                    } else if (i2 == A) {
                        float f2 = this.e;
                        float f3 = this.f185f;
                        this.n.n(f2, f3, x2 - f2, y2 - f3);
                        invalidate();
                        this.e = x2;
                        this.f185f = y2;
                    } else if (i2 == B) {
                        this.n.j(x2, y2);
                        invalidate();
                    }
                }
                return true;
            }
            if (i != 3) {
                if (i == 5) {
                    Runnable runnable4 = this.b;
                    if (runnable4 != null) {
                        this.a.removeCallbacks(runnable4);
                    }
                    this.d = B;
                    return onTouchEvent;
                }
                if (i != 6) {
                    return onTouchEvent;
                }
            }
        }
        this.d = x;
        this.n.f();
        Runnable runnable5 = this.b;
        if (runnable5 != null) {
            this.a.removeCallbacks(runnable5);
        }
        if (this.j) {
            if (this.r != null && this.i) {
                w();
            }
            this.j = false;
        }
        return false;
    }

    public float p(long j) {
        int i = j - this.u > 100 ? 12 : 24;
        this.u = j;
        return -i;
    }

    public void q() {
        c cVar = this.n;
        if (cVar != null) {
            cVar.k(0.0f, l(System.currentTimeMillis()));
            invalidate();
            w();
        }
    }

    public void r() {
        c cVar = this.n;
        if (cVar != null) {
            cVar.k(p(System.currentTimeMillis()), 0.0f);
            invalidate();
            w();
        }
    }

    public void s() {
        c cVar = this.n;
        if (cVar != null) {
            cVar.k(u(System.currentTimeMillis()), 0.0f);
            invalidate();
            w();
        }
    }

    public void setInit(int i, int i2, FrameLayout frameLayout, float f2, float f3, int[] iArr) {
        this.g = i;
        this.h = i2;
        this.p = frameLayout;
        c cVar = new c(this.m, i, i2);
        this.n = cVar;
        cVar.j = f2;
        this.q = 1.0f;
        v vVar = new v(iArr[0], iArr[1], i, i2);
        this.o = vVar;
        cVar.e(vVar);
        invalidate();
        this.n.j(0.0f, 0.0f);
        this.n.f();
    }

    public void setOnActionListener(d dVar) {
        this.r = dVar;
    }

    public void setShowFrame(boolean z2) {
        this.i = z2;
        invalidate();
    }

    public void setTouchEnable(boolean z2) {
        this.w = z2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.c == 0) {
            post(new a());
        }
    }

    public void t() {
        c cVar = this.n;
        if (cVar != null) {
            cVar.k(0.0f, x(System.currentTimeMillis()));
            invalidate();
            w();
        }
    }

    public float u(long j) {
        int i = j - this.v > 100 ? 12 : 24;
        this.v = j;
        return i;
    }

    public void v(Point point, float f2, float f3, float f4) {
        double d2 = f4;
        float sin = (float) Math.sin(Math.toRadians(d2));
        float cos = (float) Math.cos(Math.toRadians(d2));
        int i = point.x;
        int i2 = point.y;
        point.set((int) ((((i - f2) * cos) + f2) - ((i2 - f3) * sin)), (int) (f3 + ((i2 - f3) * cos) + ((i - f2) * sin)));
    }

    public final void w() {
        d dVar = this.r;
        int i = this.g;
        float f2 = this.q;
        int i2 = this.h;
        c cVar = this.n;
        RectF rectF = cVar.a;
        float f3 = rectF.left;
        float f4 = rectF.top;
        dVar.b((int) (i * f2), (int) (i2 * f2), new int[]{(int) f3, (int) f4, ((int) f3) + ((int) (i * f2)), ((int) f4) + ((int) (i2 * f2))}, cVar.j, f2);
    }

    public float x(long j) {
        int i = j - this.s > 100 ? 12 : 24;
        this.s = j;
        return -i;
    }

    public void y(float f2) {
        float f3 = f2 + 1.0f;
        if (this.n != null) {
            float f4 = this.q * f3;
            this.q = f4;
            this.p.setScaleX(f4);
            this.p.setScaleY(this.q);
            c cVar = this.n;
            cVar.i.postScale(f3, f3, cVar.a.centerX(), this.n.a.centerY());
            c cVar2 = this.n;
            cVar2.i(cVar2.a, f3);
            c cVar3 = this.n;
            cVar3.h.set(cVar3.a);
            this.n.c();
            this.n.l();
            invalidate();
            w();
        }
    }
}
