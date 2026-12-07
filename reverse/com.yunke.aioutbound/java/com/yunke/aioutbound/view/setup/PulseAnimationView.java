package com.yunke.aioutbound.view.setup;
public final class PulseAnimationView extends android.view.View {
    public static final synthetic int e;
    public final long a;
    public final android.graphics.Paint b;
    public final java.util.ArrayList c;
    public android.animation.AnimatorSet d;

    public PulseAnimationView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public PulseAnimationView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public PulseAnimationView(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        p3.getClass();
        super(p3, p4, p5);
        super.a = 400;
        java.util.ArrayList v3_5 = new android.graphics.Paint(1);
        v3_5.setStyle(android.graphics.Paint$Style.STROKE);
        v3_5.setStrokeWidth(1077936128);
        v3_5.setColor(-16550401);
        super.b = v3_5;
        java.util.ArrayList v3_2 = new java.util.ArrayList(3);
        int v5_1 = 0;
        while (v5_1 < 3) {
            wm3 v0_1 = new wm3();
            v0_1.a = 1056964608;
            v0_1.b = 1061997773;
            v3_2.add(v0_1);
            v5_1++;
        }
        super.c = v3_2;
        return;
    }

    public synthetic PulseAnimationView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void onDetachedFromWindow()
    {
        int v0_0 = this.d;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.d = 0;
        super.onDetachedFromWindow();
        return;
    }

    public final void onDraw(android.graphics.Canvas p10)
    {
        p10.getClass();
        super.onDraw(p10);
        float v0_2 = (((float) this.getWidth()) / 1073741824);
        float v2_0 = (((float) this.getHeight()) / 1073741824);
        float v1_3 = (((float) Math.min(this.getWidth(), this.getHeight())) / 1086324736);
        java.util.ArrayList v3_2 = this.c;
        int v4 = v3_2.size();
        int v5 = 0;
        while (v5 < v4) {
            float v6_0 = v3_2.get(v5);
            v5++;
            float v6_1 = ((wm3) v6_0);
            android.graphics.Paint v8_1 = this.b;
            v8_1.setAlpha(((int) (v6_1.b * 1132396544)));
            p10.drawCircle(v0_2, v2_0, (v6_1.a * v1_3), v8_1);
        }
        return;
    }
}
