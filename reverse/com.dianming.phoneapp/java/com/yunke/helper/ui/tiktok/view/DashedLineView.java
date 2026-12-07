package com.yunke.helper.ui.tiktok.view;
public class DashedLineView extends android.view.View {
    public static int c = 0;
    public static int d = 1;
    private android.graphics.Paint a;
    private int b;

    static DashedLineView()
    {
        return;
    }

    public DashedLineView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public DashedLineView(android.content.Context p9, android.util.AttributeSet p10)
    {
        super(p9, p10);
        android.graphics.Paint v9_8 = p9.getTheme().obtainStyledAttributes(p10, com.yunke.helper.ui.R$styleable.DashedLineView, 0, 0);
        try {
            float v2_0 = v9_8.getDimensionPixelSize(0, 5);
            Throwable v10_1 = v9_8.getDimensionPixelSize(1, 5);
            int v5 = v9_8.getDimensionPixelSize(2, 3);
            android.graphics.DashPathEffect v4_1 = v9_8.getColor(3, -16777216);
            super.b = v9_8.getInt(4, com.yunke.helper.ui.tiktok.view.DashedLineView.c);
            v9_8.recycle();
            android.graphics.Paint v9_2 = new android.graphics.Paint();
            super.a = v9_2;
            v9_2.setAntiAlias(1);
            super.a.setColor(v4_1);
            super.a.setStyle(android.graphics.Paint$Style.STROKE);
            super.a.setStrokeWidth(((float) v5));
            android.graphics.Paint v9_6 = super.a;
            Throwable v10_2 = ((float) v10_1);
            float[] v0_1 = new float[2];
            v0_1[0] = ((float) v2_0);
            v0_1[1] = v10_2;
            v9_6.setPathEffect(new android.graphics.DashPathEffect(v0_1, 0));
            return;
        } catch (Throwable v10_4) {
            v9_6.recycle();
            throw v10_4;
        }
    }

    protected void onDraw(android.graphics.Canvas p17)
    {
        if (this.b != com.yunke.helper.ui.tiktok.view.DashedLineView.c) {
            float v11 = (((float) this.getWidth()) * 1056964608);
            p17.drawLine(v11, 0, v11, ((float) this.getHeight()), this.a);
            return;
        } else {
            float v6 = (((float) this.getHeight()) * 1056964608);
            p17.drawLine(0, v6, ((float) this.getWidth()), v6, this.a);
            return;
        }
    }

    public void setBgColor(int p2)
    {
        this.a.setColor(p2);
        this.invalidate();
        return;
    }
}
