package com.yunke.helper.wechatimageslicer;
public class LiquidCircleView extends android.view.View {
    private static final int h = 1000;
    private static final int i = 255;
    private static final int j = 4280466223;
    private android.graphics.Paint a;
    private float b;
    private float c;
    private float d;
    private float e;
    private long f;
    private android.graphics.RectF g;

    public LiquidCircleView(android.content.Context p3)
    {
        super(p3);
        super.f = 0;
        super.g = 0;
        super.a(p3);
        return;
    }

    public LiquidCircleView(android.content.Context p3, android.util.AttributeSet p4)
    {
        super(p3, p4);
        super.f = 0;
        super.g = 0;
        super.a(p3);
        return;
    }

    public LiquidCircleView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.f = 0;
        super.g = 0;
        super.a = new android.graphics.Paint();
        super.a(p1);
        return;
    }

    private void a(android.content.Context p3)
    {
        android.graphics.RectF v3_1 = new android.graphics.Paint();
        this.a = v3_1;
        v3_1.setStyle(android.graphics.Paint$Style.STROKE);
        this.a.setAntiAlias(1);
        this.g = new android.graphics.RectF();
        this.f = System.currentTimeMillis();
        return;
    }

    protected void onDraw(android.graphics.Canvas p18)
    {
        com.yunke.helper.wechatimageslicer.LiquidCircleView v0 = this;
        float v2_2 = System.currentTimeMillis();
        this.a.setColor(-1);
        this.a.setAlpha(240);
        this.a.setStyle(android.graphics.Paint$Style.STROKE);
        v0.a.setStrokeWidth(v0.e);
        p18.drawCircle((v0.b / 1073741824), (v0.c / 1073741824), (v0.d / 1073741824), v0.a);
        this.a.setAlpha(255);
        this.a.setColor(-14501073);
        float v2_8 = (((((float) ((v2_2 - this.f) % 1000)) * 1065353216) / 1148846080) * 1135869952);
        double v9_1 = (v2_8 - 1119092736);
        if (v2_8 >= 1127481344) {
            v2_8 = (1135869952 - v2_8);
        }
        float v4_12 = v2_8;
        long v10_0 = (v4_12 / 1073741824);
        float v3_3 = (v9_1 - v10_0);
        p18.drawArc(this.g, v3_3, v4_12, 0, this.a);
        float v4_13 = ((double) (this.d / 1073741824));
        float v2_14 = ((((double) (v3_3 + 1119092736)) * 4614256656552045848) / 4640537203540230144);
        float v6_5 = ((float) ((Math.sin(v2_14) * v4_13) + ((double) (this.b / 1073741824))));
        float v2_17 = ((float) (((double) (this.c / 1073741824)) - (Math.cos(v2_14) * v4_13)));
        android.graphics.Paint v7_10 = ((((double) ((v9_1 + v10_0) + 1119092736)) * 4614256656552045848) / 4640537203540230144);
        float v3_7 = ((float) ((Math.sin(v7_10) * v4_13) + ((double) (this.b / 1073741824))));
        float v4_1 = ((float) (((double) (this.c / 1073741824)) - (v4_13 * Math.cos(v7_10))));
        this.a.setStyle(android.graphics.Paint$Style.FILL);
        p18.drawCircle(v6_5, v2_17, (this.e / 1073741824), this.a);
        p18.drawCircle(v3_7, v4_1, (this.e / 1073741824), this.a);
        if (this.isShown()) {
            this.invalidate();
        }
        return;
    }

    protected void onMeasure(int p5, int p6)
    {
        float v0_1;
        super.onMeasure(p5, p6);
        this.b = ((float) this.getMeasuredWidth());
        this.b = ((float) this.getMeasuredWidth());
        int v5_2 = ((float) this.getMeasuredHeight());
        this.c = v5_2;
        float v6_1 = this.b;
        if (v6_1 >= v5_2) {
            v0_1 = v5_2;
        } else {
            v0_1 = v6_1;
        }
        float v0_2 = (v0_1 * 1061997773);
        this.d = v0_2;
        android.graphics.RectF v1_1 = this.g;
        v1_1.left = ((v6_1 - v0_2) / 1073741824);
        v1_1.right = ((v6_1 + v0_2) / 1073741824);
        v1_1.top = ((v5_2 - v0_2) / 1073741824);
        v1_1.bottom = ((v5_2 + v0_2) / 1073741824);
        this.e = (v0_2 / 1092616192);
        return;
    }
}
