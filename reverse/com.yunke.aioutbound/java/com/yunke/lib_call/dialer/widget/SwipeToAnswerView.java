package com.yunke.lib_call.dialer.widget;
public final class SwipeToAnswerView extends android.view.View {
    public static final synthetic int y;
    public kotlin.jvm.functions.Function0 a;
    public kotlin.jvm.functions.Function0 b;
    public kotlin.jvm.functions.Function1 c;
    public final android.graphics.Paint d;
    public final android.graphics.Paint e;
    public final int f;
    public final int g;
    public final int h;
    public final float i;
    public final float j;
    public final float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public float w;
    public android.animation.ValueAnimator x;

    public SwipeToAnswerView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public SwipeToAnswerView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public SwipeToAnswerView(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        p5.getClass();
        super(p5, p6, p7);
        android.graphics.Paint v7_2 = new android.graphics.Paint(1);
        v7_2.setStyle(android.graphics.Paint$Style.FILL);
        super.d = v7_2;
        float v1_6 = new android.graphics.Paint(1);
        v1_6.setStyle(android.graphics.Paint$Style.STROKE);
        v1_6.setStrokeWidth((p5.getResources().getDisplayMetrics().density * 1077936128));
        v1_6.setColor(-1);
        super.e = v1_6;
        super.f = fn0.a(p5, com.yunke.module_call.R$color.incall_answer_background);
        super.g = fn0.a(p5, com.yunke.module_call.R$color.incall_end_call_background);
        super.h = 452984831;
        float v1_2 = p5.getResources().getDisplayMetrics().density;
        super.i = v1_2;
        float v2_2 = (1106247680 * v1_2);
        super.j = v2_2;
        super.k = (v1_2 * 1107296256);
        super.l = v2_2;
        android.content.res.TypedArray v4_2 = p5.obtainStyledAttributes(p6, com.yunke.module_call.R$styleable.SwipeToAnswerView);
        v4_2.getClass();
        v4_2.recycle();
        v7_2.setColor(452984831);
        return;
    }

    public synthetic SwipeToAnswerView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void a(boolean p8, kotlin.jvm.functions.Function0 p9)
    {
        int v0_5;
        this.b();
        int v0_0 = this.o;
        fg4 v1_0 = this.w;
        if (p8 == null) {
            v0_5 = (v0_0 + (v1_0 * 1067030938));
        } else {
            v0_5 = (v0_0 - (v1_0 * 1067030938));
        }
        android.animation.ValueAnimator v8_1;
        float v4 = v0_5;
        float v5 = this.r;
        if (p8 == null) {
            v8_1 = -1082130432;
        } else {
            v8_1 = 1065353216;
        }
        int v6 = v8_1;
        float v3 = this.n;
        android.animation.ValueAnimator v8_3 = new float[2];
        v8_3 = {0, 1065353216};
        android.animation.ValueAnimator v8_4 = android.animation.ValueAnimator.ofFloat(v8_3);
        v8_4.setDuration(250);
        v8_4.setInterpolator(new android.view.animation.DecelerateInterpolator());
        v8_4.addUpdateListener(new fg4(this, v3, v4, v5, v6));
        xn4 v7_1 = new xn4;
        v7_1(1, this, p9);
        v8_4.addListener(v7_1);
        v8_4.start();
        this.x = v8_4;
        return;
    }

    public final void b()
    {
        int v0_0 = this.x;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.x = 0;
        this.t = 0;
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnAnswerListener()
    {
        return this.a;
    }

    public final kotlin.jvm.functions.Function0 getOnRejectListener()
    {
        return this.b;
    }

    public final kotlin.jvm.functions.Function1 getOnSwipeProgressListener()
    {
        return this.c;
    }

    public final void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.b();
        return;
    }

    public final void onDraw(android.graphics.Canvas p11)
    {
        p11.getClass();
        super.onDraw(p11);
        if ((this.v) || (this.t)) {
            float v1_1;
            float v0_7 = Math.abs(this.r);
            float v1_10 = this.r;
            float v3_0 = this.h;
            if (v1_10 <= 1028443341) {
                if (v1_10 >= -1119040307) {
                    v1_1 = v3_0;
                } else {
                    v1_1 = this.g;
                }
            } else {
                v1_1 = this.f;
            }
            float v2_5 = Math.min(1065353216, (1073741824 * v0_7));
            float v5 = (1065353216 - v2_5);
            float v2_6 = this.d;
            v2_6.setColor(android.graphics.Color.argb(((int) ((((float) android.graphics.Color.alpha(v1_1)) * v2_5) + (((float) android.graphics.Color.alpha(v3_0)) * v5))), ((int) ((((float) android.graphics.Color.red(v1_1)) * v2_5) + (((float) android.graphics.Color.red(v3_0)) * v5))), ((int) ((((float) android.graphics.Color.green(v1_1)) * v2_5) + (((float) android.graphics.Color.green(v3_0)) * v5))), ((int) ((((float) android.graphics.Color.blue(v1_1)) * v2_5) + (((float) android.graphics.Color.blue(v3_0)) * v5)))));
            this.l = s12.a(this.k, this.j, Math.min(1065353216, v0_7), this.j);
            if (this.s) {
                float v1_9 = this.p;
                float v0_8 = s12.a(v1_9, this.n, 1041865114, this.n);
                this.n = v0_8;
                if (Math.abs((v0_8 - v1_9)) > 1065353216) {
                    this.postInvalidateOnAnimation();
                }
            }
            p11.drawCircle(this.m, this.n, this.l, v2_6);
            p11.drawCircle(this.m, this.n, this.l, this.e);
            return;
        } else {
            return;
        }
    }

    public final void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.m = (((float) p1) / 1073741824);
        int v2_2 = (((float) p2) / 1073741824);
        this.o = v2_2;
        this.n = v2_2;
        this.p = v2_2;
        this.w = (((float) p2) * 1053609165);
        return;
    }

    public final boolean onTouchEvent(android.view.MotionEvent p6)
    {
        p6.getClass();
        if ((!this.t) && (!this.u)) {
            float v0_13 = p6.getAction();
            if (v0_13 == 0) {
                if (((float) Math.sqrt(((double) (((p6.getY() - this.o) * (p6.getY() - this.o)) + ((p6.getX() - this.m) * (p6.getX() - this.m)))))) <= (this.i * 1117782016)) {
                    this.q = p6.getY();
                    p6.getY();
                    this.s = 1;
                    this.v = 1;
                    this.u = 0;
                    this.r = 0;
                    this.b();
                    this.invalidate();
                    return 1;
                }
            } else {
                if (v0_13 != 1) {
                    if (v0_13 == 2) {
                        if (this.s) {
                            float v0_10 = (this.q - p6.getY());
                            this.r = kotlin.ranges.RangesKt.coerceIn((v0_10 / this.w), -1082130432, 1065353216);
                            us1 v6_14 = this.o;
                            float v0_12 = (v6_14 - (v0_10 * 1061997773));
                            this.p = v0_12;
                            android.animation.ValueAnimator v2_2 = this.w;
                            this.p = kotlin.ranges.RangesKt.coerceIn(v0_12, (v6_14 - v2_2), (v6_14 + v2_2));
                            us1 v6_17 = this.c;
                            if (v6_17 != null) {
                                v6_17.invoke(Float.valueOf(this.r));
                            }
                            this.invalidate();
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        if (v0_13 != 3) {
                            return super.onTouchEvent(p6);
                        }
                    }
                }
                if (this.s) {
                    this.s = 0;
                    us1 v6_19 = this.r;
                    if (v6_19 < 1051931443) {
                        if (v6_19 > -1095552205) {
                            this.b();
                            us1 v6_21 = this.n;
                            float v0_19 = this.r;
                            android.animation.ValueAnimator v2_4 = new float[2];
                            v2_4 = {0, 1065353216};
                            android.animation.ValueAnimator v2_5 = android.animation.ValueAnimator.ofFloat(v2_4);
                            v2_5.setDuration(250);
                            v2_5.setInterpolator(new android.view.animation.OvershootInterpolator(1067030938));
                            v2_5.addUpdateListener(new gg4(this, v6_21, v0_19));
                            v2_5.addListener(new us1(this, 1));
                            v2_5.start();
                            this.x = v2_5;
                            return 1;
                        } else {
                            com.yunke.lib_common.util.LogUtil.i("SwipeToAnswerView", "滑动拒绝触发");
                            this.u = 1;
                            this.a(0, new eg4(this, 1));
                            return 1;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.i("SwipeToAnswerView", "滑动接听触发");
                        this.u = 1;
                        this.a(1, new eg4(this, 0));
                        return 1;
                    }
                    return 1;
                }
            }
            return 0;
        }
        return 1;
    }

    public final void setOnAnswerListener(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        return;
    }

    public final void setOnRejectListener(kotlin.jvm.functions.Function0 p1)
    {
        this.b = p1;
        return;
    }

    public final void setOnSwipeProgressListener(kotlin.jvm.functions.Function1 p1)
    {
        this.c = p1;
        return;
    }
}
