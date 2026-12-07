package com.yunke.helper.widget;
public class GradientTextView extends androidx.appcompat.widget.AppCompatTextView {
    private int a;
    private int b;
    private android.graphics.Shader$TileMode c;
    private boolean d;

    public GradientTextView(android.content.Context p1)
    {
        super(p1);
        super.a = android.graphics.Color.parseColor("#0DE7CC");
        super.b = android.graphics.Color.parseColor("#0491FD");
        super.c = android.graphics.Shader$TileMode.CLAMP;
        super.d = 0;
        return;
    }

    public GradientTextView(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.a = android.graphics.Color.parseColor("#0DE7CC");
        super.b = android.graphics.Color.parseColor("#0491FD");
        super.c = android.graphics.Shader$TileMode.CLAMP;
        super.d = 0;
        super.a(p2, p3);
        return;
    }

    public GradientTextView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = android.graphics.Color.parseColor("#0DE7CC");
        super.b = android.graphics.Color.parseColor("#0491FD");
        super.c = android.graphics.Shader$TileMode.CLAMP;
        super.d = 0;
        super.a(p1, p2);
        return;
    }

    private void a(android.content.Context p3, android.util.AttributeSet p4)
    {
        if (p4 != 0) {
            android.content.res.TypedArray v3_1 = p3.obtainStyledAttributes(p4, com.yunke.helper.ui.R$styleable.GradientTextView);
            this.a = v3_1.getColor(2, this.a);
            int v0_1 = 0;
            this.b = v3_1.getColor(0, this.b);
            if (v3_1.getInt(1, 1) == 0) {
                v0_1 = 1;
            }
            this.d = v0_1;
            v3_1.recycle();
            return;
        } else {
            return;
        }
    }

    protected void onLayout(boolean p9, int p10, int p11, int p12, int p13)
    {
        this = super.onLayout(p9, p10, p11, p12, p13);
        if (p9 != 0) {
            if (!this.d) {
                this.getPaint().setShader(new android.graphics.LinearGradient(0, 0, 0, ((float) this.getHeight()), this.a, this.b, this.c));
            } else {
                this.getPaint().setShader(new android.graphics.LinearGradient(0, 0, ((float) (p12 - p10)), 0, this.a, this.b, this.c));
                return;
            }
        }
        return;
    }
}
