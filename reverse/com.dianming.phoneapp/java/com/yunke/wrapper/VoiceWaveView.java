package com.yunke.wrapper;
public final class VoiceWaveView extends android.view.View {
    private java.util.LinkedList a;
    private java.util.LinkedList b;
    private java.util.LinkedList c;
    private java.util.LinkedList d;
    private float e;
    private float f;
    private long g;
    private int h;
    private android.graphics.Paint i;
    private android.graphics.Paint j;
    private android.animation.ValueAnimator k;
    private float l;
    private android.os.Handler m;
    private final android.graphics.Path n;
    private volatile boolean o;
    private com.yunke.wrapper.WaveMode p;
    private com.yunke.wrapper.LineType q;
    private int r;
    private Runnable s;

    public VoiceWaveView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public VoiceWaveView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public VoiceWaveView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        super(p9, p10, p11);
        super.a = new java.util.LinkedList();
        super.b = new java.util.LinkedList();
        super.c = new java.util.LinkedList();
        super.d = new java.util.LinkedList();
        super.e = 1092616192;
        super.f = 1101004800;
        super.g = 200;
        super.h = -16776961;
        com.yunke.wrapper.LineType v3_1 = new float[2];
        v3_1 = {0, 1065353216};
        super.k = android.animation.ValueAnimator.ofFloat(v3_1);
        super.l = 1065353216;
        super.m = new android.os.Handler();
        super.n = new android.graphics.Path();
        com.yunke.wrapper.WaveMode v2_5 = com.yunke.wrapper.WaveMode.a;
        super.p = v2_5;
        com.yunke.wrapper.LineType v3_3 = com.yunke.wrapper.LineType.b;
        super.q = v3_3;
        super.r = 83;
        if (p10 != null) {
            android.graphics.Paint v9_5 = p9.getTheme().obtainStyledAttributes(p10, com.yunke.enterprise.R$styleable.VoiceWaveView, 0, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "context.theme.obtainStyl…eView, 0, 0\n            )");
            super.f = v9_5.getDimension(com.yunke.enterprise.R$styleable.VoiceWaveView_lineWidth, 1101004800);
            super.e = v9_5.getDimension(com.yunke.enterprise.R$styleable.VoiceWaveView_lineSpace, 1092616192);
            super.g = ((long) v9_5.getInt(com.yunke.enterprise.R$styleable.VoiceWaveView_duration, 200));
            super.r = v9_5.getInt(com.yunke.enterprise.R$styleable.VoiceWaveView_android_gravity, 83);
            super.h = v9_5.getInt(com.yunke.enterprise.R$styleable.VoiceWaveView_lineColor, -16776961);
            com.yunke.wrapper.LineType v10_15 = v9_5.getInt(com.yunke.enterprise.R$styleable.VoiceWaveView_waveMode, 0);
            if (v10_15 == null) {
                super.p = v2_5;
            } else {
                if (v10_15 == 1) {
                    super.p = com.yunke.wrapper.WaveMode.b;
                }
            }
            com.yunke.wrapper.LineType v10_18 = v9_5.getInt(com.yunke.enterprise.R$styleable.VoiceWaveView_lineType, 0);
            if (v10_18 == null) {
                super.q = v3_3;
            } else {
                if (v10_18 == 1) {
                    super.q = com.yunke.wrapper.LineType.a;
                }
            }
            v9_5.recycle();
        }
        android.graphics.Paint v9_7 = new android.graphics.Paint();
        super.i = v9_7;
        v9_7.setAntiAlias(1);
        android.graphics.Paint v9_8 = super.i;
        if (v9_8 != null) {
            v9_8.setStrokeCap(android.graphics.Paint$Cap.ROUND);
        }
        android.graphics.Paint v9_2 = new android.graphics.Paint();
        super.j = v9_2;
        v9_2.setAntiAlias(1);
        android.graphics.Paint v9_3 = super.j;
        if (v9_3 != null) {
            v9_3.setStyle(android.graphics.Paint$Style.STROKE);
            return;
        } else {
            return;
        }
    }

    public synthetic VoiceWaveView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void a(com.yunke.wrapper.VoiceWaveView p0, android.animation.ValueAnimator p1)
    {
        com.yunke.wrapper.VoiceWaveView.i(p0, p1);
        return;
    }

    public static final synthetic android.os.Handler b(com.yunke.wrapper.VoiceWaveView p0)
    {
        return p0.m;
    }

    private final void f(int p2)
    {
        if ((p2 < null) || (p2 > 100)) {
            throw new Exception("num must between 0 and 100");
        } else {
            return;
        }
    }

    private static final void i(com.yunke.wrapper.VoiceWaveView p1, android.animation.ValueAnimator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        float v2_2 = p2.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2, "null cannot be cast to non-null type kotlin.Float");
        p1.l = ((Float) v2_2).floatValue();
        p1.invalidate();
        return;
    }

    public final void c(int p2)
    {
        this.f(p2);
        this.a.add(Integer.valueOf(p2));
        return;
    }

    public final void d(int p2)
    {
        this.f(p2);
        this.c.add(Integer.valueOf(p2));
        return;
    }

    public final void e(int p2)
    {
        this.f(p2);
        this.b.add(Integer.valueOf(p2));
        return;
    }

    public final boolean g()
    {
        return this.o;
    }

    public final java.util.LinkedList getBodyWaveList()
    {
        return this.a;
    }

    public final long getDuration()
    {
        return this.g;
    }

    public final java.util.LinkedList getFooterWaveList()
    {
        return this.c;
    }

    public final java.util.LinkedList getHeaderWaveList()
    {
        return this.b;
    }

    public final int getLineColor()
    {
        return this.h;
    }

    public final android.graphics.Path getLinePath()
    {
        return this.n;
    }

    public final float getLineSpace()
    {
        return this.e;
    }

    public final com.yunke.wrapper.LineType getLineType()
    {
        return this.q;
    }

    public final float getLineWidth()
    {
        return this.f;
    }

    public final android.graphics.Paint getPaintLine()
    {
        return this.i;
    }

    public final android.graphics.Paint getPaintPathLine()
    {
        return this.j;
    }

    public final int getShowGravity()
    {
        return this.r;
    }

    public final com.yunke.wrapper.WaveMode getWaveMode()
    {
        return this.p;
    }

    public final void h()
    {
        if (!this.o) {
            this.o = 1;
            com.yunke.wrapper.VoiceWaveView$start$2 v0_8 = this.p;
            if (v0_8 != com.yunke.wrapper.WaveMode.a) {
                if (v0_8 == com.yunke.wrapper.WaveMode.b) {
                    com.yunke.wrapper.VoiceWaveView$start$2 v0_1 = new com.yunke.wrapper.VoiceWaveView$start$2(this);
                    this.s = v0_1;
                    android.os.Handler v1_0 = this.m;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type java.lang.Runnable");
                    v1_0.post(v0_1);
                }
            } else {
                this.k.setDuration(this.g);
                this.k.setRepeatMode(2);
                this.k.setRepeatCount(-1);
                this.k.addUpdateListener(new com.yunke.wrapper.a(this));
                this.k.start();
                return;
            }
        }
        return;
    }

    public final void j()
    {
        this.o = 0;
        android.animation.ValueAnimator v0_1 = this.s;
        if (v0_1 != null) {
            android.os.Handler v1 = this.m;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v1.removeCallbacks(v0_1);
        }
        this.k.cancel();
        return;
    }

    protected void onDraw(android.graphics.Canvas p15)
    {
        super.onDraw(p15);
        this.d.clear();
        this.d.addAll(this.b);
        this.d.addAll(this.a);
        this.d.addAll(this.c);
        this.n.reset();
        android.graphics.Path v0_2 = this.j;
        if (v0_2 != null) {
            v0_2.setStrokeWidth(this.f);
        }
        android.graphics.Path v0_3 = this.j;
        if (v0_3 != null) {
            v0_3.setColor(this.h);
        }
        android.graphics.Path v0_4 = this.i;
        if (v0_4 != null) {
            v0_4.setStrokeWidth(this.f);
        }
        android.graphics.Path v0_5 = this.i;
        if (v0_5 != null) {
            v0_5.setColor(this.h);
        }
        android.graphics.Path v0_8 = this.d.size();
        int v1_3 = 0;
        while (v1_3 < v0_8) {
            if ((v1_3 < this.b.size()) || (v1_3 >= (this.d.size() - this.c.size()))) {
                float v2_26 = 1065353216;
            } else {
                v2_26 = this.l;
            }
            float v9_8;
            double v5_1;
            com.yunke.wrapper.LineType v3_10 = (((((Number) this.d.get(v1_3)).doubleValue() / 4636737291354636288) * ((double) this.getMeasuredHeight())) * ((double) v2_26));
            float v2_29 = (android.view.Gravity.getAbsoluteGravity(this.r, this.getLayoutDirection()) & 7);
            float v6 = 0;
            if (v2_29 == 1) {
                float v2_33 = (((float) this.d.size()) * (this.e + this.f));
                if (v2_33 >= ((float) this.getMeasuredWidth())) {
                    com.yunke.wrapper.LineType v8_16 = this.f;
                    v5_1 = ((((float) v1_3) * (this.e + v8_16)) + (v8_16 / ((float) 2)));
                    v9_8 = v5_1;
                } else {
                    float v9_0 = this.f;
                    v5_1 = (((((float) v1_3) * (this.e + v9_0)) + (v9_0 / ((float) 2))) + ((((float) this.getMeasuredWidth()) - v2_33) / ((float) 2)));
                }
            } else {
                float v2_2;
                double v5_6;
                com.yunke.wrapper.LineType v8_4;
                if (v2_29 == 3) {
                    v2_2 = ((float) v1_3);
                    v5_6 = this.e;
                    v8_4 = this.f;
                } else {
                    if (v2_29 == 5) {
                        float v2_6 = (((float) this.d.size()) * (this.e + this.f));
                        if (v2_6 >= ((float) this.getMeasuredWidth())) {
                            v2_2 = ((float) v1_3);
                            v5_6 = this.e;
                            v8_4 = this.f;
                        } else {
                            float v9_6 = this.f;
                            v5_1 = (((((float) v1_3) * (this.e + v9_6)) + (v9_6 / ((float) 2))) + (((float) this.getMeasuredWidth()) - v2_6));
                        }
                    } else {
                        v9_8 = 0;
                        float v12_3;
                        float v2_14;
                        float v10;
                        float v11_0 = v9_8;
                        float v2_9 = (this.r & 112);
                        if (v2_9 == 16) {
                            com.yunke.wrapper.LineType v3_0 = (v3_10 / ((double) 2));
                            v6 = ((float) (((double) (this.getMeasuredHeight() / 2)) - v3_0));
                            v2_14 = ((float) (((double) (this.getMeasuredHeight() / 2)) + v3_0));
                            v12_3 = v2_14;
                            v10 = v6;
                        } else {
                            if (v2_9 == 48) {
                                v2_14 = ((float) v3_10);
                            } else {
                                if (v2_9 == 80) {
                                    v6 = ((float) (((double) this.getMeasuredHeight()) - v3_10));
                                    v2_14 = ((float) this.getMeasuredHeight());
                                } else {
                                    v10 = 0;
                                    v12_3 = 0;
                                }
                            }
                        }
                        com.yunke.wrapper.LineType v8_13;
                        if (this.q != com.yunke.wrapper.LineType.b) {
                            v8_13 = p15;
                        } else {
                            android.graphics.Paint v13 = this.i;
                            if ((v13 == null) || (p15 == null)) {
                            } else {
                                v8_13 = p15;
                                p15.drawLine(v9_8, v10, v11_0, v12_3, v13);
                            }
                        }
                        if (this.q == com.yunke.wrapper.LineType.a) {
                            if (v1_3 != 0) {
                                this.n.lineTo(v9_8, v10);
                                this.n.lineTo(((v11_0 + (this.f / ((float) 2))) + (this.e / ((float) 2))), v12_3);
                            } else {
                                this.n.moveTo(v9_8, v10);
                                this.n.lineTo(((v11_0 + (this.f / ((float) 2))) + (this.e / ((float) 2))), v12_3);
                            }
                        }
                        v1_3++;
                        p15 = v8_13;
                    }
                }
                v5_1 = ((v2_2 * (v5_6 + v8_4)) + (v8_4 / ((float) 2)));
            }
        }
        if (this.q == com.yunke.wrapper.LineType.a) {
            android.graphics.Path v15_15 = this.j;
            if ((v15_15 != null) && (p15 != null)) {
                p15.drawPath(this.n, v15_15);
            }
        }
        return;
    }

    protected void onRestoreInstanceState(android.os.Parcelable p1)
    {
        super.onRestoreInstanceState(p1);
        return;
    }

    public final void setDuration(long p1)
    {
        this.g = p1;
        return;
    }

    public final void setLineColor(int p1)
    {
        this.h = p1;
        return;
    }

    public final void setLineSpace(float p1)
    {
        this.e = p1;
        return;
    }

    public final void setLineType(com.yunke.wrapper.LineType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.q = p2;
        return;
    }

    public final void setLineWidth(float p1)
    {
        this.f = p1;
        return;
    }

    public final void setPaintLine(android.graphics.Paint p1)
    {
        this.i = p1;
        return;
    }

    public final void setPaintPathLine(android.graphics.Paint p1)
    {
        this.j = p1;
        return;
    }

    public final void setShowGravity(int p1)
    {
        this.r = p1;
        return;
    }

    public final void setWaveMode(com.yunke.wrapper.WaveMode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.p = p2;
        return;
    }
}
