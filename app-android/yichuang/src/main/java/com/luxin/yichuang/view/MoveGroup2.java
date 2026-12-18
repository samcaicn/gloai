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
import com.luxin.yichuang.template.db.entity.ClockEntity;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.a_.c_.v;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MoveGroup2 extends View {
    public static Bitmap A = null;
    public static Bitmap B = null;
    public static Bitmap C = null;
    public static Bitmap D = null;
    public static Bitmap E = null;
    public static Bitmap F = null;
    public static boolean G = true;
    public static boolean H = false;
    public static int v = 0;
    public static int w = 1;
    public static int x = 3;
    public static int y = 4;
    public static Bitmap z;
    public final Handler a;
    public Runnable b;
    public int c;
    public int d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f187f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Point j;
    public Context k;
    public d l;
    public v m;
    public FrameLayout n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public ClockEntity t;
    public boolean u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MoveGroup2.this.n != null) {
                MoveGroup2 moveGroup2 = MoveGroup2.this;
                moveGroup2.p = moveGroup2.t.getTranslationX();
                MoveGroup2 moveGroup22 = MoveGroup2.this;
                moveGroup22.q = moveGroup22.t.getTranslationY();
                MoveGroup2.this.n.setTranslationX(MoveGroup2.this.p);
                MoveGroup2.this.n.setTranslationY(MoveGroup2.this.q);
                MoveGroup2.this.n.setScaleX(MoveGroup2.this.t.getScaleRet());
                MoveGroup2.this.n.setScaleY(MoveGroup2.this.t.getScaleRet());
                MoveGroup2.this.n.setVisibility(0);
                MoveGroup2.this.l.l(MoveGroup2.this.t.getTranslationX(), MoveGroup2.this.t.getTranslationY());
                MoveGroup2 moveGroup23 = MoveGroup2.this;
                moveGroup23.o = moveGroup23.t.getScaleRet();
                if (MoveGroup2.this.l.a.width() * MoveGroup2.this.o <= 100.0f) {
                    return;
                }
                MoveGroup2.this.n.setScaleX(MoveGroup2.this.o);
                MoveGroup2.this.n.setScaleY(MoveGroup2.this.o);
                MoveGroup2.this.l.e.postScale(MoveGroup2.this.o, MoveGroup2.this.o, MoveGroup2.this.l.a.centerX(), MoveGroup2.this.l.a.centerY());
                MoveGroup2.this.l.j(MoveGroup2.this.l.a, MoveGroup2.this.o);
                MoveGroup2.this.l.d.set(MoveGroup2.this.l.a);
                MoveGroup2.this.l.d();
                MoveGroup2.this.l.m();
                MoveGroup2.this.l.h();
                MoveGroup2.this.invalidate();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoveGroup2 moveGroup2 = MoveGroup2.this;
            moveGroup2.c = moveGroup2.getHeight();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public c(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Vibrator vibrator;
            if (!MoveGroup2.this.s(this.a, this.b) || glide.r_.a.n.d.d || (vibrator = (Vibrator) MoveGroup2.this.getContext().getSystemService("vibrator")) == null) {
                return;
            }
            vibrator.vibrate(200L);
            MoveGroup2.this.performHapticFeedback(0, 2);
            MoveGroup2.this.g = true;
            MoveGroup2.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d {
        public RectF a;
        public Rect b;
        public RectF c;
        public RectF d;
        public Matrix e;
        public Paint g;
        public Paint i;
        public RectF j;

        /* renamed from: f, reason: collision with root package name */
        public float f188f = 0.0f;
        public Paint h = new Paint();
        public float k = 0.0f;
        public float l = 0.0f;

        public d(Context context, int i, int i2) {
            this.g = new Paint();
            this.i = new Paint();
            this.h.setColor(-1);
            this.h.setStyle(Paint.Style.STROKE);
            this.h.setAntiAlias(true);
            this.h.setStrokeWidth(6.0f);
            Paint paint = new Paint();
            this.g = paint;
            paint.setColor(-65536);
            this.g.setAlpha(120);
            Paint paint2 = new Paint();
            this.i = paint2;
            paint2.setColor(-16711936);
            this.i.setAlpha(120);
            if (MoveGroup2.A == null) {
                MoveGroup2.A = BitmapFactory.decodeResource(context.getResources(), 2131231550);
            }
            if (MoveGroup2.B == null) {
                MoveGroup2.B = BitmapFactory.decodeResource(context.getResources(), 2131231847);
            }
            if (MoveGroup2.z == null) {
                MoveGroup2.z = BitmapFactory.decodeResource(context.getResources(), 2131231295);
            }
            if (MoveGroup2.C == null) {
                MoveGroup2.C = BitmapFactory.decodeResource(context.getResources(), 2131232285);
            }
            if (MoveGroup2.D == null) {
                MoveGroup2.D = BitmapFactory.decodeResource(context.getResources(), 2131231633);
            }
            if (MoveGroup2.E == null) {
                MoveGroup2.E = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record);
            }
            if (MoveGroup2.F == null) {
                MoveGroup2.F = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record_cancel);
            }
        }

        public final void d() {
            RectF rectF = this.d;
            rectF.left -= 10.0f;
            rectF.right += 10.0f;
            rectF.top -= 10.0f;
            rectF.bottom += 10.0f;
        }

        public void e(Canvas canvas) {
            canvas.save();
            canvas.rotate(this.f188f, this.d.centerX(), this.d.centerY());
            if (MoveGroup2.G && !MoveGroup2.H && MoveGroup2.this.g) {
                canvas.drawRect(this.d, this.h);
                canvas.drawBitmap(MoveGroup2.C, this.b, this.c, (Paint) null);
            }
            canvas.restore();
        }

        public void f(v vVar) {
            int i = (int) vVar.c;
            int i2 = (int) vVar.d;
            this.a = new RectF((int) vVar.a, (int) vVar.b, r2 + i, r3 + i2);
            Matrix matrix = new Matrix();
            this.e = matrix;
            RectF rectF = this.a;
            matrix.postTranslate(rectF.left, rectF.top);
            Matrix matrix2 = this.e;
            float f2 = i / ((int) vVar.c);
            float f3 = i2 / ((int) vVar.d);
            RectF rectF2 = this.a;
            matrix2.postScale(f2, f3, rectF2.left, rectF2.top);
            MoveGroup2.G = true;
            this.d = new RectF(this.a);
            d();
            this.b = new Rect(0, 0, MoveGroup2.z.getWidth(), MoveGroup2.z.getHeight());
            RectF rectF3 = this.d;
            float f4 = rectF3.right;
            float f5 = rectF3.bottom;
            this.c = new RectF(f4 - 30.0f, f5 - 30.0f, f4 + 30.0f, f5 + 30.0f);
            this.j = new RectF(this.c);
            this.e.postRotate(this.f188f, this.a.centerX(), this.a.centerY());
            h();
        }

        public void g() {
            this.k = 0.0f;
        }

        public final void h() {
            i(this.j, this.a.centerX(), this.a.centerY(), this.f188f);
        }

        public void i(RectF rectF, float f2, float f3, float f4) {
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            double d = f4;
            float sin = (float) Math.sin(Math.toRadians(d));
            float cos = (float) Math.cos(Math.toRadians(d));
            float f5 = centerX - f2;
            float f6 = centerY - f3;
            rectF.offset(((f2 + (f5 * cos)) - (f6 * sin)) - centerX, ((f3 + (f6 * cos)) + (f5 * sin)) - centerY);
        }

        public void j(RectF rectF, float f2) {
            float width = rectF.width();
            float height = rectF.height();
            float f3 = ((f2 * width) - width) / 2.0f;
            float f4 = ((f2 * height) - height) / 2.0f;
            rectF.left -= f3;
            rectF.top -= f4;
            rectF.right += f3;
            rectF.bottom += f4;
        }

        public void k(float f2, float f3) {
            float centerX = f2 - this.a.centerX();
            float centerY = f3 - this.a.centerY();
            float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
            if (this.k == 0.0f) {
                this.k = sqrt;
                this.l = sqrt;
            }
            float f4 = sqrt / this.l;
            if (this.a.width() * f4 <= 100.0f) {
                return;
            }
            this.l = sqrt;
            MoveGroup2.this.o *= f4;
            MoveGroup2.this.n.setScaleX(MoveGroup2.this.o);
            MoveGroup2.this.n.setScaleY(MoveGroup2.this.o);
            this.e.postScale(f4, f4, this.a.centerX(), this.a.centerY());
            j(this.a, f4);
            this.d.set(this.a);
            d();
            m();
            h();
            MoveGroup2.this.h = true;
        }

        public void l(float f2, float f3) {
            this.e.postTranslate(f2, f3);
            this.a.offset(f2, f3);
            this.d.offset(f2, f3);
            this.c.offset(f2, f3);
            this.j.offset(f2, f3);
            RectF rectF = this.a;
            float width = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.a;
            float height = rectF2.top + (rectF2.height() / 2.0f);
            MoveGroup2.this.m.a = width;
            MoveGroup2.this.m.b = height;
            MoveGroup2.this.h = true;
        }

        public final void m() {
            RectF rectF = this.c;
            RectF rectF2 = this.d;
            rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
            RectF rectF3 = this.j;
            RectF rectF4 = this.d;
            rectF3.offsetTo(rectF4.right - 30.0f, rectF4.bottom - 30.0f);
        }

        public boolean n(float f2, float f3) {
            float centerX = this.a.centerX();
            float centerY = this.a.centerY();
            float centerX2 = this.j.centerX();
            float centerY2 = this.j.centerY();
            float f4 = f2 + centerX2;
            float f5 = f3 + centerY2;
            float f6 = centerX2 - centerX;
            float f7 = centerY2 - centerY;
            float f8 = f4 - centerX;
            float f9 = f5 - centerY;
            float sqrt = ((float) Math.sqrt((f8 * f8) + (f9 * f9))) / ((float) Math.sqrt((f6 * f6) + (f7 * f7)));
            if (this.a.width() * sqrt <= 100.0f) {
                return false;
            }
            MoveGroup2.this.o *= sqrt;
            MoveGroup2.this.n.setScaleX(MoveGroup2.this.o);
            MoveGroup2.this.n.setScaleY(MoveGroup2.this.o);
            this.e.postScale(sqrt, sqrt, this.a.centerX(), this.a.centerY());
            j(this.a, sqrt);
            this.d.set(this.a);
            d();
            m();
            MoveGroup2.this.h = true;
            return true;
        }
    }

    public MoveGroup2(@NonNull Context context) {
        this(context, null);
        this.k = context;
    }

    public MoveGroup2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.k = context;
    }

    public MoveGroup2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Handler(Looper.myLooper());
        this.c = 0;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = new Point(0, 0);
        this.o = 1.0f;
        this.u = true;
        this.k = context;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d dVar = this.l;
        if (dVar != null) {
            dVar.e(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        this.i = onTouchEvent;
        if (this.l == null) {
            return onTouchEvent;
        }
        int action = motionEvent.getAction();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        if (!this.u || (!TextUtils.isEmpty(glide.r_.a.n.d.f375f) && !glide.r_.a.n.d.f375f.equals("前景") && glide.r_.a.n.d.d)) {
            return false;
        }
        int i = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (i == 0) {
            Runnable runnable2 = this.b;
            if (runnable2 != null) {
                this.a.removeCallbacks(runnable2);
                this.b = null;
            }
            c cVar = new c(x2, y2);
            this.b = cVar;
            this.a.removeCallbacks(cVar);
            this.a.postDelayed(this.b, 1000L);
            if (r(this.l.j, x2, y2)) {
                this.i = true;
                G = true;
                this.d = x;
                this.e = x2;
                this.f187f = y2;
            } else {
                if (!s(x2, y2)) {
                    Runnable runnable3 = this.b;
                    if (runnable3 != null) {
                        this.a.removeCallbacks(runnable3);
                    }
                    this.i = false;
                    this.g = false;
                    invalidate();
                    return false;
                }
                this.i = true;
                G = true;
                this.d = w;
                this.e = x2;
                this.f187f = y2;
                invalidate();
                this.r = motionEvent.getRawX();
                this.s = motionEvent.getRawY();
            }
            return true;
        }
        if (i != 1) {
            if (i == 2) {
                if ((Math.abs(x2 - motionEvent.getX()) > 10.0f || Math.abs(y2 - motionEvent.getY()) > 10.0f) && (runnable = this.b) != null) {
                    this.a.removeCallbacks(runnable);
                }
                this.i = true;
                int i2 = this.d;
                if (i2 == w) {
                    this.l.l(x2 - this.e, y2 - this.f187f);
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    float f2 = (rawX - this.r) + this.p;
                    float f3 = (rawY - this.s) + this.q;
                    if (f2 != 0.0f) {
                        this.n.setTranslationX(f2);
                    }
                    if (f3 != 0.0f) {
                        this.n.setTranslationY(f3);
                    }
                    invalidate();
                    this.e = x2;
                    this.f187f = y2;
                } else if (i2 == x) {
                    this.l.n(x2 - this.e, y2 - this.f187f);
                    invalidate();
                    this.e = x2;
                    this.f187f = y2;
                } else if (i2 == y) {
                    this.l.k(x2, y2);
                    invalidate();
                }
                return true;
            }
            if (i != 3) {
                if (i == 5) {
                    Runnable runnable4 = this.b;
                    if (runnable4 != null) {
                        this.a.removeCallbacks(runnable4);
                    }
                    this.d = y;
                    return onTouchEvent;
                }
                if (i != 6) {
                    return onTouchEvent;
                }
            }
        }
        this.i = false;
        this.d = v;
        this.p = this.n.getTranslationX();
        this.q = this.n.getTranslationY();
        this.l.g();
        Runnable runnable5 = this.b;
        if (runnable5 != null) {
            this.a.removeCallbacks(runnable5);
        }
        if (this.h) {
            ClockEntity clockEntity = this.t;
            if (clockEntity != null) {
                clockEntity.setScaleRet(this.o);
                this.t.setTranslationX(this.p);
                this.t.setTranslationY(this.q);
                glide.r_.a.n.g.b.d().i(this.t);
            }
            this.h = false;
        }
        glide.w_.a.m.a.b("aaae", "upDx:" + this.p);
        glide.w_.a.m.a.b("aaae", "upDy:" + this.q);
        return false;
    }

    public void q() {
        this.g = false;
        invalidate();
    }

    public boolean r(RectF rectF, float f2, float f3) {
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

    public final boolean s(float f2, float f3) {
        this.j.set((int) f2, (int) f3);
        v(this.j, this.l.d.centerX(), this.l.d.centerY(), -this.l.f188f);
        RectF rectF = this.l.d;
        Point point = this.j;
        return rectF.contains(point.x, point.y);
    }

    public void setClockBean(ClockEntity clockEntity) {
        this.g = false;
        invalidate();
        ClockEntity h = glide.r_.a.n.g.b.d().h("共用位置缩放大小");
        if (h != null) {
            this.t = h;
        } else {
            this.t = clockEntity;
        }
        post(new a());
    }

    public void setInit(int i, int i2, FrameLayout frameLayout, float f2, int[] iArr) {
        this.n = frameLayout;
        d dVar = new d(this.k, i, i2);
        this.l = dVar;
        dVar.f188f = f2;
        this.o = 1.0f;
        v vVar = new v(iArr[0], iArr[1], i, i2);
        this.m = vVar;
        dVar.f(vVar);
        invalidate();
        this.l.k(0.0f, 0.0f);
        this.l.g();
    }

    public void setShowFrame(boolean z2) {
        this.g = z2;
        invalidate();
    }

    public void setTouchEnable(boolean z2) {
        this.u = z2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.c == 0) {
            post(new b());
        }
    }

    public boolean t() {
        return this.i;
    }

    public boolean u() {
        return this.g;
    }

    public void v(Point point, float f2, float f3, float f4) {
        double d2 = f4;
        float sin = (float) Math.sin(Math.toRadians(d2));
        float cos = (float) Math.cos(Math.toRadians(d2));
        int i = point.x;
        int i2 = point.y;
        point.set((int) ((((i - f2) * cos) + f2) - ((i2 - f3) * sin)), (int) (f3 + ((i2 - f3) * cos) + ((i - f2) * sin)));
    }
}
