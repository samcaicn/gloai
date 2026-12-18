package com.a.a.a.d;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.a.a.a.a_.f;
import com.a.a.a.a_.i;
import com.a.a.a.h.b;
import com.bytedance.android.live.browser.IBrowserService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BezierRadarHeader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.a.a.a.f.a implements f {

    /* renamed from: a, reason: collision with root package name */
    protected int f481a;

    /* renamed from: b, reason: collision with root package name */
    protected int f482b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f483c;
    protected boolean d;
    protected boolean e;
    protected boolean f;
    protected Path g;
    protected Paint h;
    protected int i;
    protected int j;
    protected int k;
    protected int l;
    protected float m;
    protected float n;
    protected float o;
    protected float p;
    protected int q;
    protected float r;
    protected float s;
    protected float t;
    protected Animator u;
    protected RectF v;

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r0 = 0
            r4.<init>(r5, r6, r0)
            r4.f = r0
            r1 = -1
            r4.k = r1
            r4.l = r0
            r4.q = r0
            r0 = 0
            r4.r = r0
            r4.s = r0
            r4.t = r0
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>(r0, r0, r0, r0)
            r4.v = r2
            com.a.a.a.b.c r2 = com.a.a.a.b.c.f477c
            r4.x = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r4.g = r2
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r4.h = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r2 = 1088421888(0x40e00000, float:7.0)
            int r3 = com.a.a.a.h.b.a(r2)
            float r3 = (float) r3
            r4.o = r3
            r3 = 1101004800(0x41a00000, float:20.0)
            int r3 = com.a.a.a.h.b.a(r3)
            float r3 = (float) r3
            r4.r = r3
            int r2 = com.a.a.a.h.b.a(r2)
            float r2 = (float) r2
            r4.s = r2
            android.graphics.Paint r2 = r4.h
            r3 = 1077936128(0x40400000, float:3.0)
            int r3 = com.a.a.a.h.b.a(r3)
            float r3 = (float) r3
            r2.setStrokeWidth(r3)
            r2 = 1120403456(0x42c80000, float:100.0)
            int r2 = com.a.a.a.h.b.a(r2)
            r4.setMinimumHeight(r2)
            boolean r2 = r4.isInEditMode()
            if (r2 == 0) goto L84
            r0 = 1000(0x3e8, float:1.401E-42)
            r4.i = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.t = r0
            r0 = 270(0x10e, float:3.78E-43)
            r4.q = r0
            goto L86
        L84:
            r4.t = r0
        L86:
            int[] r0 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r0)
            int r6 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader_srlEnableHorizontalDrag
            java.lang.String r0 = "styleable"
            java.lang.String r2 = "BezierRadarHeader_srlEnableHorizontalDrag"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            boolean r2 = r4.f
            boolean r6 = r5.getBoolean(r6, r2)
            r4.f = r6
            int r6 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader_srlAccentColor
            java.lang.String r2 = "BezierRadarHeader_srlAccentColor"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            int r6 = r5.getColor(r6, r1)
            r4.b(r6)
            int r6 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader_srlPrimaryColor
            java.lang.String r1 = "BezierRadarHeader_srlPrimaryColor"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r3 = -14540254(0xffffffffff222222, float:-2.1551216E38)
            int r6 = r5.getColor(r6, r3)
            r4.a(r6)
            int r6 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader_srlAccentColor
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            boolean r6 = r5.hasValue(r6)
            r4.d = r6
            int r6 = com.byted.broadcast.lite.R.styleable.BezierRadarHeader_srlPrimaryColor
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            boolean r6 = r5.hasValue(r6)
            r4.f483c = r6
            r5.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.d.a_.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.u;
        if (animator != null) {
            animator.removeAllListeners();
            this.u.end();
            this.u = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.l;
        a(canvas, width);
        a(canvas, width, height);
        b(canvas, width, height);
        c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    public void a(Canvas canvas, int i) {
        this.g.reset();
        this.g.lineTo(0.0f, this.i);
        Path path = this.g;
        int i2 = this.k;
        float f = i2 >= 0 ? i2 : i / 2.0f;
        float f2 = i;
        path.quadTo(f, this.j + r3, f2, this.i);
        this.g.lineTo(f2, 0.0f);
        this.h.setColor(this.f482b);
        canvas.drawPath(this.g, this.h);
    }

    public void a(Canvas canvas, int i, int i2) {
        if (this.m > 0.0f) {
            this.h.setColor(this.f481a);
            float a2 = b.a(i2);
            float f = i;
            float f2 = 7.0f;
            float f3 = (f * 1.0f) / 7.0f;
            float f4 = this.n;
            float f5 = (f3 * f4) - (f4 > 1.0f ? ((f4 - 1.0f) * f3) / f4 : 0.0f);
            float f6 = i2;
            float f7 = f6 - (f4 > 1.0f ? (((f4 - 1.0f) * f6) / 2.0f) / f4 : 0.0f);
            int i3 = 0;
            while (i3 < 7) {
                this.h.setAlpha((int) (this.m * (1.0f - ((Math.abs(r7) / f2) * 2.0f)) * 255.0f * (1.0d - (1.0d / Math.pow((a2 / 800.0d) + 1.0d, 15.0d)))));
                float f8 = this.o * (1.0f - (1.0f / ((a2 / 10.0f) + 1.0f)));
                canvas.drawCircle(((f / 2.0f) - (f8 / 2.0f)) + (f5 * ((i3 + 1.0f) - 4.0f)), f7 / 2.0f, f8, this.h);
                i3++;
                f2 = 7.0f;
            }
            this.h.setAlpha(255);
        }
    }

    public void b(Canvas canvas, int i, int i2) {
        if (this.u != null || isInEditMode()) {
            float f = this.r;
            float f2 = this.t;
            float f3 = f * f2;
            float f4 = this.s * f2;
            this.h.setColor(this.f481a);
            this.h.setStyle(Paint.Style.FILL);
            float f5 = i / 2.0f;
            float f6 = i2 / 2.0f;
            canvas.drawCircle(f5, f6, f3, this.h);
            this.h.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.h);
            this.h.setColor((this.f482b & ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
            this.h.setStyle(Paint.Style.FILL);
            this.v.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.v, 270.0f, this.q, true, this.h);
            this.h.setStyle(Paint.Style.STROKE);
            this.v.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.v, 270.0f, this.q, false, this.h);
            this.h.setStyle(Paint.Style.FILL);
        }
    }

    public void c(Canvas canvas, int i, int i2) {
        if (this.p > 0.0f) {
            this.h.setColor(this.f481a);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, this.p, this.h);
        }
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public void a(boolean z, float f, int i, int i2, int i3) {
        this.l = i;
        if (z || this.e) {
            this.e = true;
            this.i = Math.min(i2, i);
            this.j = (int) (Math.max(0, i - i2) * 1.9f);
            this.n = f;
            invalidate();
        }
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public void b(i iVar, int i, int i2) {
        this.i = i - 1;
        this.e = false;
        b bVar = new b(b.f495b);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat.addUpdateListener(new C0025a((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat2.addUpdateListener(new C0025a((byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C0025a((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.j;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C0025a((byte) 1));
        ofInt2.setInterpolator(new b(b.f495b));
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.u = animatorSet;
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public int a(i iVar, boolean z) {
        Animator animator = this.u;
        if (animator != null) {
            animator.removeAllListeners();
            this.u.end();
            this.u = null;
        }
        int width = getWidth();
        int i = this.l;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, (float) Math.sqrt((width * width) + (i * i)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C0025a((byte) 3));
        ofFloat.start();
        return IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT;
    }

    /* compiled from: BezierRadarHeader.java */
    /* renamed from: com.a.a.a.d.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f484a;

        static {
            int[] iArr = new int[com.a.a.a.b.b.values().length];
            f484a = iArr;
            try {
                iArr[com.a.a.a.b.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f484a[com.a.a.a.b.b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.a.a.a.f.a, com.a.a.a.g.f
    public void a(i iVar, com.a.a.a.b.b bVar, com.a.a.a.b.b bVar2) {
        int i = AnonymousClass1.f484a[bVar2.ordinal()];
        if (i == 1 || i == 2) {
            this.m = 1.0f;
            this.t = 0.0f;
            this.p = 0.0f;
        }
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0 && !this.f483c) {
            a(iArr[0]);
            this.f483c = false;
        }
        if (iArr.length <= 1 || this.d) {
            return;
        }
        b(iArr[1]);
        this.d = false;
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public boolean a() {
        return this.f;
    }

    @Override // com.a.a.a.f.a, com.a.a.a.a_.g
    public void a(float f, int i, int i2) {
        this.k = i;
        invalidate();
    }

    public a a(int i) {
        this.f482b = i;
        this.f483c = true;
        return this;
    }

    public a b(int i) {
        this.f481a = i;
        this.d = true;
        return this;
    }

    /* compiled from: BezierRadarHeader.java */
    /* renamed from: com.a.a.a.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    protected class C0025a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        byte f485a;

        C0025a(byte b2) {
            this.f485a = b2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b2 = this.f485a;
            if (b2 == 0) {
                a.this.t = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
            } else if (1 == b2) {
                if (a.this.e) {
                    valueAnimator.cancel();
                    return;
                } else {
                    a.this.j = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue() / 2;
                }
            } else if (2 == b2) {
                a.this.m = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
            } else if (3 == b2) {
                a.this.p = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
            } else if (4 == b2) {
                a.this.q = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            a.this.invalidate();
        }
    }
}
