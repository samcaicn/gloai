package com.yunke.aioutbound.view.timbre;
public final class AudioClipRangeView extends android.view.View {
    public final android.graphics.Paint a;
    public final android.graphics.RectF b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int g;
    public final int h;
    public int i;
    public float j;
    public int k;
    public int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final float[] r;
    public kotlin.jvm.functions.Function2 s;

    public AudioClipRangeView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AudioClipRangeView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AudioClipRangeView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        p2.getClass();
        super(p2, p3, p4);
        super.a = new android.graphics.Paint(1);
        super.b = new android.graphics.RectF();
        super.e = 30;
        super.f = 15;
        super.g = 30;
        super.h = com.yunke.lib_common.util.DisplayUtil.dip2px(p2, 1092616192);
        com.yunke.lib_common.util.DisplayUtil.dip2px(p2, 1114636288);
        super.m = android.graphics.Color.parseColor("#66A6FF");
        super.n = android.graphics.Color.parseColor("#40000000");
        super.o = android.graphics.Color.parseColor("#1d82ff");
        super.p = android.graphics.Color.parseColor("#2B95FD");
        super.q = android.graphics.Color.parseColor("#E3F2FD");
        float[] v3_6 = new float[100];
        int v4_3 = 0;
        while (v4_3 < 100) {
            v3_6[v4_3] = kotlin.random.Random.Default.nextFloat();
            v4_3++;
        }
        super.r = v3_6;
        return;
    }

    public synthetic AudioClipRangeView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void a(android.graphics.Canvas p13, float p14, boolean p15)
    {
        android.graphics.Paint v5 = this.a;
        int v6 = this.o;
        v5.setColor(v6);
        android.graphics.Paint$Style v7 = android.graphics.Paint$Style.FILL;
        v5.setStyle(v7);
        android.graphics.Canvas v0_11 = ((float) (this.h / 2));
        float v8 = (p14 - v0_11);
        float v9 = (p14 + v0_11);
        android.graphics.RectF v11 = this.b;
        v11.set(v8, 1082130432, v9, (((float) this.getHeight()) - 1082130432));
        p13.drawRoundRect(v11, 1082130432, 1082130432, v5);
        v5.setColor(-1);
        v5.setStrokeWidth(1073741824);
        p13.drawLine(p14, 1096810496, p14, ((((float) this.getHeight()) - 1082130432) - 1092616192), v5);
        v5.setColor(v6);
        v5.setStyle(v7);
        if (p15 == 0) {
            float v15_1 = (v8 - 1101004800);
            v11.set(v15_1, 1082130432, v8, 1107820544);
            p13.drawRoundRect(v11, 1082130432, 1082130432, v5);
            v11.set(v15_1, ((((float) this.getHeight()) - 1082130432) - 1106247680), v8, (((float) this.getHeight()) - 1082130432));
            p13.drawRoundRect(v11, 1082130432, 1082130432, v5);
            return;
        } else {
            float v1_3 = (1101004800 + v9);
            v11.set(v9, 1082130432, v1_3, 1107820544);
            p13.drawRoundRect(v11, 1082130432, 1082130432, v5);
            v11.set(v9, ((((float) this.getHeight()) - 1082130432) - 1106247680), v1_3, (((float) this.getHeight()) - 1082130432));
            p13.drawRoundRect(v11, 1082130432, 1082130432, v5);
            return;
        }
    }

    public final float b(int p2)
    {
        float v0_0 = this.c;
        if (v0_0 != 0) {
            return ((((float) p2) / ((float) v0_0)) * ((float) this.getWidth()));
        } else {
            return 0;
        }
    }

    public final int getEndTime()
    {
        return this.e;
    }

    public final int getStartTime()
    {
        return this.d;
    }

    public final void onDraw(android.graphics.Canvas p20)
    {
        android.graphics.Canvas v1_0 = p20;
        p20.getClass();
        super.onDraw(p20);
        float v7_1 = ((float) this.getWidth());
        float v8_2 = ((float) this.getHeight());
        float v3_0 = this.q;
        android.graphics.RectF v10 = this.b;
        android.graphics.Paint v6 = this.a;
        if (this.c != 0) {
            float v11 = this.b(this.d);
            float v12 = this.b(this.e);
            v6.setColor(v3_0);
            int v2_5 = android.graphics.Paint$Style.FILL;
            v6.setStyle(v2_5);
            v10.set(0, 0, v7_1, v8_2);
            p20.drawRoundRect(v10, 1090519040, 1090519040, v6);
            v6.setColor(this.p);
            v6.setStyle(v2_5);
            v6.setStrokeWidth(1073741824);
            float[] v13 = this.r;
            float v3_4 = (v8_2 / 1073741824);
            int v2_8 = v13.length;
            int v5_1 = 0;
            while (v5_1 < v2_8) {
                float v4_4 = ((((float) v5_1) * ((v7_1 - 0) / ((float) v13.length))) + 0);
                float v16_1 = (v13[v5_1] * (v8_2 * 1051931443));
                int v17 = v5_1;
                int v5_2 = v3_4;
                int v18 = v2_8;
                int v2_22 = v4_4;
                v1_0.drawLine(v2_22, (v5_2 - v16_1), v4_4, v5_2, v6);
                v3_4 = v5_2;
                v1_0 = p20;
                p20.drawLine(v2_22, v3_4, v4_4, (v5_2 + v16_1), v6);
                v5_1 = (v17 + 1);
                v2_8 = v18;
            }
            v6.setColor(this.n);
            v6.setStyle(android.graphics.Paint$Style.FILL);
            if (v11 > 0) {
                v10.set(0, 0, v11, v8_2);
                v1_0.drawRect(v10, v6);
            }
            if (v12 < v7_1) {
                v10.set(v12, 0, v7_1, v8_2);
                v1_0.drawRect(v10, v6);
            }
            v6.setColor(this.m);
            v6.setStyle(android.graphics.Paint$Style.STROKE);
            v6.setStrokeWidth(1086324736);
            v10.set((v11 + 1077936128), 1077936128, (v12 - 1077936128), (v8_2 - 1077936128));
            v1_0.drawRoundRect(v10, 1082130432, 1082130432, v6);
            this.a(v1_0, v11, 1);
            this.a(v1_0, v12, 0);
            return;
        } else {
            v6.setColor(v3_0);
            v6.setStyle(android.graphics.Paint$Style.FILL);
            v10.set(0, 0, v7_1, v8_2);
            p20.drawRoundRect(v10, 1090519040, 1090519040, v6);
            v6.setColor(-7829368);
            v6.setTextSize(((float) com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1096810496)));
            v6.setTextAlign(android.graphics.Paint$Align.CENTER);
            p20.drawText("加载中...", (v7_1 / 1073741824), (v8_2 / 1073741824), v6);
            return;
        }
    }

    public final boolean onTouchEvent(android.view.MotionEvent p11)
    {
        p11.getClass();
        int v1_1 = 0;
        if (this.c != 0) {
            Integer v0_9 = p11.getAction();
            int v2_2 = 3;
            if (v0_9 == null) {
                this.j = p11.getX();
                Integer v0_8 = p11.getX();
                p11.getY();
                if (this.c != 0) {
                    int v11_10 = this.b(this.d);
                    int v5_1 = this.b(this.e);
                    int v6_3 = ((float) com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1112014848));
                    Math.abs((v5_1 - v11_10));
                    float v7_3 = Math.abs((v0_8 - v11_10));
                    float v8_1 = Math.abs((v0_8 - v5_1));
                    if (v7_3 >= v6_3) {
                        if (v8_1 >= v6_3) {
                            if ((v0_8 <= v11_10) || (v0_8 >= v5_1)) {
                                v2_2 = 0;
                                this.i = v2_2;
                                if (v2_2 != 0) {
                                    this.k = this.d;
                                    this.l = this.e;
                                    this.getParent().requestDisallowInterceptTouchEvent(1);
                                    return 1;
                                }
                                return 0;
                            }
                        }
                    } else {
                        if ((v8_1 >= v6_3) || (v7_3 <= v8_1)) {
                            v2_2 = 1;
                        }
                    }
                    v2_2 = 2;
                }
            } else {
                if (v0_9 != 1) {
                    if (v0_9 == 2) {
                        if (this.i == 0) {
                            return 0;
                        } else {
                            int v11_21;
                            int v11_18 = (p11.getX() - this.j);
                            if ((this.c != 0) && (this.getWidth() != 0)) {
                                v11_21 = ((int) ((v11_18 / ((float) this.getWidth())) * ((float) this.c)));
                            } else {
                                v11_21 = 0;
                            }
                            Integer v0_18 = this.i;
                            int v5_2 = this.g;
                            int v6_5 = this.f;
                            if (v0_18 == 1) {
                                int v11_22 = this.e;
                                this.d = kotlin.ranges.RangesKt.coerceIn((this.k + v11_21), Math.max(0, (v11_22 - v5_2)), (v11_22 - v6_5));
                            } else {
                                if (v0_18 == 2) {
                                    int v11_1 = this.d;
                                    this.e = kotlin.ranges.RangesKt.coerceIn((this.l + v11_21), (v6_5 + v11_1), Math.min(this.c, (v11_1 + v5_2)));
                                } else {
                                    if (v0_18 == 3) {
                                        Integer v0_4 = this.l;
                                        int v2_0 = this.k;
                                        Integer v3_0 = (v0_4 - v2_0);
                                        int v2_1 = (v2_0 + v11_21);
                                        Integer v0_5 = (v0_4 + v11_21);
                                        if (v2_1 >= 0) {
                                            int v11_5 = this.c;
                                            if (v0_5 <= v11_5) {
                                                v3_0 = v0_5;
                                                v1_1 = v2_1;
                                            } else {
                                                v1_1 = (v11_5 - v3_0);
                                                v3_0 = v11_5;
                                            }
                                        }
                                        this.d = v1_1;
                                        this.e = v3_0;
                                    }
                                }
                            }
                            this.invalidate();
                            int v11_6 = this.s;
                            if (v11_6 != 0) {
                                v11_6.invoke(Integer.valueOf(this.d), Integer.valueOf(this.e));
                            }
                            return 1;
                        }
                    } else {
                        if (v0_9 != 3) {
                            return 0;
                        }
                    }
                }
                if (this.i != 0) {
                    this.i = 0;
                    this.getParent().requestDisallowInterceptTouchEvent(0);
                    return 1;
                }
            }
        }
        return 0;
    }

    public final void setOnRangeChangedListener(kotlin.jvm.functions.Function2 p1)
    {
        p1.getClass();
        this.s = p1;
        return;
    }

    public final void setTotalDuration(int p2)
    {
        this.c = p2;
        this.e = Math.min(this.g, p2);
        this.d = 0;
        this.invalidate();
        return;
    }
}
