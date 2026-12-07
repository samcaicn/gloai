package com.yunke.view;
public final class AudioWaveView extends android.view.View {
    private int a;
    private float b;
    private float c;
    private int d;
    private final android.graphics.Paint e;
    private float[] f;
    private boolean g;
    private float h;
    private long i;
    private final com.yunke.view.AudioWaveView$updateRunnable$1 j;

    public AudioWaveView(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        this(p3, 0, 2, 0);
        return;
    }

    public AudioWaveView(android.content.Context p3, android.util.AttributeSet p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        super(p3, p4);
        super.a = 30;
        super.b = 1092616192;
        super.c = 1086324736;
        super.d = android.graphics.Color.parseColor("#448AFF");
        com.yunke.view.AudioWaveView$updateRunnable$1 v3_3 = new android.graphics.Paint(1);
        v3_3.setStyle(android.graphics.Paint$Style.FILL);
        v3_3.setColor(super.d);
        super.e = v3_3;
        com.yunke.view.AudioWaveView$updateRunnable$1 v3_4 = super.a;
        float[] v4_4 = new float[v3_4];
        int v0_1 = 0;
        while (v0_1 < v3_4) {
            v4_4[v0_1] = super.getRandomHeight();
            v0_1++;
        }
        super.f = v4_4;
        super.h = 1065353216;
        super.i = 120;
        super.j = new com.yunke.view.AudioWaveView$updateRunnable$1(super);
        return;
    }

    public synthetic AudioWaveView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic long a(com.yunke.view.AudioWaveView p2)
    {
        return p2.i;
    }

    public static final synthetic boolean b(com.yunke.view.AudioWaveView p0)
    {
        return p0.g;
    }

    public static final synthetic void c(com.yunke.view.AudioWaveView p0)
    {
        p0.h();
        return;
    }

    private final void d(int p4)
    {
        if (p4 > 0) {
            int v4_4 = kotlin.ranges.RangesKt.coerceAtLeast(((int) (((float) p4) / (this.b + this.c))), 1);
            this.a = v4_4;
            float[] v0_0 = new float[v4_4];
            int v1_0 = 0;
            while (v1_0 < v4_4) {
                v0_0[v1_0] = this.getRandomHeight();
                v1_0++;
            }
            this.f = v0_0;
            return;
        } else {
            return;
        }
    }

    private final float getRandomHeight()
    {
        return ((kotlin.random.Random.Default.nextFloat() * 1061997773) + 1045220557);
    }

    private final void h()
    {
        float v1_4 = this.a;
        int v2 = 0;
        if (this.f.length != v1_4) {
            int v0_3 = new float[v1_4];
            float[] v3_3 = 0;
            while (v3_3 < v1_4) {
                v0_3[v3_3] = this.getRandomHeight();
                v3_3++;
            }
            this.f = v0_3;
        }
        int v0_2 = this.f.length;
        while (v2 < v0_2) {
            this.f[v2] = Math.min(1065353216, (((kotlin.random.Random.Default.nextFloat() * 1061997773) + 1045220557) * this.h));
            v2++;
        }
        return;
    }

    public final boolean e()
    {
        return this.g;
    }

    public final void f()
    {
        if (!this.g) {
            this.g = 1;
            this.post(this.j);
            return;
        } else {
            return;
        }
    }

    public final void g()
    {
        this.g = 0;
        this.removeCallbacks(this.j);
        this.invalidate();
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.g();
        return;
    }

    protected void onDraw(android.graphics.Canvas p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "canvas");
        float v0_3 = (((float) this.getHeight()) / 1073741824);
        int v2 = this.a;
        int v3 = 0;
        while (v3 < v2) {
            android.graphics.Paint v4_1 = (((float) v3) * (this.b + this.c));
            int v5_5 = ((this.f[v3] * ((float) this.getHeight())) / ((float) 2));
            p10.drawRoundRect(new android.graphics.RectF(v4_1, (v0_3 - v5_5), (this.b + v4_1), (v5_5 + v0_3)), 1084227584, 1084227584, this.e);
            v3++;
        }
        return;
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.d(p1);
        return;
    }

    public final void setAnimationInterval(long p1)
    {
        this.i = p1;
        return;
    }

    public final void setBarColor(int p2)
    {
        this.d = p2;
        this.e.setColor(p2);
        this.invalidate();
        return;
    }

    public final void setBarColorRes(int p2)
    {
        this.setBarColor(androidx.core.content.ContextCompat.getColor(this.getContext(), p2));
        return;
    }

    public final void setVolumeLevel(float p3)
    {
        this.h = kotlin.ranges.RangesKt.coerceIn(p3, 1045220557, 1077936128);
        return;
    }
}
