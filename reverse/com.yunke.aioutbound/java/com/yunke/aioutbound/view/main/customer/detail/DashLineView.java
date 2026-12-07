package com.yunke.aioutbound.view.main.customer.detail;
public final class DashLineView extends android.view.View {
    public final android.graphics.Paint a;

    public DashLineView(android.content.Context p3)
    {
        p3.getClass();
        this(p3, 0, 2, 0);
        return;
    }

    public DashLineView(android.content.Context p6, android.util.AttributeSet p7)
    {
        p6.getClass();
        super(p6, p7);
        android.graphics.Paint v6_2 = new android.graphics.Paint(1);
        v6_2.setColor(android.graphics.Color.parseColor("#CECECE"));
        v6_2.setStyle(android.graphics.Paint$Style.STROKE);
        float v0_2 = super.getResources().getDisplayMetrics().density;
        v6_2.setStrokeWidth(v0_2);
        float v0_3 = (v0_2 * 1084227584);
        float[] v3_2 = new float[2];
        v3_2[0] = (1077936128 * v0_2);
        v3_2[1] = v0_3;
        v6_2.setPathEffect(new android.graphics.DashPathEffect(v3_2, 0));
        super.a = v6_2;
        return;
    }

    public synthetic DashLineView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final void onDraw(android.graphics.Canvas p9)
    {
        p9.getClass();
        float v3 = (((float) this.getWidth()) / 1073741824);
        p9.drawLine(v3, 0, v3, ((float) this.getHeight()), this.a);
        return;
    }
}
