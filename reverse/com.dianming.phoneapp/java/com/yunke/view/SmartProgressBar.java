package com.yunke.view;
public final class SmartProgressBar extends android.view.View implements android.animation.ValueAnimator$AnimatorUpdateListener {
    public static final com.yunke.view.SmartProgressBar$Companion h1 = None;
    private static final float i1 = 17096;
    private static final float j1 = 17096;
    private static final int k1 = 4278190335;
    private static final int l1 = 255;
    private static final int m1 = 4278190080;
    private static final float n1 = 16752;
    private static final int o1 = 16711680;
    private static final float p1 = 17096;
    private static final long q1 = 1000;
    private float A;
    private boolean B;
    private boolean C;
    private android.graphics.Paint D;
    private android.graphics.Paint E;
    private android.graphics.Paint F;
    private android.graphics.Paint G;
    private android.graphics.Paint H;
    private android.graphics.Paint I;
    private final android.graphics.Path J;
    private final android.graphics.Path K;
    private final android.graphics.Path L;
    private final android.graphics.Path M;
    private final android.graphics.Path N;
    private final android.graphics.Path O;
    private boolean P;
    private android.animation.ValueAnimator Q;
    private long R;
    private android.animation.ValueAnimator$AnimatorUpdateListener S;
    private android.animation.ValueAnimator T;
    private java.util.ArrayList U;
    private java.util.ArrayList V;
    private android.graphics.Paint W;
    private int a;
    private final int a1;
    private boolean b;
    private final int b1;
    private float c;
    private boolean c1;
    private int d;
    private final android.graphics.RectF d1;
    private int e;
    private final android.graphics.RectF e1;
    private int f;
    private final android.graphics.RectF f1;
    private int g;
    private final android.graphics.RectF g1;
    private int h;
    private int[] i;
    private float[] j;
    private int k;
    private float l;
    private float m;
    private int n;
    private float o;
    private float p;
    private int q;
    private float r;
    private boolean s;
    private String t;
    private float u;
    private float v;
    private float w;
    private float x;
    private float[] y;
    private float z;

    static SmartProgressBar()
    {
        com.yunke.view.SmartProgressBar.h1 = new com.yunke.view.SmartProgressBar$Companion(0);
        return;
    }

    public SmartProgressBar(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public SmartProgressBar(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public SmartProgressBar(android.content.Context p4, android.util.AttributeSet p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        super(p4, p5, p6);
        super.a = -1;
        super.d = -16776961;
        super.e = -16776961;
        super.f = -16776961;
        super.k = -65536;
        super.m = 1097859072;
        super.n = -16777216;
        super.s = 1;
        super.t = "";
        super.z = 1120403456;
        super.D = new android.graphics.Paint(1);
        super.E = new android.graphics.Paint(1);
        super.F = new android.graphics.Paint(1);
        super.G = new android.graphics.Paint(1);
        super.H = new android.graphics.Paint(1);
        super.I = new android.graphics.Paint(1);
        super.J = new android.graphics.Path();
        super.K = new android.graphics.Path();
        super.L = new android.graphics.Path();
        super.M = new android.graphics.Path();
        super.N = new android.graphics.Path();
        super.O = new android.graphics.Path();
        super.P = 1;
        super.Q = new android.animation.ValueAnimator();
        super.R = 1000;
        super.T = new android.animation.ValueAnimator();
        super.U = new java.util.ArrayList();
        super.V = new java.util.ArrayList();
        super.W = new android.graphics.Paint(1);
        super.a1 = android.graphics.Color.parseColor("#2b1a14");
        super.b1 = android.graphics.Color.parseColor("#102b1a14");
        super.c1 = 1;
        super.d1 = new android.graphics.RectF();
        super.e1 = new android.graphics.RectF();
        super.f1 = new android.graphics.RectF();
        super.g1 = new android.graphics.RectF();
        super.q(p4, p5, p6);
        super.p();
        return;
    }

    public synthetic SmartProgressBar(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.view.SmartProgressBar J(com.yunke.view.SmartProgressBar p6, float p7, long p8, long p10, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p10 = 200;
        }
        return p6.I(p7, p8, p10);
    }

    private static final void K(com.yunke.view.SmartProgressBar p3, float p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.i();
        float v0_1 = p3.A;
        int v1_0 = p3.z;
        if (p4 <= v1_0) {
            if (p4 < 0) {
                p3.A = 0;
            }
        } else {
            p3.A = v1_0;
        }
        p3.d0(v0_1, p4, p5);
        return;
    }

    private static final void U(com.yunke.view.SmartProgressBar p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.i();
        p3.d0(p3.A, p4, 0);
        return;
    }

    public static synthetic void a(com.yunke.view.SmartProgressBar p0, android.animation.ValueAnimator p1)
    {
        com.yunke.view.SmartProgressBar.b0(p0, p1);
        return;
    }

    private final void a0()
    {
        android.animation.ValueAnimator v0 = this.Q;
        com.yunke.view.i v1_0 = this.A;
        float[] v2_1 = new float[2];
        v2_1[0] = 0;
        v2_1[1] = v1_0;
        v0.setFloatValues(v2_1);
        v0.setRepeatCount(0);
        v0.setRepeatMode(1);
        v0.setInterpolator(new android.view.animation.LinearInterpolator());
        v0.setDuration(this.R);
        com.yunke.view.i v1_5 = new com.yunke.view.i(this);
        this.S = v1_5;
        v0.addUpdateListener(v1_5);
        v0.start();
        return;
    }

    public static synthetic void b(com.yunke.view.SmartProgressBar p0)
    {
        com.yunke.view.SmartProgressBar.c0(p0);
        return;
    }

    private static final void b0(com.yunke.view.SmartProgressBar p1, android.animation.ValueAnimator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        com.yunke.view.f v2_4 = p2.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4, "null cannot be cast to non-null type kotlin.Float");
        p1.A = ((Float) v2_4).floatValue();
        p1.post(new com.yunke.view.f(p1));
        return;
    }

    public static synthetic void c(com.yunke.view.SmartProgressBar p0, float p1, long p2)
    {
        com.yunke.view.SmartProgressBar.K(p0, p1, p2);
        return;
    }

    private static final void c0(com.yunke.view.SmartProgressBar p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.postInvalidate();
        return;
    }

    public static synthetic void d(com.yunke.view.SmartProgressBar p0, float p1)
    {
        com.yunke.view.SmartProgressBar.U(p0, p1);
        return;
    }

    private final void d0(float p4, float p5, long p6)
    {
        android.animation.ValueAnimator v0 = this.T;
        float[] v1_1 = new float[2];
        v1_1[0] = p4;
        v1_1[1] = p5;
        v0.setFloatValues(v1_1);
        v0.setInterpolator(new android.view.animation.LinearInterpolator());
        v0.setDuration(p6);
        v0.removeAllUpdateListeners();
        v0.removeAllListeners();
        v0.addUpdateListener(this);
        java.util.Iterator v4_2 = this.V.iterator();
        while (v4_2.hasNext()) {
            v0.addUpdateListener(((android.animation.ValueAnimator$AnimatorUpdateListener) v4_2.next()));
        }
        java.util.Iterator v4_4 = this.U.iterator();
        while (v4_4.hasNext()) {
            v0.addListener(((android.animation.Animator$AnimatorListener) v4_4.next()));
        }
        v0.start();
        return;
    }

    public static synthetic void e(com.yunke.view.SmartProgressBar p0)
    {
        com.yunke.view.SmartProgressBar.s(p0);
        return;
    }

    private final void h()
    {
        this.Q.cancel();
        return;
    }

    private final int j(float p2)
    {
        return ((int) ((p2 * this.getContext().getResources().getDisplayMetrics().density) + 1056964608));
    }

    private final void k(android.graphics.Canvas p10)
    {
        this.N.rewind();
        boolean v0_2 = this.d1;
        android.graphics.Paint v1_7 = this.l;
        v0_2.left = (v1_7 / ((float) 2));
        v0_2.top = (v1_7 / ((float) 2));
        v0_2.right = (((float) this.getWidth()) - (this.l / ((float) 2)));
        this.d1.bottom = (((float) this.getHeight()) - (this.l / ((float) 2)));
        boolean v0_3 = this.N;
        android.graphics.Paint v1_6 = this.d1;
        int v3_4 = this.y;
        float[] v4 = 0;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
            v3_4 = 0;
        }
        android.graphics.Path$Direction v6 = android.graphics.Path$Direction.CW;
        v0_3.addRoundRect(v1_6, v3_4, v6);
        p10.drawPath(this.N, this.G);
        if (this.l > 0) {
            this.M.rewind();
            boolean v0_8 = this.M;
            android.graphics.Paint v1_10 = this.d1;
            int v3_5 = this.y;
            if (v3_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
                v3_5 = 0;
            }
            v0_8.addRoundRect(v1_10, v3_5, v6);
            p10.drawPath(this.M, this.I);
        }
        this.J.rewind();
        boolean v0_11 = this.d1;
        android.graphics.Paint v1_12 = this.l;
        v0_11.left = v1_12;
        v0_11.top = v1_12;
        v0_11.right = (v1_12 + ((this.A / this.z) * (((float) this.getWidth()) - (this.l * ((float) 2)))));
        this.d1.bottom = (((float) this.getHeight()) - this.l);
        boolean v0_13 = this.J;
        android.graphics.Paint v1_18 = this.d1;
        float[] v2_3 = this.y;
        if (v2_3 != null) {
            v4 = v2_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
        }
        v0_13.addRoundRect(v1_18, v4, v6);
        p10.drawPath(this.J, this.D);
        if (this.C) {
            this.l(p10);
        }
        return;
    }

    private final void l(android.graphics.Canvas p6)
    {
        String v0_2 = String.valueOf(((int) ((this.A * ((float) 100)) / this.z)));
        if (this.B) {
            android.graphics.Paint v1_2 = new StringBuilder();
            v1_2.append(v0_2);
            v1_2.append(37);
            v0_2 = v1_2.toString();
        }
        if (!android.text.TextUtils.isEmpty(this.t)) {
            android.graphics.Paint v1_7 = new StringBuilder();
            v1_7.append(this.t);
            v1_7.append(v0_2);
            v0_2 = v1_7.toString();
        }
        android.graphics.Paint v1_9 = new android.graphics.Rect();
        this.H.getTextBounds(v0_2, 0, v0_2.length(), v1_9);
        float v2_3 = ((float) v1_9.width());
        android.graphics.Paint v1_12 = ((float) v1_9.height());
        if (v2_3 >= ((float) this.getWidth())) {
            v2_3 = ((float) this.getWidth());
        }
        if (v1_12 >= ((float) this.getHeight())) {
            v1_12 = ((float) this.getHeight());
        }
        p6.drawText(v0_2, (this.o - (v2_3 / ((float) 2))), (this.p + (v1_12 / ((float) 2))), this.H);
        return;
    }

    private final void m(android.graphics.Canvas p18)
    {
        com.yunke.view.SmartProgressBar v0 = this;
        android.graphics.Paint v3_50 = this.l;
        android.graphics.Path v2_23 = ((this.o - this.r) - v3_50);
        if (v3_50 > 0) {
            this.M.rewind();
            int v6_0 = this.o;
            this.M.addCircle(v6_0, this.p, (v6_0 - (this.l / ((float) 2))), android.graphics.Path$Direction.CW);
            p18.drawPath(this.M, this.I);
        }
        p18.rotate(-1028390912, this.o, this.p);
        android.graphics.Paint v3_44 = this.f1;
        int v6_4 = this.l;
        float v5_21 = (v2_23 / ((float) 2));
        v3_44.left = (v6_4 + v5_21);
        v3_44.top = (v6_4 + v5_21);
        v3_44.right = ((((float) this.getWidth()) - this.l) - v5_21);
        this.f1.bottom = ((((float) this.getHeight()) - this.l) - v5_21);
        float v5_22 = android.graphics.Paint$Style.STROKE;
        this.G.setStyle(v5_22);
        int v6_14 = android.graphics.Paint$Cap.ROUND;
        this.G.setStrokeCap(v6_14);
        int v7_14 = android.graphics.Paint$Join.ROUND;
        this.G.setStrokeJoin(v7_14);
        this.G.setStrokeWidth(v2_23);
        this.N.rewind();
        if (!this.s) {
            this.N.addArc(this.f1, 0, -1011613696);
        } else {
            this.N.addArc(this.f1, 0, 1135869952);
        }
        android.graphics.RectF v16;
        p18.drawPath(this.N, this.G);
        if (!this.c1) {
            v16 = 1064011039;
        } else {
            this.W.setStyle(v5_22);
            this.W.setStrokeCap(v6_14);
            this.W.setStrokeJoin(v7_14);
            this.W.setStrokeWidth(v2_23);
            this.W.setColor(this.a1);
            this.O.rewind();
            android.graphics.Paint v3_68 = this.A;
            android.graphics.Paint v14_0 = this.z;
            if ((v3_68 / v14_0) > 1064011039) {
                v16 = 1064011039;
                this.O.addArc(this.f1, 0, 1065353216);
            } else {
                if (!this.s) {
                    v16 = 1064011039;
                    this.O.addArc(this.f1, 0, ((((float) -360) * v3_68) / v14_0));
                } else {
                    v16 = 1064011039;
                    this.O.addArc(this.f1, 0, ((((float) 360) * v3_68) / v14_0));
                }
            }
            this.W.setShadowLayer(1101004800, 0, 0, this.a1);
            p18.drawPath(v0.O, v0.W);
            v0.W.setShadowLayer(1106247680, 0, 0, v0.b1);
            p18.drawPath(this.O, this.W);
        }
        this.D.setStyle(v5_22);
        this.D.setStrokeCap(v6_14);
        this.D.setStrokeJoin(v7_14);
        this.D.setStrokeWidth(v2_23);
        this.J.rewind();
        if (!this.s) {
            this.J.addArc(this.f1, 0, ((((float) -360) * this.A) / this.z));
        } else {
            this.J.addArc(this.f1, 0, ((((float) 360) * this.A) / this.z));
        }
        p18.drawPath(this.J, this.D);
        this.E.setStyle(v5_22);
        this.E.setStrokeCap(v6_14);
        this.E.setStrokeJoin(v7_14);
        this.E.setStrokeWidth(v2_23);
        if (!this.s) {
            android.graphics.Paint v3_21 = this.E;
            android.graphics.Paint v14_5 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_5);
            int v15_7 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_7);
            v3_21.setColor(v14_5[(v15_7.length - 1)]);
        } else {
            android.graphics.Paint v3_22 = this.E;
            android.graphics.Paint v14_7 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_7);
            v3_22.setColor(v14_7[0]);
        }
        this.K.rewind();
        this.K.addArc(this.f1, 0, 1065353216);
        p18.drawPath(v0.K, v0.E);
        this.F.setStyle(v5_22);
        this.F.setStrokeCap(v6_14);
        this.F.setStrokeJoin(v7_14);
        this.F.setStrokeWidth(v2_23);
        if (!this.s) {
            android.graphics.Path v2_2 = this.F;
            android.graphics.Paint v3_30 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_30);
            v2_2.setColor(v3_30[0]);
        } else {
            android.graphics.Path v2_3 = this.F;
            android.graphics.Paint v3_32 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_32);
            float v5_0 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_0);
            v2_3.setColor(v3_32[(v5_0.length - 1)]);
        }
        android.graphics.Path v2_4 = this.A;
        android.graphics.Paint v3_35 = this.z;
        if ((v2_4 / v3_35) > 1063675494) {
            if ((this.c1) && ((v2_4 / v3_35) > v16)) {
                this.O.rewind();
                if (!this.s) {
                    this.O.addArc(this.f1, ((((float) -360) * (this.A / this.z)) + ((float) 1)), -1082130432);
                } else {
                    this.O.addArc(this.f1, ((((float) 360) * (this.A / this.z)) - ((float) 1)), 1065353216);
                }
                this.W.setShadowLayer(1101004800, 0, 0, this.a1);
                p18.drawPath(v0.O, v0.W);
                v0.W.setShadowLayer(1106247680, 0, 0, v0.b1);
                p18.drawPath(this.O, this.W);
            }
            this.L.rewind();
            if (!this.s) {
                this.L.addArc(this.f1, -1012793344, (((float) -360) * ((this.A / this.z) - 1063675494)));
            } else {
                this.L.addArc(this.f1, 1134690304, (((float) 360) * ((this.A / this.z) - 1063675494)));
            }
            p18.drawPath(this.L, this.F);
        }
        if (this.C) {
            p18.rotate(1119092736, this.o, this.p);
            this.l(p18);
        }
        return;
    }

    private final void n(android.graphics.Canvas p14)
    {
        float v0_0 = this.o;
        p14.drawCircle(v0_0, this.p, (v0_0 - this.l), this.G);
        if (this.l > 0) {
            this.M.rewind();
            android.graphics.Canvas v1_1 = this.o;
            this.M.addCircle(v1_1, this.p, (v1_1 - (this.l / ((float) 2))), android.graphics.Path$Direction.CW);
            p14.drawPath(this.M, this.I);
        }
        android.graphics.Canvas v1_11;
        p14.rotate(-1028390912, this.o, this.p);
        float v0_5 = this.g1;
        android.graphics.Canvas v1_4 = this.l;
        v0_5.left = v1_4;
        v0_5.top = v1_4;
        v0_5.right = (((float) this.getWidth()) - this.l);
        this.g1.bottom = (((float) this.getHeight()) - this.l);
        if (!this.s) {
            v1_11 = p14;
            p14.drawArc(this.g1, 0, ((((float) -360) * this.A) / this.z), 1, this.D);
        } else {
            v1_11 = p14;
            p14.drawArc(this.g1, 0, ((((float) 360) * this.A) / this.z), 1, this.D);
        }
        if (this.C) {
            v1_11.rotate(1119092736, this.o, this.p);
            this.l(v1_11);
        }
        return;
    }

    private final void o(android.graphics.Canvas p10)
    {
        this.N.rewind();
        boolean v0_2 = this.e1;
        android.graphics.Paint v1_7 = this.l;
        v0_2.left = (v1_7 / ((float) 2));
        v0_2.top = (v1_7 / ((float) 2));
        v0_2.right = (((float) this.getWidth()) - (this.l / ((float) 2)));
        this.e1.bottom = (((float) this.getHeight()) - (this.l / ((float) 2)));
        boolean v0_3 = this.N;
        android.graphics.Paint v1_6 = this.e1;
        int v3_4 = this.y;
        float[] v4 = 0;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
            v3_4 = 0;
        }
        android.graphics.Path$Direction v6 = android.graphics.Path$Direction.CW;
        v0_3.addRoundRect(v1_6, v3_4, v6);
        p10.drawPath(this.N, this.G);
        if (this.l > 0) {
            this.M.rewind();
            boolean v0_8 = this.M;
            android.graphics.Paint v1_10 = this.e1;
            int v3_5 = this.y;
            if (v3_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
                v3_5 = 0;
            }
            v0_8.addRoundRect(v1_10, v3_5, v6);
            p10.drawPath(this.M, this.I);
        }
        this.J.rewind();
        boolean v0_11 = this.e1;
        v0_11.left = this.l;
        float v8 = this.l;
        v0_11.top = ((((float) this.getHeight()) - ((this.A / this.z) * (((float) this.getHeight()) - (((float) 2) * v8)))) - v8);
        this.e1.right = (((float) this.getWidth()) - this.l);
        this.e1.bottom = (((float) this.getHeight()) - this.l);
        boolean v0_14 = this.J;
        android.graphics.Paint v1_24 = this.e1;
        float[] v2_5 = this.y;
        if (v2_5 != null) {
            v4 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRadii");
        }
        v0_14.addRoundRect(v1_24, v4, v6);
        p10.drawPath(this.J, this.D);
        if (this.C) {
            this.l(p10);
        }
        return;
    }

    private final void p()
    {
        this.setLayerType(2, 0);
        float v2_4 = android.graphics.Paint$Style.FILL;
        this.D.setStyle(v2_4);
        this.G.setColor(this.a);
        this.I.setColor(this.k);
        this.I.setStyle(android.graphics.Paint$Style.STROKE);
        this.I.setStrokeWidth(this.l);
        this.H.setColor(this.n);
        this.H.setStyle(v2_4);
        this.H.setTextSize(this.m);
        float v1_6 = this.r;
        if (v1_6 > 0) {
            this.x = v1_6;
            this.w = v1_6;
            this.v = v1_6;
            this.u = v1_6;
        }
        float v1_8 = this.u;
        float v2_3 = this.v;
        float v3_4 = this.x;
        float v4 = this.w;
        float[] v5_1 = new float[8];
        v5_1[0] = v1_8;
        v5_1[1] = v1_8;
        v5_1[2] = v2_3;
        v5_1[3] = v2_3;
        v5_1[4] = v3_4;
        v5_1[5] = v3_4;
        v5_1[6] = v4;
        v5_1[7] = v4;
        this.y = v5_1;
        return;
    }

    private final void q(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        android.content.res.TypedArray v5_2 = p5.getTheme().obtainStyledAttributes(p6, com.yunke.enterprise.R$styleable.SmartProgressBar, p7, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "context.theme.obtainStyl…,\n            0\n        )");
        this.z = v5_2.getFloat(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_max, 1120403456);
        this.A = v5_2.getFloat(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress, 0);
        this.d = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_start_color, -16776961);
        this.e = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_center_color, -16776961);
        this.f = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_end_color, -16776961);
        this.g = v5_2.getResourceId(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_colors, 0);
        this.h = v5_2.getResourceId(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_positions, 0);
        this.a = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_bar_bg_color, -1);
        this.b = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_bar_bg_gradient, 0);
        this.c = v5_2.getFloat(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_progress_bar_bg_alpha, 1065353216);
        this.C = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_show_percent_text, 0);
        this.B = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_show_percent_sign, 0);
        this.t = String.valueOf(v5_2.getString(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_text));
        this.n = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_percent_text_color, -16777216);
        this.m = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_percent_text_size, 1097859072);
        this.k = v5_2.getColor(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_border_color, -65536);
        this.l = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_border_width, 0);
        this.r = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_radius, 0);
        this.s = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_clockwise, 1);
        this.u = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_top_left_radius, 0);
        this.v = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_top_right_radius, 0);
        this.w = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_bottom_left_radius, 0);
        this.x = v5_2.getDimension(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_bottom_right_radius, 0);
        this.q = v5_2.getInt(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_shape_style, 0);
        this.P = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_animated, 1);
        this.R = ((long) v5_2.getInt(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_animated_duration, 1000));
        this.c1 = v5_2.getBoolean(com.yunke.enterprise.R$styleable.SmartProgressBar_spb_show_shadow, 0);
        if (this.z <= 0) {
            this.z = 1120403456;
        }
        float v6_18 = this.A;
        float v7_1 = this.z;
        if (v6_18 <= v7_1) {
            if (v6_18 < 0) {
                this.A = 0;
            }
        } else {
            this.A = v7_1;
        }
        v5_2.recycle();
        return;
    }

    private final boolean r()
    {
        return this.Q.isRunning();
    }

    private static final void s(com.yunke.view.SmartProgressBar p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.postInvalidate();
        return;
    }

    private final void t()
    {
        this.Q.pause();
        return;
    }

    public final com.yunke.view.SmartProgressBar A(boolean p1)
    {
        this.s = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar B(long p1)
    {
        this.R = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar C(boolean p1)
    {
        this.P = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar D(boolean p1)
    {
        this.B = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar E(boolean p1)
    {
        this.C = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar F(float p1)
    {
        this.z = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar G(int p2)
    {
        this.n = p2;
        this.H.setColor(p2);
        return this;
    }

    public final com.yunke.view.SmartProgressBar H(float p2)
    {
        this.m = p2;
        this.H.setTextSize(p2);
        return this;
    }

    public final com.yunke.view.SmartProgressBar I(float p3, long p4, long p6)
    {
        if (this.P) {
            p6 = (this.R + ((long) 1000));
        }
        this.postDelayed(new com.yunke.view.h(this, p3, p4), p6);
        return this;
    }

    public final com.yunke.view.SmartProgressBar L(float p3)
    {
        this.c = p3;
        this.G.setAlpha(((int) (p3 * ((float) 255))));
        return this;
    }

    public final com.yunke.view.SmartProgressBar M(int p2)
    {
        this.a = p2;
        this.G.setColor(p2);
        return this;
    }

    public final com.yunke.view.SmartProgressBar N(boolean p1)
    {
        this.b = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar O(int p1)
    {
        this.e = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar P(int p5)
    {
        this.g = p5;
        try {
            if (p5 != null) {
                String[] v5_1 = this.getContext().getResources().getStringArray(p5);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "context.resources.getStr…ray(mProgressColorsResId)");
                int v0_1 = new int[v5_1.length];
                this.i = v0_1;
                int v0_2 = v5_1.length;
                int v1 = 0;
                while (v1 < v0_2) {
                    int[] v2 = this.i;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                    v2[v1] = android.graphics.Color.parseColor(v5_1[v1]);
                    v1++;
                }
            }
        } catch (Exception) {
        }
        return this;
    }

    public final com.yunke.view.SmartProgressBar Q(int p1)
    {
        this.f = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar R(int p6)
    {
        this.h = p6;
        try {
            if (p6 != null) {
                int[] v6_1 = this.getContext().getResources().getIntArray(p6);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "context.resources.getInt…(mProgressPositionsResId)");
                int v0_1 = new float[v6_1.length];
                this.j = v0_1;
                int v0_2 = v6_1.length;
                int v1 = 0;
                while (v1 < v0_2) {
                    float[] v2 = this.j;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
                    v2[v1] = (((float) v6_1[v1]) / 1120403456);
                    v1++;
                }
            }
        } catch (Exception) {
        }
        return this;
    }

    public final com.yunke.view.SmartProgressBar S(int p1)
    {
        this.d = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar T(float p2)
    {
        this.post(new com.yunke.view.g(this, p2));
        return this;
    }

    public final com.yunke.view.SmartProgressBar V(float[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mRadii");
        this.y = p2;
        return this;
    }

    public final com.yunke.view.SmartProgressBar W(float p1)
    {
        this.r = p1;
        this.X(p1, p1, p1, p1);
        return this;
    }

    public final com.yunke.view.SmartProgressBar X(float p1, float p2, float p3, float p4)
    {
        this.u = p1;
        this.v = p2;
        this.x = p3;
        this.w = p4;
        return this;
    }

    public final com.yunke.view.SmartProgressBar Y(int p1)
    {
        this.q = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar Z(boolean p1)
    {
        this.c1 = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar f(android.animation.Animator$AnimatorListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "progressAnimatorListener");
        this.U.add(p2);
        return this;
    }

    public final com.yunke.view.SmartProgressBar g(android.animation.ValueAnimator$AnimatorUpdateListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "progressAnimatorUpdateListener");
        this.V.add(p2);
        return this;
    }

    public final float getMax()
    {
        return this.z;
    }

    public final float getProgress()
    {
        return this.A;
    }

    public boolean hasOverlappingRendering()
    {
        return 0;
    }

    public final void i()
    {
        android.animation.ValueAnimator v0 = this.T;
        v0.removeAllUpdateListeners();
        v0.removeAllListeners();
        v0.cancel();
        return;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "animation");
        com.yunke.view.j v3_4 = p3.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4, "null cannot be cast to non-null type kotlin.Float");
        com.yunke.view.j v3_1 = ((Float) v3_4).floatValue();
        int v0_1 = this.z;
        if (v3_1 < v0_1) {
            v0_1 = 0;
            if (v3_1 <= 0) {
                v3_1 = v0_1;
            }
        }
        this.A = v3_1;
        this.post(new com.yunke.view.j(this));
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        if (this.P) {
            this.a0();
        }
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.h();
        this.i();
        return;
    }

    protected void onDraw(android.graphics.Canvas p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canvas");
        p3.save();
        int v0_1 = this.q;
        if (v0_1 == 0) {
            this.k(p3);
        } else {
            if (v0_1 == 1) {
                this.o(p3);
            } else {
                if (v0_1 == 2) {
                    this.m(p3);
                } else {
                    if (v0_1 == 3) {
                        this.n(p3);
                    }
                }
            }
        }
        p3.restore();
        super.onDraw(p3);
        return;
    }

    protected void onMeasure(int p5, int p6)
    {
        int v0 = android.view.View$MeasureSpec.getMode(p5);
        int v5_1 = android.view.View$MeasureSpec.getSize(p5);
        int v1 = android.view.View$MeasureSpec.getMode(p6);
        int v6_1 = android.view.View$MeasureSpec.getSize(p6);
        if ((v0 == -2147483648) || (v0 == 0)) {
            v5_1 = this.j(1120403456);
        }
        int v5_2 = Integer.valueOf(v5_1);
        if ((v1 == -2147483648) || (v1 == 0)) {
            v6_1 = this.j(1120403456);
        }
        int v5_3 = kotlin.TuplesKt.to(v5_2, Integer.valueOf(v6_1));
        this.setMeasuredDimension(((Number) v5_3.component1()).intValue(), ((Number) v5_3.component2()).intValue());
        return;
    }

    public void onRestoreInstanceState(android.os.Parcelable p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "state");
        super.onRestoreInstanceState(((com.yunke.view.SmartProgressBar$SavedState) p10).getSuperState());
        com.yunke.view.SmartProgressBar.J(this, ((com.yunke.view.SmartProgressBar$SavedState) p10).a(), 0, 0, 6, 0);
        return;
    }

    public android.os.Parcelable onSaveInstanceState()
    {
        int v1_0;
        float v0_0 = super.onSaveInstanceState();
        if (v0_0 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = new com.yunke.view.SmartProgressBar$SavedState(v0_0);
        }
        if (v1_0 != 0) {
            v1_0.b(this.getProgress());
            return v1_0;
        } else {
            return v1_0;
        }
    }

    protected void onSizeChanged(int p10, int p11, int p12, int p13)
    {
        super.onSizeChanged(p10, p11, p12, p13);
        this.o = (((float) this.getWidth()) / ((float) 2));
        this.p = (((float) this.getHeight()) / ((float) 2));
        this.P(this.g);
        this.R(this.h);
        if (this.i == null) {
            float v2_1 = new int[5];
            this.i = v2_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            v2_1[0] = this.d;
            float v2_2 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            v2_2[1] = this.d;
            float v2_3 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
            v2_3[2] = this.e;
            float v2_4 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
            v2_4[3] = this.f;
            float v2_5 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
            v2_5[4] = this.f;
            android.graphics.SweepGradient v10_28 = new float[5];
            this.j = v10_28;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_28);
            v10_28[0] = 0;
            android.graphics.SweepGradient v10_29 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_29);
            v10_29[1] = 1036831949;
            android.graphics.SweepGradient v10_30 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_30);
            v10_30[2] = 1056964608;
            android.graphics.SweepGradient v10_31 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_31);
            v10_31[3] = 1063675494;
            android.graphics.SweepGradient v10_33 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_33);
            v10_33[4] = 1065353216;
        }
        android.graphics.SweepGradient v10_34 = this.q;
        if (v10_34 == null) {
            float v2_10 = this.l;
            android.graphics.Matrix v11_21 = this.l;
            float v3_6 = ((((float) this.getHeight()) - (v11_21 * ((float) 2))) / ((float) 2));
            float v4_3 = (v11_21 + ((this.A / this.z) * (((float) this.getWidth()) - (this.l * ((float) 2)))));
            int[] v5_2 = ((((float) this.getHeight()) - (this.l * ((float) 2))) / ((float) 2));
            float[] v6_1 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
            this.D.setShader(new android.graphics.LinearGradient(v2_10, v3_6, v4_3, v5_2, v6_1, this.j, android.graphics.Shader$TileMode.MIRROR));
            return;
        } else {
            if (v10_34 == 1) {
                float v1_0 = ((((float) this.getWidth()) - (this.l * ((float) 2))) / ((float) 2));
                float v2_0 = (((float) this.getHeight()) - this.l);
                float v3_0 = ((((float) this.getWidth()) - (this.l * ((float) 2))) / ((float) 2));
                float v4_0 = this.l;
                float v4_1 = ((((float) this.getHeight()) - ((this.A / this.z) * (((float) this.getHeight()) - (((float) 2) * v4_0)))) - v4_0);
                int[] v5_0 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_0);
                this.D.setShader(new android.graphics.LinearGradient(v1_0, v2_0, v3_0, v4_1, v5_0, this.j, android.graphics.Shader$TileMode.MIRROR));
                return;
            } else {
                if (v10_34 == 2) {
                    if (!this.s) {
                        this.w();
                    }
                    android.graphics.Matrix v11_9 = this.i;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_9);
                    android.graphics.SweepGradient v10_20 = new android.graphics.SweepGradient(0, 0, v11_9, this.j);
                    this.D.setShader(v10_20);
                    if (this.b) {
                        this.G.setShader(v10_20);
                        this.G.setAlpha(((int) (this.c * ((float) 255))));
                    }
                    android.graphics.Matrix v11_15 = new android.graphics.Matrix();
                    v11_15.setTranslate(this.o, this.p);
                    v10_20.setLocalMatrix(v11_15);
                    return;
                } else {
                    if (v10_34 == 3) {
                        if (!this.s) {
                            this.w();
                        }
                        android.graphics.Matrix v11_16 = this.i;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_16);
                        android.graphics.SweepGradient v10_24 = new android.graphics.SweepGradient(0, 0, v11_16, 0);
                        this.D.setShader(v10_24);
                        android.graphics.Matrix v11_19 = new android.graphics.Matrix();
                        v11_19.setTranslate(this.o, this.p);
                        v10_24.setLocalMatrix(v11_19);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void u()
    {
        this.T.pause();
        return;
    }

    public final void v()
    {
        this.T.resume();
        return;
    }

    public final com.yunke.view.SmartProgressBar w()
    {
        int[] v0_0 = this.i;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int[] v0_2 = new int[v0_0.length];
            int v1_0 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            int v1_1 = v1_0.length;
            int v2 = 0;
            while (v2 < v1_1) {
                int v3_0 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
                int v3_3 = ((v3_0.length - 1) - v2);
                int v4_0 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                v0_2[v3_3] = v4_0[v2];
                v2++;
            }
            this.i = v0_2;
        }
        return this;
    }

    public final com.yunke.view.SmartProgressBar x(android.animation.ValueAnimator$AnimatorUpdateListener p1)
    {
        this.S = p1;
        return this;
    }

    public final com.yunke.view.SmartProgressBar y(int p2)
    {
        this.k = p2;
        this.I.setColor(p2);
        return this;
    }

    public final com.yunke.view.SmartProgressBar z(float p2)
    {
        this.l = p2;
        this.I.setStrokeWidth(p2);
        return this;
    }
}
