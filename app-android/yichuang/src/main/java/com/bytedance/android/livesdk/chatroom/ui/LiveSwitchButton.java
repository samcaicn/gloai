package com.bytedance.android.livesdk.chatroom.ui;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveSwitchButton extends View implements Checkable {
    private static final int a = b(58.0f);
    private static final int b = b(36.0f);
    private int A;
    private float B;
    private int C;
    private int D;
    private float E;
    private float F;
    private float G;
    private float H;
    private int I;
    private int J;
    private float K;
    private float L;
    private Paint M;
    private Paint N;
    private b O;
    private b P;
    private b Q;
    private RectF R;
    private int S;
    private ValueAnimator T;
    private final ArgbEvaluator U;
    private boolean V;
    private boolean W;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private boolean ae;
    private a af;
    private View.OnClickListener ag;
    private long ah;
    private Runnable ai;
    private ValueAnimator.AnimatorUpdateListener aj;
    private Animator.AnimatorListener ak;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private float u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(LiveSwitchButton liveSwitchButton, boolean z);
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveSwitchButton(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r0 = 0
            r2.c = r0
            r1 = 1
            r2.d = r1
            r1 = 2
            r2.e = r1
            r1 = 3
            r2.f = r1
            r1 = 4
            r2.g = r1
            r1 = 5
            r2.h = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r2.R = r1
            r2.S = r0
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            r2.U = r1
            r2.ac = r0
            r2.ad = r0
            r2.ae = r0
            com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$1 r0 = new com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$1
            r0.<init>()
            r2.ai = r0
            com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$2 r0 = new com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$2
            r0.<init>()
            r2.aj = r0
            com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$3 r0 = new com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton$3
            r0.<init>()
            r2.ak = r0
            r2.a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        TypedArray obtainStyledAttributes = attributeSet2 != null ? context2.obtainStyledAttributes(attributeSet2, R.styleable.LiveSwitchButton) : null;
        this.aa = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_shadow_effect, "styleable", "LiveSwitchButton_lsb_shadow_effect"), true);
        this.C = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_uncheckcircle_color, "styleable", "LiveSwitchButton_lsb_uncheckcircle_color"), -5592406);
        this.D = b(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_uncheckcircle_width, "styleable", "LiveSwitchButton_lsb_uncheckcircle_width"), b(1.5f));
        this.E = a(10.0f);
        this.F = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_uncheckcircle_radius, "styleable", "LiveSwitchButton_lsb_uncheckcircle_radius"), a(4.0f));
        this.G = a(4.0f);
        this.H = a(4.0f);
        this.i = b(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_shadow_radius, "styleable", "LiveSwitchButton_lsb_shadow_radius"), b(2.5f));
        this.j = b(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_shadow_offset, "styleable", "LiveSwitchButton_lsb_shadow_offset"), b(1.5f));
        this.k = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_shadow_color, "styleable", "LiveSwitchButton_lsb_shadow_color"), 855638016);
        this.w = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_uncheck_color, "styleable", "LiveSwitchButton_lsb_uncheck_color"), -2236963);
        this.x = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_checked_color, "styleable", "LiveSwitchButton_lsb_checked_color"), -11414681);
        this.y = b(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_border_width, "styleable", "LiveSwitchButton_lsb_border_width"), b(1.0f));
        this.z = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_checkline_color, "styleable", "LiveSwitchButton_lsb_checkline_color"), -1);
        this.A = b(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_checkline_width, "styleable", "LiveSwitchButton_lsb_checkline_width"), b(1.0f));
        this.B = a(6.0f);
        int c = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_button_color, "styleable", "LiveSwitchButton_lsb_button_color"), -1);
        this.I = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_uncheckbutton_color, "styleable", "LiveSwitchButton_lsb_uncheckbutton_color"), c);
        this.J = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_checkedbutton_color, "styleable", "LiveSwitchButton_lsb_checkedbutton_color"), c);
        int a2 = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_effect_duration, "styleable", "LiveSwitchButton_lsb_effect_duration"), 300);
        this.V = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_checked, "styleable", "LiveSwitchButton_lsb_checked"), false);
        this.ab = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_show_indicator, "styleable", "LiveSwitchButton_lsb_show_indicator"), true);
        this.v = c(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_background, "styleable", "LiveSwitchButton_lsb_background"), -1);
        this.W = a(obtainStyledAttributes, ZeusTransformUtils.mapRes(R.styleable.LiveSwitchButton_lsb_enable_effect, "styleable", "LiveSwitchButton_lsb_enable_effect"), true);
        if (obtainStyledAttributes != null) {
            obtainStyledAttributes.recycle();
        }
        this.N = new Paint(1);
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setColor(c);
        if (this.aa) {
            this.M.setShadowLayer(this.i, 0.0f, this.j, this.k);
        }
        this.O = new b();
        this.P = new b();
        this.Q = new b();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.T = ofFloat;
        ofFloat.setDuration(a2);
        this.T.setRepeatCount(0);
        this.T.addUpdateListener(this.aj);
        this.T.addListener(this.ak);
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, null);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(a, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(b, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float max = Math.max(this.i + this.j, this.y);
        float f = i2 - max;
        float f2 = f - max;
        this.n = f2;
        float f3 = i - max;
        this.o = f3 - max;
        float f4 = f2 * 0.5f;
        this.l = f4;
        this.m = f4 - this.y;
        this.p = max;
        this.q = max;
        this.r = f3;
        this.s = f;
        this.t = (max + f3) * 0.5f;
        this.u = (f + max) * 0.5f;
        this.K = max + f4;
        this.L = f3 - f4;
        if (isChecked()) {
            setCheckedViewState(this.O);
        } else {
            setUncheckViewState(this.O);
        }
        this.ad = true;
        postInvalidate();
    }

    private void setUncheckViewState(b bVar) {
        bVar.d = 0.0f;
        bVar.b = this.w;
        bVar.c = 0;
        bVar.a = this.K;
        this.M.setColor(this.I);
    }

    private void setCheckedViewState(b bVar) {
        bVar.d = this.l;
        bVar.b = this.x;
        bVar.c = this.z;
        bVar.a = this.L;
        this.M.setColor(this.J);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.N.setStrokeWidth(this.y);
        this.N.setStyle(Paint.Style.FILL);
        this.N.setColor(this.v);
        a(canvas, this.p, this.q, this.r, this.s, this.l, this.N);
        this.N.setStyle(Paint.Style.STROKE);
        this.N.setColor(this.w);
        a(canvas, this.p, this.q, this.r, this.s, this.l, this.N);
        if (this.ab) {
            b(canvas);
        }
        float f = this.O.d * 0.5f;
        this.N.setStyle(Paint.Style.STROKE);
        this.N.setColor(this.O.b);
        this.N.setStrokeWidth(this.y + (f * 2.0f));
        a(canvas, this.p + f, this.q + f, this.r - f, this.s - f, this.l, this.N);
        this.N.setStyle(Paint.Style.FILL);
        this.N.setStrokeWidth(1.0f);
        float f2 = this.p;
        float f3 = this.q;
        float f4 = this.l;
        a(canvas, f2, f3, f2 + (f4 * 2.0f), f3 + (f4 * 2.0f), 90.0f, 180.0f, this.N);
        canvas.drawRect(this.p + this.l, this.q, this.O.a, this.q + (this.l * 2.0f), this.N);
        if (this.ab) {
            a(canvas);
        }
        a(canvas, this.O.a, this.u);
    }

    public void a(Canvas canvas) {
        int i = this.O.c;
        float f = this.A;
        float f2 = this.p;
        float f3 = this.l;
        float f4 = (f2 + f3) - this.G;
        float f5 = this.u;
        float f6 = this.B;
        a(canvas, i, f, f4, f5 - f6, (f2 + f3) - this.H, f5 + f6, this.N);
    }

    public void a(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i);
        paint.setStrokeWidth(f);
        canvas.drawLine(f2, f3, f4, f5, paint);
    }

    private void b(Canvas canvas) {
        a(canvas, this.C, this.D, this.r - this.E, this.u, this.F, this.N);
    }

    public void a(Canvas canvas, int i, float f, float f2, float f3, float f4, Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i);
        paint.setStrokeWidth(f);
        canvas.drawCircle(f2, f3, f4, paint);
    }

    private void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        if (Build.VERSION.SDK_INT >= 21) {
            canvas.drawArc(f, f2, f3, f4, f5, f6, true, paint);
        } else {
            this.R.set(f, f2, f3, f4);
            canvas.drawArc(this.R, f5, f6, true, paint);
        }
    }

    private void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, Paint paint) {
        if (Build.VERSION.SDK_INT >= 21) {
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
        } else {
            this.R.set(f, f2, f3, f4);
            canvas.drawRoundRect(this.R, f5, f5, paint);
        }
    }

    private void a(Canvas canvas, float f, float f2) {
        canvas.drawCircle(f, f2, this.m, this.M);
        this.N.setStyle(Paint.Style.STROKE);
        this.N.setStrokeWidth(1.0f);
        this.N.setColor(-2236963);
        canvas.drawCircle(f, f2, this.m, this.N);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z == isChecked()) {
            postInvalidate();
        } else {
            a(this.W, false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.V;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        a(true);
    }

    public void a(boolean z) {
        a(z, true);
    }

    private void a(boolean z, boolean z2) {
        if (isEnabled()) {
            if (this.ae) {
                throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
            }
            if (!this.ad) {
                this.V = !this.V;
                if (z2) {
                    a();
                    return;
                }
                return;
            }
            if (this.T.isRunning()) {
                this.T.cancel();
            }
            if (!this.W || !z) {
                this.V = !this.V;
                if (isChecked()) {
                    setCheckedViewState(this.O);
                } else {
                    setUncheckViewState(this.O);
                }
                postInvalidate();
                if (z2) {
                    a();
                    return;
                }
                return;
            }
            this.S = 5;
            this.P.a(this.O);
            if (isChecked()) {
                setUncheckViewState(this.Q);
            } else {
                setCheckedViewState(this.Q);
            }
            this.T.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        a aVar = this.af;
        if (aVar != null) {
            this.ae = true;
            aVar.a(this, isChecked());
        }
        this.ae = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        View.OnClickListener onClickListener = this.ag;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ac = true;
            this.ah = System.currentTimeMillis();
            removeCallbacks(this.ai);
            postDelayed(this.ai, 100L);
        } else if (actionMasked == 1) {
            this.ac = false;
            removeCallbacks(this.ai);
            if (System.currentTimeMillis() - this.ah <= 300) {
                toggle();
            } else if (d()) {
                boolean z = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f;
                if (z == isChecked()) {
                    f();
                } else {
                    this.V = z;
                    g();
                }
            } else if (c()) {
                f();
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            if (c()) {
                float max = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                b bVar = this.O;
                float f = this.K;
                bVar.a = f + ((this.L - f) * max);
            } else if (d()) {
                float max2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                b bVar2 = this.O;
                float f2 = this.K;
                bVar2.a = f2 + ((this.L - f2) * max2);
                this.O.b = ((Integer) ZeusTransformUtils.preCheckCast(this.U.evaluate(max2, Integer.valueOf(this.w), Integer.valueOf(this.x)), Integer.class, "com.byted.broadcast.lite")).intValue();
                postInvalidate();
            }
        } else if (actionMasked == 3) {
            this.ac = false;
            removeCallbacks(this.ai);
            if (c() || d()) {
                f();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        return this.S != 0;
    }

    private boolean c() {
        int i = this.S;
        return i == 1 || i == 3;
    }

    private boolean d() {
        return this.S == 2;
    }

    public void setShadowEffect(boolean z) {
        if (this.aa == z) {
            return;
        }
        this.aa = z;
        if (z) {
            this.M.setShadowLayer(this.i, 0.0f, this.j, this.k);
        } else {
            this.M.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    public void setEnableEffect(boolean z) {
        this.W = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!b() && this.ac) {
            if (this.T.isRunning()) {
                this.T.cancel();
            }
            this.S = 1;
            this.P.a(this.O);
            this.Q.a(this.O);
            if (isChecked()) {
                this.Q.b = this.x;
                this.Q.a = this.L;
                this.Q.c = this.x;
            } else {
                this.Q.b = this.w;
                this.Q.a = this.K;
                this.Q.d = this.l;
            }
            this.T.start();
        }
    }

    private void f() {
        if (d() || c()) {
            if (this.T.isRunning()) {
                this.T.cancel();
            }
            this.S = 3;
            this.P.a(this.O);
            if (isChecked()) {
                setCheckedViewState(this.Q);
            } else {
                setUncheckViewState(this.Q);
            }
            this.T.start();
        }
    }

    private void g() {
        if (this.T.isRunning()) {
            this.T.cancel();
        }
        this.S = 4;
        this.P.a(this.O);
        if (isChecked()) {
            setCheckedViewState(this.Q);
        } else {
            setUncheckViewState(this.Q);
        }
        this.T.start();
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.ag = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public void setOnCheckedChangeListener(a aVar) {
        this.af = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    private static float a(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    private static int b(float f) {
        return (int) a(f);
    }

    private static int a(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getInt(i, i2);
    }

    private static float a(TypedArray typedArray, int i, float f) {
        return typedArray == null ? f : typedArray.getDimension(i, f);
    }

    private static int b(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getDimensionPixelOffset(i, i2);
    }

    private static int c(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getColor(i, i2);
    }

    private static boolean a(TypedArray typedArray, int i, boolean z) {
        return typedArray == null ? z : typedArray.getBoolean(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {
        float a;
        int b;
        int c;
        float d;

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(b bVar) {
            this.a = bVar.a;
            this.b = bVar.b;
            this.c = bVar.c;
            this.d = bVar.d;
        }
    }

    public void setSwitchBackgroundColor(int i) {
        this.v = i;
    }

    public void setCheckedButtonColor(int i) {
        this.J = i;
    }

    public void setUncheckButtonColor(int i) {
        this.I = i;
    }
}
