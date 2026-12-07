package com.yunke.home.ui.digitalperson;
public final class SegmentProgressView extends android.view.View {
    public static final com.yunke.home.ui.digitalperson.SegmentProgressView$Companion m;
    public final android.graphics.Paint a;
    public final float b;
    public final float c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public android.animation.ValueAnimator j;
    public int k;
    public int l;

    static SegmentProgressView()
    {
        com.yunke.home.ui.digitalperson.SegmentProgressView.m = new com.yunke.home.ui.digitalperson.SegmentProgressView$Companion(0);
        return;
    }

    public SegmentProgressView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public SegmentProgressView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public SegmentProgressView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.a = new android.graphics.Paint(1);
        super.b = ((float) com.android.lib.base.utils.j.b(p2, 6));
        super.c = ((float) com.android.lib.base.utils.j.b(p2, 3));
        super.k = -1;
        super.l = -1;
        return;
    }

    public synthetic SegmentProgressView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void a(com.yunke.home.ui.digitalperson.SegmentProgressView p0, android.animation.ValueAnimator p1)
    {
        com.yunke.home.ui.digitalperson.SegmentProgressView.d(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.digitalperson.SegmentProgressView p0, android.animation.ValueAnimator p1)
    {
        com.yunke.home.ui.digitalperson.SegmentProgressView.e(p0, p1);
        return;
    }

    public static final void d(com.yunke.home.ui.digitalperson.SegmentProgressView p1, android.animation.ValueAnimator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        float v2_2 = p2.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2, "null cannot be cast to non-null type kotlin.Float");
        p1.i = ((Float) v2_2).floatValue();
        p1.invalidate();
        return;
    }

    public static final void e(com.yunke.home.ui.digitalperson.SegmentProgressView p1, android.animation.ValueAnimator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        float v2_2 = p2.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2, "null cannot be cast to non-null type kotlin.Float");
        p1.i = ((Float) v2_2).floatValue();
        p1.invalidate();
        return;
    }

    public final void c(int p7, int p8)
    {
        if ((p7 != this.k) || ((p8 != this.l) || (this.j == null))) {
            float[] v2_0;
            this.k = p7;
            this.l = p8;
            this.f();
            if (p8 > null) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            this.f = v2_0;
            if (p8 > null) {
                if (p8 <= 24) {
                    this.g = 0;
                    com.yunke.home.ui.digitalperson.f v8_1 = kotlin.ranges.a.l(p8, 1, 24);
                    this.d = v8_1;
                    android.animation.ValueAnimator v7_1 = kotlin.ranges.a.l(p7, 0, v8_1);
                    this.e = v7_1;
                    this.i = 1053609165;
                    if (v7_1 < this.d) {
                        android.animation.ValueAnimator v7_2 = new float[2];
                        v7_2 = {1053609165, 1065353216};
                        android.animation.ValueAnimator v7_3 = android.animation.ValueAnimator.ofFloat(v7_2);
                        v7_3.setDuration(400);
                        v7_3.setRepeatMode(2);
                        v7_3.setRepeatCount(-1);
                        v7_3.setInterpolator(new android.view.animation.LinearInterpolator());
                        v7_3.addUpdateListener(new com.yunke.home.ui.digitalperson.f(this));
                        v7_3.start();
                        this.j = v7_3;
                    }
                } else {
                    this.g = 1;
                    this.d = 0;
                    this.e = 0;
                    this.h = (((float) kotlin.ranges.a.l(p7, 0, p8)) / ((float) p8));
                }
            } else {
                this.f = 1;
                this.d = 4;
                this.e = 0;
                this.i = 0;
                float[] v2_2 = new float[2];
                v2_2[0] = 0;
                v2_2[1] = ((float) 4);
                android.animation.ValueAnimator v7_9 = android.animation.ValueAnimator.ofFloat(v2_2);
                v7_9.setDuration((((long) this.d) * 200));
                v7_9.setRepeatCount(-1);
                v7_9.setInterpolator(new android.view.animation.LinearInterpolator());
                v7_9.addUpdateListener(new com.yunke.home.ui.digitalperson.e(this));
                v7_9.start();
                this.j = v7_9;
            }
            this.invalidate();
            return;
        } else {
            this.invalidate();
            return;
        }
    }

    public final void f()
    {
        int v0_0 = this.j;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.j = 0;
        return;
    }

    public void onDetachedFromWindow()
    {
        this.f();
        super.onDetachedFromWindow();
        return;
    }

    public void onDraw(android.graphics.Canvas p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "canvas");
        if ((this.getWidth() > 0) && (this.getHeight() > 0)) {
            float v6 = ((float) this.getHeight());
            float v7 = (v6 / 1073741824);
            if (!this.g) {
                android.graphics.Paint v1_15 = this.d;
                if (v1_15 > null) {
                    android.graphics.Paint v1_16;
                    if (v1_15 <= 12) {
                        v1_16 = this.b;
                    } else {
                        v1_16 = this.c;
                    }
                    int v14_2 = this.d;
                    float v15_1 = ((((float) this.getWidth()) - (((float) (v14_2 - 1)) * v1_16)) / ((float) v14_2));
                    int v2_1 = 0;
                    while (v2_1 < v14_2) {
                        android.graphics.Paint v3_8 = ((float) v2_1);
                        float v17_1 = (v3_8 * (v15_1 + v1_16));
                        float v19_1 = (v17_1 + v15_1);
                        this.a.setShader(0);
                        if (!this.f) {
                            android.graphics.Paint v3_9 = this.e;
                            if (v2_1 >= v3_9) {
                                if (v2_1 != v3_9) {
                                    this.a.setColor(-986379);
                                    this.a.setAlpha(255);
                                } else {
                                    this.a.setColor(-16407809);
                                    this.a.setAlpha(((int) (((float) 255) * this.i)));
                                }
                            } else {
                                this.a.setShader(new android.graphics.LinearGradient(v17_1, 0, v19_1, 0, -16407809, -16619009, android.graphics.Shader$TileMode.CLAMP));
                                this.a.setAlpha(255);
                            }
                        } else {
                            android.graphics.Paint v3_19 = kotlin.ranges.a.k((1065353216 - Math.abs((this.i - (v3_8 + 1056964608)))), 0, 1065353216);
                            if (v3_19 <= 0) {
                                this.a.setColor(-986379);
                                this.a.setAlpha(255);
                            } else {
                                this.a.setColor(-16407809);
                                this.a.setAlpha(((int) (((float) 100) + (((float) 155) * v3_19))));
                            }
                        }
                        int v16_0 = v2_1;
                        p25.drawRoundRect(v17_1, 0, v19_1, v6, v7, v7, this.a);
                        v2_1 = (v16_0 + 1);
                    }
                    this.a.setShader(0);
                    this.a.setAlpha(255);
                }
            } else {
                this.a.setShader(0);
                this.a.setColor(-986379);
                this.a.setAlpha(255);
                p25.drawRoundRect(0, 0, ((float) this.getWidth()), v6, v7, v7, this.a);
                if (this.h > 0) {
                    this.a.setShader(new android.graphics.LinearGradient(0, 0, ((float) this.getWidth()), 0, -16407809, -16619009, android.graphics.Shader$TileMode.CLAMP));
                    p25.drawRoundRect(0, 0, kotlin.ranges.a.c((((float) this.getWidth()) * this.h), v6), v6, v7, v7, this.a);
                    this.a.setShader(0);
                    this.a.setAlpha(255);
                    return;
                }
            }
        }
        return;
    }
}
