package com.luxin.yichuang.view.langsong;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.six.common.base.BaseActivity;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StartShootView extends View {
    public int A;
    public ValueAnimator B;
    public ValueAnimator C;
    public ValueAnimator D;
    public ValueAnimator E;
    public int F;
    public int G;
    public Timer H;
    public Runnable I;
    public Runnable J;
    public Runnable K;
    public int L;
    public int M;
    public long N;
    public boolean O;
    public j P;
    public int a;
    public int b;
    public int c;
    public Paint d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f243f;
    public RectF g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public RectF n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public boolean y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StartShootView.this.P != null) {
                StartShootView.this.P.onStart();
            }
            StartShootView startShootView = StartShootView.this;
            startShootView.O = true;
            startShootView.B.start();
            StartShootView.this.y = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator valueAnimator = StartShootView.this.E;
            if (valueAnimator != null) {
                valueAnimator.reverse();
                StartShootView.this.z = true;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ BaseActivity a;

        public c(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StartShootView.this.P != null) {
                StartShootView.this.P.onStart();
            }
            StartShootView.this.B.start();
            StartShootView startShootView = StartShootView.this;
            startShootView.y = true;
            if (startShootView.H != null) {
                StartShootView.this.H.cancel();
                StartShootView.this.H = null;
            }
            this.a.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TimerTask {
        public final /* synthetic */ BaseActivity a;
        public final /* synthetic */ int[] b;

        public d(StartShootView startShootView, BaseActivity baseActivity, int[] iArr) {
            this.a = baseActivity;
            this.b = iArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.C(this.b[0] + "S后开始录制");
            int[] iArr = this.b;
            iArr[0] = iArr[0] + (-1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ BaseActivity a;

        public e(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StartShootView.this.P != null) {
                StartShootView.this.P.a();
            }
            if (StartShootView.this.H != null) {
                StartShootView.this.H.cancel();
                StartShootView.this.H = null;
            }
            this.a.o();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TimerTask {
        public final /* synthetic */ BaseActivity a;
        public final /* synthetic */ int[] b;

        public f(StartShootView startShootView, BaseActivity baseActivity, int[] iArr) {
            this.a = baseActivity;
            this.b = iArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.C(this.b[0] + "S后开始拍摄");
            int[] iArr = this.b;
            iArr[0] = iArr[0] + (-1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {
        public g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            StartShootView.this.k = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            StartShootView.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Animator.AnimatorListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                StartShootView startShootView = StartShootView.this;
                startShootView.n.left = startShootView.t + ((Float) valueAnimator.getAnimatedValue()).floatValue();
                StartShootView startShootView2 = StartShootView.this;
                startShootView2.n.top = startShootView2.u + ((Float) valueAnimator.getAnimatedValue()).floatValue();
                StartShootView startShootView3 = StartShootView.this;
                startShootView3.n.right = startShootView3.v - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                StartShootView startShootView4 = StartShootView.this;
                startShootView4.n.bottom = startShootView4.w - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                StartShootView startShootView5 = StartShootView.this;
                int i = startShootView5.o;
                float f2 = i - startShootView5.p;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                StartShootView startShootView6 = StartShootView.this;
                startShootView5.q = i - ((int) (f2 * (floatValue / startShootView6.x)));
                startShootView6.invalidate();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements ValueAnimator.AnimatorUpdateListener {
            public b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                StartShootView.this.k = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                StartShootView.this.invalidate();
            }
        }

        public h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            StartShootView startShootView = StartShootView.this;
            startShootView.C = ValueAnimator.ofInt(((Integer) startShootView.B.getAnimatedValue()).intValue(), StartShootView.this.h);
            StartShootView.this.C.setDuration(500L);
            StartShootView.this.C.addUpdateListener(new b());
            StartShootView.this.C.start();
            StartShootView.this.D.reverse();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            StartShootView startShootView = StartShootView.this;
            startShootView.D = ValueAnimator.ofFloat(0.0f, startShootView.x);
            StartShootView.this.D.setDuration(500L);
            StartShootView.this.D.addUpdateListener(new a());
            StartShootView.this.D.start();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements ValueAnimator.AnimatorUpdateListener {
        public i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            StartShootView.this.l = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            StartShootView.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface j {
        void a();

        void b();

        void onStart();
    }

    public StartShootView(Context context) {
        super(context);
        this.c = 35;
        this.d = new Paint(1);
        this.g = new RectF();
        this.h = 25;
        this.i = 50;
        this.j = -1711854764;
        this.k = 0;
        this.l = -578732;
        this.m = -1;
        this.n = new RectF();
        this.p = 10;
        this.y = false;
        this.z = false;
        this.A = 1;
        this.I = new a();
        this.J = new b();
        this.O = false;
    }

    public final void d() {
        ValueAnimator ofInt = ValueAnimator.ofInt(this.h, this.i);
        this.B = ofInt;
        ofInt.setDuration(1000L);
        this.B.setRepeatCount(-1);
        this.B.setRepeatMode(2);
        this.B.addUpdateListener(new g());
        this.B.addListener(new h());
        if (Build.VERSION.SDK_INT >= 21) {
            ValueAnimator ofArgb = ValueAnimator.ofArgb(this.m, 1308622847);
            this.E = ofArgb;
            ofArgb.setDuration(150L);
            this.E.addUpdateListener(new i());
        }
    }

    public final boolean e(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public int getCurrentType() {
        return this.A;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.I);
        removeCallbacks(this.J);
        removeCallbacks(this.K);
        Timer timer = this.H;
        if (timer != null) {
            timer.cancel();
            this.H = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    @RequiresApi(api = 21)
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setLayerType(1, null);
        this.d.reset();
        this.d.setAntiAlias(true);
        if (this.g.isEmpty()) {
            RectF rectF = this.g;
            rectF.left = 20.0f;
            rectF.top = 20.0f;
            rectF.right = getMeasuredWidth() - 20;
            this.g.bottom = getMeasuredHeight() - 20;
            this.a = getMeasuredWidth() / 2;
            this.b = getMeasuredHeight() / 2;
            this.e = this.a - 20;
            RectF rectF2 = this.n;
            RectF rectF3 = this.g;
            float f2 = rectF3.left;
            int i2 = this.c;
            rectF2.left = f2 + i2;
            rectF2.top = rectF3.top + i2;
            rectF2.right = rectF3.right - i2;
            rectF2.bottom = rectF3.bottom - i2;
            this.q = (int) rectF2.width();
            this.o = (int) this.n.width();
            RectF rectF4 = this.n;
            float f3 = rectF4.left;
            this.t = f3;
            this.u = rectF4.top;
            this.v = rectF4.right;
            this.w = rectF4.bottom;
            float f4 = this.a - this.r;
            this.s = f4;
            this.x = Math.abs(f3 - f4);
        }
        this.f243f = this.e - this.k;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setColor(this.j);
        canvas.drawCircle(this.a, this.b, this.e, this.d);
        this.d.setColor(0);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.d.setColor(this.j);
        canvas.drawCircle(this.a, this.b, this.f243f, this.d);
        canvas.restoreToCount(saveLayer);
        this.d.setXfermode(null);
        this.d.setColor(this.l);
        this.d.setStyle(Paint.Style.FILL);
        RectF rectF5 = this.n;
        int i3 = this.q;
        canvas.drawRoundRect(rectF5, i3, i3, this.d);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int y = (int) (f.w.a.m.c.y() * 0.3f);
        setMeasuredDimension(y, y);
        float f2 = y;
        int i4 = (int) (0.1f * f2);
        this.h = i4;
        this.i = (int) (0.14f * f2);
        this.c = (int) (f2 * 0.13f);
        this.r = i4;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d();
        this.k = this.h;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.L = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.M = y;
            if (this.g.contains(this.L, y)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.N = System.currentTimeMillis();
                if (e(this.A)) {
                    postDelayed(this.I, ViewConfiguration.getLongPressTimeout());
                } else if (this.A == 0 && (valueAnimator = this.E) != null) {
                    valueAnimator.start();
                    postDelayed(this.J, ViewConfiguration.getLongPressTimeout());
                }
            }
        } else if (action == 1) {
            if (!this.O && e(this.A)) {
                removeCallbacks(this.I);
            }
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            BaseActivity baseActivity = (BaseActivity) f.w.a.b.c.i().j();
            if (System.currentTimeMillis() - this.N < 200 && this.g.contains(x, y2)) {
                if (e(this.A)) {
                    ValueAnimator valueAnimator3 = this.C;
                    if ((valueAnimator3 == null || !valueAnimator3.isRunning()) && ((valueAnimator2 = this.D) == null || !valueAnimator2.isRunning())) {
                        if (this.B.isRunning()) {
                            j jVar = this.P;
                            if (jVar != null) {
                                jVar.b();
                            }
                            this.B.cancel();
                            this.y = false;
                        } else {
                            Runnable runnable = this.K;
                            if (runnable != null) {
                                removeCallbacks(runnable);
                                this.K = null;
                            }
                            c cVar = new c(baseActivity);
                            this.K = cVar;
                            postDelayed(cVar, this.G * 1000);
                            int[] iArr = {this.G};
                            Timer timer = new Timer();
                            this.H = timer;
                            timer.schedule(new d(this, baseActivity, iArr), 0L, 1000L);
                        }
                    }
                }
                if (this.A == 0) {
                    e eVar = new e(baseActivity);
                    this.K = eVar;
                    postDelayed(eVar, this.G * 1000);
                    int[] iArr2 = {this.G};
                    Timer timer2 = new Timer();
                    this.H = timer2;
                    timer2.schedule(new f(this, baseActivity, iArr2), 0L, 1000L);
                }
            }
            if (this.A == 0 && this.E != null && !this.z) {
                removeCallbacks(this.J);
                post(this.J);
            }
            if (e(this.A) && this.O) {
                if (this.B.isRunning()) {
                    this.B.cancel();
                    this.y = false;
                    j jVar2 = this.P;
                    if (jVar2 != null) {
                        jVar2.b();
                    }
                } else {
                    this.B.start();
                    this.y = true;
                }
                this.O = false;
            }
        } else if (action != 2) {
            if (action == 3) {
                removeCallbacks(this.I);
            }
        } else if (!this.y) {
            if (Math.abs(this.L - motionEvent.getX()) <= this.F && (Math.abs(this.M - motionEvent.getY()) <= this.F || this.O || !e(this.A))) {
                if ((Math.abs(this.L - motionEvent.getX()) > this.F || (Math.abs(this.M - motionEvent.getY()) > this.F && this.A == 0)) && this.E != null && !this.z) {
                    removeCallbacks(this.J);
                    post(this.J);
                }
            } else {
                removeCallbacks(this.I);
            }
        }
        return true;
    }

    public void setCountDownTime(int i2) {
        this.G = i2;
    }

    public void setOnStartListener(j jVar) {
        this.P = jVar;
    }

    public StartShootView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 35;
        this.d = new Paint(1);
        this.g = new RectF();
        this.h = 25;
        this.i = 50;
        this.j = -1711854764;
        this.k = 0;
        this.l = -578732;
        this.m = -1;
        this.n = new RectF();
        this.p = 10;
        this.y = false;
        this.z = false;
        this.A = 1;
        this.I = new a();
        this.J = new b();
        this.O = false;
    }

    public StartShootView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.c = 35;
        this.d = new Paint(1);
        this.g = new RectF();
        this.h = 25;
        this.i = 50;
        this.j = -1711854764;
        this.k = 0;
        this.l = -578732;
        this.m = -1;
        this.n = new RectF();
        this.p = 10;
        this.y = false;
        this.z = false;
        this.A = 1;
        this.I = new a();
        this.J = new b();
        this.O = false;
        this.F = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
