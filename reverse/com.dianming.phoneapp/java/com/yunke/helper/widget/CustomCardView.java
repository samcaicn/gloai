package com.yunke.helper.widget;
public class CustomCardView extends android.widget.FrameLayout {
    private static final int k = 2131099870;
    private static final int l = 2131099869;
    private static final int m = 0;
    private static final int n = 10;
    private static final int o = 5;
    private static final int p = 5;
    private static final int q = 5;
    private static final int r = 5;
    private static final int s = 0;
    private static final int t = 1;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;

    public CustomCardView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public CustomCardView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CustomCardView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.b(p1, p2);
        return;
    }

    public static int a(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    private void b(android.content.Context p5, android.util.AttributeSet p6)
    {
        int v6_1 = p5.obtainStyledAttributes(p6, com.yunke.helper.ui.R$styleable.CustomCardView);
        this.a = v6_1.getDimensionPixelSize(1, 0);
        this.b = v6_1.getColor(8, this.getResources().getColor(2131099870));
        this.c = v6_1.getColor(0, this.getResources().getColor(2131099869));
        this.g = v6_1.getDimensionPixelSize(7, com.yunke.helper.widget.CustomCardView.a(p5, 1084227584));
        this.h = v6_1.getDimensionPixelSize(3, com.yunke.helper.widget.CustomCardView.a(p5, 1084227584));
        this.i = v6_1.getDimensionPixelSize(6, com.yunke.helper.widget.CustomCardView.a(p5, 1084227584));
        this.j = v6_1.getDimensionPixelSize(2, com.yunke.helper.widget.CustomCardView.a(p5, 1084227584));
        this.f = v6_1.getDimensionPixelSize(4, com.yunke.helper.widget.CustomCardView.a(p5, 1065353216));
        this.e = v6_1.getDimensionPixelSize(5, com.yunke.helper.widget.CustomCardView.a(p5, 0));
        this.d = v6_1.getInteger(9, 10);
        v6_1.recycle();
        this.setPadding(this.h, this.g, this.i, this.j);
        this.setLayerType(1, 0);
        return;
    }

    public com.yunke.helper.widget.CustomCardView c(int p1)
    {
        this.c = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView d(int p1)
    {
        this.a = p1;
        return this;
    }

    protected void dispatchDraw(android.graphics.Canvas p10)
    {
        android.graphics.Paint v0_1 = new android.graphics.Paint();
        v0_1.setColor(this.c);
        v0_1.setStyle(android.graphics.Paint$Style.FILL);
        v0_1.setAntiAlias(1);
        float v1_6 = ((float) this.h);
        float v2_1 = ((float) this.g);
        float v3_2 = ((float) (this.getWidth() - this.i));
        float v4_3 = ((float) (this.getHeight() - this.j));
        v0_1.setShadowLayer(((float) this.d), ((float) this.f), ((float) this.e), this.b);
        float v1_1 = this.a;
        p10.drawRoundRect(new android.graphics.RectF(v1_6, v2_1, v3_2, v4_3), ((float) v1_1), ((float) v1_1), v0_1);
        p10.save();
        super.dispatchDraw(p10);
        return;
    }

    public com.yunke.helper.widget.CustomCardView e(int p1)
    {
        this.j = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView f(int p1)
    {
        this.b = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView g(int p1)
    {
        this.h = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView h(int p1)
    {
        this.f = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView i(int p1)
    {
        this.e = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView j(int p1)
    {
        this.d = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView k(int p1)
    {
        this.i = p1;
        return this;
    }

    public com.yunke.helper.widget.CustomCardView l(int p1)
    {
        this.g = p1;
        return this;
    }

    protected void onDraw(android.graphics.Canvas p1)
    {
        super.onDraw(p1);
        return;
    }

    protected void onMeasure(int p1, int p2)
    {
        super.onMeasure(p1, p2);
        return;
    }
}
