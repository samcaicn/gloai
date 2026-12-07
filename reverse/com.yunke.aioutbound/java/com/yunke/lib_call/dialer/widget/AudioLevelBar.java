package com.yunke.lib_call.dialer.widget;
public final class AudioLevelBar extends android.view.View {
    public static final float[] g;
    public final float[] a;
    public final float[] b;
    public final android.animation.ValueAnimator[] c;
    public final android.graphics.Paint d;
    public final android.graphics.RectF e;
    public int f;

    static AudioLevelBar()
    {
        float[] v0_1 = new float[4];
        v0_1 = {1060320051, 1065353216, 1057803469, 1062836634};
        com.yunke.lib_call.dialer.widget.AudioLevelBar.g = v0_1;
        return;
    }

    public AudioLevelBar(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AudioLevelBar(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AudioLevelBar(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        p5.getClass();
        super(p5, p6, p7);
        super.a = com.yunke.lib_call.dialer.widget.AudioLevelBar.g;
        int v0_2 = new float[4];
        android.graphics.Paint$Style v2_1 = 0;
        while (v2_1 < 4) {
            v0_2[v2_1] = 1041865114;
            v2_1++;
        }
        super.b = v0_2;
        int[] v7_1 = new android.animation.ValueAnimator[4];
        super.c = v7_1;
        int[] v7_3 = new android.graphics.Paint(1);
        v7_3.setColor(-11549705);
        v7_3.setStyle(android.graphics.Paint$Style.FILL);
        super.d = v7_3;
        super.e = new android.graphics.RectF();
        super.f = -11549705;
        if (p6 == 0) {
            return;
        } else {
            android.content.res.TypedArray v5_1 = p5.obtainStyledAttributes(p6, new int[] {16843041}));
            v5_1.getClass();
            try {
                int v6_1 = v5_1.getColor(0, 0);
            } catch (Throwable v4_1) {
                v5_1.recycle();
                throw v4_1;
            }
            if (v6_1 != 0) {
                super.setBarColor(v6_1);
            }
            v5_1.recycle();
            return;
        }
    }

    public synthetic AudioLevelBar(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void getBarColor$annotations()
    {
        return;
    }

    public final int getBarColor()
    {
        return this.f;
    }

    public final void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        android.animation.ValueAnimator[] v3_1 = this.c;
        int v0 = v3_1.length;
        int v1 = 0;
        while (v1 < v0) {
            int v2_0 = v3_1[v1];
            if (v2_0 != 0) {
                v2_0.cancel();
            }
            v3_1[v1] = 0;
            v1++;
        }
        return;
    }

    public final void onDraw(android.graphics.Canvas p12)
    {
        p12.getClass();
        float v0_2 = ((float) this.getWidth());
        float v1_1 = ((float) this.getHeight());
        float v2 = 0;
        if ((v0_2 > 0) && (v1_1 > 0)) {
            float v0_0 = (v0_2 / 1085276160);
            float v3_3 = (1056964608 * v0_0);
            float v5 = (v0_0 / 1073741824);
            int v6 = 0;
            while (v6 < 4) {
                float v7_4 = Math.max(1073741824, (this.b[v6] * v1_1));
                float v8_1 = ((v1_1 - v7_4) / 1073741824);
                android.graphics.RectF v10 = this.e;
                v10.set(v2, v8_1, (v2 + v0_0), (v7_4 + v8_1));
                p12.drawRoundRect(v10, v5, v5, this.d);
                v2 += (v0_0 + v3_3);
                v6++;
            }
        }
        return;
    }

    public final void setBarColor(int p2)
    {
        if (this.f != p2) {
            this.f = p2;
            this.d.setColor(p2);
            this.invalidate();
        }
        return;
    }

    public final void setLevel(float p7)
    {
        float v7_1 = kotlin.ranges.RangesKt.coerceIn(p7, 0, 1065353216);
        int v1_1 = 0;
        while (v1_1 < 4) {
            android.animation.ValueAnimator v2_2 = (((1062836634 * v7_1) * this.a[v1_1]) + 1041865114);
            android.animation.ValueAnimator[] v3_3 = this.c;
            kotlin.Unit v4_0 = v3_3[v1_1];
            if (v4_0 != null) {
                v4_0.cancel();
            }
            float[] v5_1 = new float[2];
            v5_1[0] = this.b[v1_1];
            v5_1[1] = v2_2;
            android.animation.ValueAnimator v2_3 = android.animation.ValueAnimator.ofFloat(v5_1);
            v2_3.setDuration(100);
            v2_3.addUpdateListener(new ji(this, v1_1));
            v2_3.start();
            v3_3[v1_1] = v2_3;
            v1_1++;
        }
        return;
    }
}
