package com.bytedance.android.live.liveinteract.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.Scroller;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: WheelPicker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends View implements Runnable {
    private static final String a = "a";
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private String ai;
    private boolean aj;
    private final Handler b;
    private Paint c;
    private Scroller d;
    private VelocityTracker e;
    private boolean f;
    private InterfaceC0007a g;
    private b h;
    private Rect i;
    private Rect j;
    private Rect k;
    private Rect l;
    private Camera m;
    private Matrix n;
    private Matrix o;
    private List p;
    private String q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* compiled from: WheelPicker.java */
    /* renamed from: com.bytedance.android.live.liveinteract.widget.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0007a {
        void a(a aVar, Object obj, int i);
    }

    /* compiled from: WheelPicker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r7, android.util.AttributeSet r8) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.a.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a() {
        int i = this.r;
        if (i < 2) {
            throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
        }
        if (i % 2 == 0) {
            this.r = i + 1;
        }
        int i2 = this.r + 2;
        this.s = i2;
        this.t = i2 / 2;
    }

    private void b() {
        this.u = 0;
        this.v = 0;
        if (this.aa) {
            this.u = (int) this.c.measureText(String.valueOf(this.p.get(0)));
        } else if (a(this.T)) {
            this.u = (int) this.c.measureText(String.valueOf(this.p.get(this.T)));
        } else if (!TextUtils.isEmpty(this.q)) {
            this.u = (int) this.c.measureText(this.q);
        } else {
            Iterator it = this.p.iterator();
            while (it.hasNext()) {
                this.u = Math.max(this.u, (int) this.c.measureText(String.valueOf(it.next())));
            }
        }
        Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
        this.v = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    private void c() {
        int i = this.E;
        if (i == 1) {
            this.c.setTextAlign(Paint.Align.LEFT);
        } else if (i == 2) {
            this.c.setTextAlign(Paint.Align.RIGHT);
        } else {
            this.c.setTextAlign(Paint.Align.CENTER);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.u;
        int i4 = this.v;
        int i5 = this.r;
        int i6 = (i4 * i5) + (this.D * (i5 - 1));
        if (this.af) {
            i6 = (int) ((i6 * 2) / 3.141592653589793d);
        }
        if (this.aj) {
            Log.i(a, "Wheel's content size is (" + i3 + ":" + i6 + ")");
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i6 + getPaddingTop() + getPaddingBottom();
        if (this.aj) {
            Log.i(a, "Wheel's size is (" + paddingLeft + ":" + paddingTop + ")");
        }
        setMeasuredDimension(a(mode, size, paddingLeft), a(mode2, size2, paddingTop));
    }

    private int a(int i, int i2, int i3) {
        return i == 1073741824 ? i2 : i == Integer.MIN_VALUE ? Math.min(i3, i2) : i3;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.i.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.aj) {
            Log.i(a, "Wheel's drawn rect size is (" + this.i.width() + ":" + this.i.height() + ") and location is (" + this.i.left + ":" + this.i.top + ")");
        }
        this.O = this.i.centerX();
        this.P = this.i.centerY();
        d();
        this.H = this.i.height() / 2;
        int height = this.i.height() / this.r;
        this.F = height;
        this.G = height / 2;
        e();
        f();
        g();
    }

    private void d() {
        int i = this.E;
        if (i == 1) {
            this.Q = this.i.left;
        } else if (i == 2) {
            this.Q = this.i.right;
        } else {
            this.Q = this.O;
        }
        this.R = (int) (this.P - ((this.c.ascent() + this.c.descent()) / 2.0f));
    }

    private void e() {
        int i = this.I;
        int i2 = this.F;
        int i3 = i * i2;
        this.K = this.ae ? Integer.MIN_VALUE : ((-i2) * (this.p.size() - 1)) + i3;
        if (this.ae) {
            i3 = Integer.MAX_VALUE;
        }
        this.L = i3;
    }

    private void f() {
        if (this.ab) {
            int i = this.A / 2;
            int i2 = this.P;
            int i3 = this.G;
            int i4 = i2 + i3;
            int i5 = i2 - i3;
            this.j.set(this.i.left, i4 - i, this.i.right, i4 + i);
            this.k.set(this.i.left, i5 - i, this.i.right, i5 + i);
        }
    }

    private void g() {
        if (this.ac || this.x != -1) {
            this.l.set(this.i.left, this.P - this.G, this.i.right, this.P + this.G);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String valueOf;
        int i;
        b bVar = this.h;
        if (bVar != null) {
            bVar.a(this.S);
        }
        int i2 = (-this.S) / this.F;
        int i3 = this.t;
        int i4 = i2 - i3;
        int i5 = this.I + i4;
        int i6 = -i3;
        while (i5 < this.I + i4 + this.s) {
            if (this.ae) {
                int size = i5 % this.p.size();
                if (size < 0) {
                    size += this.p.size();
                }
                valueOf = String.valueOf(this.p.get(size));
            } else {
                valueOf = a(i5) ? String.valueOf(this.p.get(i5)) : "";
            }
            this.c.setColor(this.w);
            this.c.setTextSize(this.y);
            this.c.setStyle(Paint.Style.FILL);
            int i7 = this.R;
            int i8 = this.F;
            int i9 = (i6 * i8) + i7 + (this.S % i8);
            if (this.af) {
                float abs = (((i7 - Math.abs(i7 - i9)) - this.i.top) * 1.0f) / (this.R - this.i.top);
                int i10 = this.R;
                float f = (-(1.0f - abs)) * 90.0f * (i9 > i10 ? 1 : i9 < i10 ? -1 : 0);
                if (f < -90.0f) {
                    f = -90.0f;
                }
                float f2 = f <= 90.0f ? f : 90.0f;
                i = b((int) f2);
                int i11 = this.O;
                int i12 = this.E;
                if (i12 == 1) {
                    i11 = this.i.left;
                } else if (i12 == 2) {
                    i11 = this.i.right;
                }
                int i13 = this.P - i;
                this.m.save();
                this.m.rotateX(f2);
                this.m.getMatrix(this.n);
                this.m.restore();
                float f3 = -i11;
                float f4 = -i13;
                this.n.preTranslate(f3, f4);
                float f5 = i11;
                float f6 = i13;
                this.n.postTranslate(f5, f6);
                this.m.save();
                this.m.translate(0.0f, 0.0f, c(r2));
                this.m.getMatrix(this.o);
                this.m.restore();
                this.o.preTranslate(f3, f4);
                this.o.postTranslate(f5, f6);
                this.n.postConcat(this.o);
            } else {
                i = 0;
            }
            if (this.ad) {
                int i14 = this.R;
                int abs2 = (int) ((((i14 - Math.abs(i14 - i9)) * 1.0f) / this.R) * 255.0f);
                this.c.setAlpha(abs2 < 0 ? 0 : abs2);
            }
            if (this.af) {
                i9 = this.R - i;
            }
            if (this.x != -1) {
                canvas.save();
                if (this.af) {
                    canvas.concat(this.n);
                }
                if (i9 < this.l.bottom) {
                    RectF rectF = new RectF(this.l);
                    rectF.bottom = rectF.top;
                    rectF.top = 0.0f;
                    canvas.clipRect(rectF);
                } else {
                    RectF rectF2 = new RectF(this.l);
                    rectF2.top = rectF2.bottom;
                    rectF2.bottom = getBottom();
                    canvas.clipRect(rectF2);
                }
                canvas.clipRect(this.l, Region.Op.DIFFERENCE);
                canvas.drawText(valueOf, this.Q, i9, this.c);
                canvas.restore();
                this.c.setColor(this.x);
                this.c.setTextSize(this.z);
                canvas.save();
                if (this.af) {
                    canvas.concat(this.n);
                }
                canvas.clipRect(this.l);
                canvas.drawText(valueOf, this.Q, (int) (r3 + (((this.c.descent() - this.c.ascent()) / 2.0f) - (this.v / 2))), this.c);
                canvas.restore();
            } else {
                canvas.save();
                canvas.clipRect(this.i);
                if (this.af) {
                    canvas.concat(this.n);
                }
                canvas.drawText(valueOf, this.Q, i9, this.c);
                canvas.restore();
            }
            if (this.aj) {
                canvas.save();
                canvas.clipRect(this.i);
                this.c.setColor(-1166541);
                int i15 = this.P + (this.F * i6);
                float f7 = i15;
                canvas.drawLine(this.i.left, f7, this.i.right, f7, this.c);
                this.c.setColor(-13421586);
                this.c.setStyle(Paint.Style.STROKE);
                canvas.drawRect(this.i.left, i15 - this.G, this.i.right, r11 + this.F, this.c);
                canvas.restore();
            }
            i5++;
            i6++;
        }
        if (this.ac) {
            this.c.setColor(this.C);
            this.c.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.l, this.c);
        }
        if (this.ab) {
            this.c.setColor(this.B);
            this.c.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.j, this.c);
            canvas.drawRect(this.k, this.c);
        }
        if (this.aj) {
            this.c.setColor(1144254003);
            this.c.setStyle(Paint.Style.FILL);
            canvas.drawRect(0.0f, 0.0f, getPaddingLeft(), getHeight(), this.c);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.c);
            canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, getWidth(), getHeight(), this.c);
            canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.c);
        }
    }

    private boolean a(int i) {
        return i >= 0 && i < this.p.size();
    }

    private int b(int i) {
        return (int) (Math.sin(Math.toRadians(i)) * this.H);
    }

    private int c(int i) {
        return (int) (this.H - (Math.cos(Math.toRadians(i)) * this.H));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker = this.e;
            if (velocityTracker == null) {
                this.e = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.e.addMovement(motionEvent);
            if (!this.d.isFinished()) {
                this.d.abortAnimation();
                this.ah = true;
            }
            int y = (int) motionEvent.getY();
            this.U = y;
            this.V = y;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.ag || this.ah) {
                this.e.addMovement(motionEvent);
                if (Build.VERSION.SDK_INT >= 4) {
                    this.e.computeCurrentVelocity(1000, this.N);
                } else {
                    this.e.computeCurrentVelocity(1000);
                }
                this.ah = false;
                int yVelocity = (int) this.e.getYVelocity();
                if (Math.abs(yVelocity) > this.M) {
                    this.d.fling(0, this.S, 0, yVelocity, 0, 0, this.K, this.L);
                    Scroller scroller = this.d;
                    scroller.setFinalY(scroller.getFinalY() + d(this.d.getFinalY() % this.F));
                } else {
                    Scroller scroller2 = this.d;
                    int i = this.S;
                    scroller2.startScroll(0, i, 0, d(i % this.F));
                }
                if (!this.ae) {
                    int finalY = this.d.getFinalY();
                    int i2 = this.L;
                    if (finalY > i2) {
                        this.d.setFinalY(i2);
                    } else {
                        int finalY2 = this.d.getFinalY();
                        int i3 = this.K;
                        if (finalY2 < i3) {
                            this.d.setFinalY(i3);
                        }
                    }
                }
                this.b.post(this);
                VelocityTracker velocityTracker2 = this.e;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.e = null;
                }
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.e;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.e = null;
                }
            }
        } else if (Math.abs(this.V - motionEvent.getY()) < this.W) {
            this.ag = true;
        } else {
            this.ag = false;
            this.e.addMovement(motionEvent);
            b bVar = this.h;
            if (bVar != null) {
                bVar.c(1);
            }
            float y2 = motionEvent.getY() - this.U;
            if (Math.abs(y2) >= 1.0f) {
                this.S = (int) (this.S + y2);
                this.U = (int) motionEvent.getY();
                invalidate();
            }
        }
        return true;
    }

    private int d(int i) {
        int i2;
        if (Math.abs(i) <= this.G) {
            return -i;
        }
        if (this.S < 0) {
            i2 = -this.F;
        } else {
            i2 = this.F;
        }
        return i2 - i;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.p;
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.d.isFinished() && !this.ah) {
            int i = this.F;
            if (i == 0) {
                return;
            }
            int size = (((-this.S) / i) + this.I) % this.p.size();
            if (size < 0) {
                size += this.p.size();
            }
            if (this.aj) {
                Log.i(a, size + ":" + this.p.get(size) + ":" + this.S);
            }
            this.J = size;
            InterfaceC0007a interfaceC0007a = this.g;
            if (interfaceC0007a != null && this.f) {
                interfaceC0007a.a(this, this.p.get(size), size);
            }
            b bVar = this.h;
            if (bVar != null && this.f) {
                bVar.b(size);
                this.h.c(0);
            }
        }
        if (this.d.computeScrollOffset()) {
            b bVar2 = this.h;
            if (bVar2 != null) {
                bVar2.c(2);
            }
            this.S = this.d.getCurrY();
            postInvalidate();
            this.b.postDelayed(this, 16L);
        }
    }

    public int getVisibleItemCount() {
        return this.r;
    }

    public void setVisibleItemCount(int i) {
        this.r = i;
        a();
        requestLayout();
    }

    public void setCyclic(boolean z) {
        this.ae = z;
        e();
        invalidate();
    }

    public void setOnItemSelectedListener(InterfaceC0007a interfaceC0007a) {
        this.g = (InterfaceC0007a) ZeusTransformUtils.wrapperContextForParams(interfaceC0007a, InterfaceC0007a.class, "com.byted.broadcast.lite");
    }

    public int getSelectedItemPosition() {
        return this.I;
    }

    public void setSelectedItemPosition(int i) {
        a(i, true);
    }

    public void a(int i, boolean z) {
        this.f = false;
        if (z && this.d.isFinished()) {
            int size = getData().size();
            int i2 = i - this.J;
            if (i2 == 0) {
                return;
            }
            if (this.ae && Math.abs(i2) > size / 2) {
                if (i2 > 0) {
                    size = -size;
                }
                i2 += size;
            }
            Scroller scroller = this.d;
            scroller.startScroll(0, scroller.getCurrY(), 0, (-i2) * this.F);
            this.b.post(this);
            return;
        }
        if (!this.d.isFinished()) {
            this.d.abortAnimation();
        }
        int max = Math.max(Math.min(i, this.p.size() - 1), 0);
        this.I = max;
        this.J = max;
        this.S = 0;
        e();
        requestLayout();
        invalidate();
    }

    public int getCurrentItemPosition() {
        return this.J;
    }

    public List getData() {
        return this.p;
    }

    public void setData(List list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(list2, "WheelPicker's data can not be null!");
        this.p = list2;
        if (this.I > list2.size() - 1 || this.J > list2.size() - 1) {
            int size = list2.size() - 1;
            this.J = size;
            this.I = size;
        } else {
            this.I = this.J;
        }
        this.S = 0;
        b();
        e();
        requestLayout();
        invalidate();
    }

    public void setSameWidth(boolean z) {
        this.aa = z;
        b();
        requestLayout();
        invalidate();
    }

    public void setOnWheelChangeListener(b bVar) {
        this.h = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public String getMaximumWidthText() {
        return this.q;
    }

    public void setMaximumWidthText(String str) {
        Objects.requireNonNull(str, "Maximum width text can not be null!");
        this.q = str;
        b();
        requestLayout();
        invalidate();
    }

    public int getMaximumWidthTextPosition() {
        return this.T;
    }

    public void setMaximumWidthTextPosition(int i) {
        if (!a(i)) {
            throw new ArrayIndexOutOfBoundsException("Maximum width text Position must in [0, " + this.p.size() + "), but current is " + i);
        }
        this.T = i;
        b();
        requestLayout();
        invalidate();
    }

    public int getSelectedItemTextColor() {
        return this.x;
    }

    public void setSelectedItemTextColor(int i) {
        this.x = i;
        g();
        invalidate();
    }

    public int getItemTextColor() {
        return this.w;
    }

    public void setItemTextColor(int i) {
        this.w = i;
        invalidate();
    }

    public int getItemTextSize() {
        return this.y;
    }

    public void setItemTextSize(int i) {
        this.y = i;
        this.c.setTextSize(i);
        b();
        requestLayout();
        invalidate();
    }

    public void setSelectItemTextSize(int i) {
        this.z = i;
    }

    public int getItemSpace() {
        return this.D;
    }

    public void setItemSpace(int i) {
        this.D = i;
        requestLayout();
        invalidate();
    }

    public void setIndicator(boolean z) {
        this.ab = z;
        f();
        invalidate();
    }

    public int getIndicatorSize() {
        return this.A;
    }

    public void setIndicatorSize(int i) {
        this.A = i;
        f();
        invalidate();
    }

    public int getIndicatorColor() {
        return this.B;
    }

    public void setIndicatorColor(int i) {
        this.B = i;
        invalidate();
    }

    public void setCurtain(boolean z) {
        this.ac = z;
        g();
        invalidate();
    }

    public int getCurtainColor() {
        return this.C;
    }

    public void setCurtainColor(int i) {
        this.C = i;
        invalidate();
    }

    public void setAtmospheric(boolean z) {
        this.ad = z;
        invalidate();
    }

    public void setCurved(boolean z) {
        this.af = z;
        requestLayout();
        invalidate();
    }

    public int getItemAlign() {
        return this.E;
    }

    public void setItemAlign(int i) {
        this.E = i;
        c();
        d();
        invalidate();
    }

    public Typeface getTypeface() {
        Paint paint = this.c;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.c;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        b();
        requestLayout();
        invalidate();
    }
}
