package com.yunke.helper.widget;
public class RoundCornerImageView extends androidx.appcompat.widget.AppCompatImageView {
    private float a;
    private float b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public RoundCornerImageView(android.content.Context p2)
    {
        this(p2, 0);
        this.init(p2, 0);
        return;
    }

    public RoundCornerImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        this.init(p2, p3);
        return;
    }

    public RoundCornerImageView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.c = 0;
        super.init(p1, p2);
        return;
    }

    private void init(android.content.Context p3, android.util.AttributeSet p4)
    {
        android.content.res.TypedArray v3_1 = p3.obtainStyledAttributes(p4, com.yunke.helper.ui.R$styleable.RoundCornerImageView);
        this.d = v3_1.getDimensionPixelOffset(2, this.c);
        this.e = v3_1.getDimensionPixelOffset(1, this.c);
        this.f = v3_1.getDimensionPixelOffset(4, this.c);
        this.g = v3_1.getDimensionPixelOffset(3, this.c);
        int v4_7 = v3_1.getDimensionPixelOffset(0, this.c);
        this.h = v4_7;
        int v0_4 = this.c;
        if (v0_4 == this.e) {
            this.e = this.d;
        }
        if (v0_4 == this.f) {
            this.f = this.d;
        }
        if (v0_4 == this.g) {
            this.g = this.d;
        }
        if (v0_4 == v4_7) {
            this.h = this.d;
        }
        v3_1.recycle();
        return;
    }

    protected void onDraw(android.graphics.Canvas p6)
    {
        android.graphics.Path v0_8 = (Math.max(this.e, this.h) + Math.max(this.f, this.g));
        float v1_1 = Math.max(this.e, this.f);
        int v2_2 = Math.max(this.h, this.g);
        if ((this.a >= ((float) v0_8)) && (this.b > ((float) (v1_1 + v2_2)))) {
            android.graphics.Path v0_6 = new android.graphics.Path();
            v0_6.moveTo(((float) this.e), 0);
            v0_6.lineTo((this.a - ((float) this.f)), 0);
            v0_6.quadTo(this.a, 0, this.a, ((float) this.f));
            v0_6.lineTo(this.a, (this.b - ((float) this.g)));
            float v1_11 = this.a;
            v0_6.quadTo(v1_11, this.b, (v1_11 - ((float) this.g)), this.b);
            v0_6.lineTo(((float) this.h), this.b);
            float v1_14 = this.b;
            v0_6.quadTo(0, v1_14, 0, (v1_14 - ((float) this.h)));
            v0_6.lineTo(0, ((float) this.e));
            v0_6.quadTo(0, 0, ((float) this.e), 0);
            p6.clipPath(v0_6);
        }
        super.onDraw(p6);
        return;
    }

    protected void onLayout(boolean p1, int p2, int p3, int p4, int p5)
    {
        this = super.onLayout(p1, p2, p3, p4, p5);
        this.a = ((float) this.getWidth());
        this.b = ((float) this.getHeight());
        return;
    }
}
