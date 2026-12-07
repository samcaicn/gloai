package com.yunke.view.switchButton;
public final class SwitchIOSButton extends com.yunke.view.switchButton.SwitchButton {
    private boolean P;
    private boolean Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int W;
    private int a1;
    private int b1;
    private android.graphics.Path c1;
    private android.graphics.Path d1;
    private android.graphics.Paint e1;
    private android.graphics.Paint f1;

    public SwitchIOSButton(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public SwitchIOSButton(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public SwitchIOSButton(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.R = -1;
        super.T = 2;
        super.V = -3355444;
        super.b1 = (super.U - super.W);
        super.c1 = new android.graphics.Path();
        super.d1 = new android.graphics.Path();
        super.e1 = new android.graphics.Paint();
        super.f1 = new android.graphics.Paint();
        super.x(p2);
        super.y();
        return;
    }

    private final void A(android.graphics.Canvas p6)
    {
        this.d1.reset();
        this.d1.addCircle(((float) ((this.getWidth() - this.b1) - this.W)), (((float) this.getHeight()) * 1056964608), ((float) this.W), android.graphics.Path$Direction.CW);
        p6.save();
        p6.drawPath(this.d1, this.f1);
        p6.restore();
        return;
    }

    private final void x(android.util.AttributeSet p7)
    {
        android.content.res.TypedArray v7_1 = this.getContext().obtainStyledAttributes(p7, com.yunke.enterprise.R$styleable.SwitchButton);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "context.obtainStyledAttr…R.styleable.SwitchButton)");
        this.R = v7_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_iosLeftLineColor, -1);
        this.S = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosLeftLineHeight, ((int) (((float) this.getTrackHeight()) * 1053609165)));
        this.T = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosLeftLineWidth, 2);
        this.U = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosLeftLineMarginLeft, ((int) (((float) this.getTrackWidth()) * 1045220557)));
        boolean v0_8 = com.yunke.enterprise.R$styleable.SwitchButton_iosLeftLineShow;
        this.Q = v7_1.getBoolean(v0_8, 0);
        this.V = v7_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_iosRightCircleColor, -12303292);
        this.W = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosRightCircleRadius, ((int) (((float) this.getThumbRadius()) * 1045220557)));
        this.a1 = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosRightCircleWidth, 2);
        this.b1 = v7_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_iosRightCircleMarginRight, this.U);
        this.P = v7_1.getBoolean(v0_8, 0);
        v7_1.recycle();
        return;
    }

    private final void y()
    {
        this.e1.setStyle(android.graphics.Paint$Style.FILL);
        float v1_4 = android.graphics.Paint$Join.ROUND;
        this.e1.setStrokeJoin(v1_4);
        android.graphics.Paint$Cap v2 = android.graphics.Paint$Cap.ROUND;
        this.e1.setStrokeCap(v2);
        this.e1.setColor(this.R);
        this.e1.setAntiAlias(1);
        this.e1.setDither(1);
        this.f1.setStyle(android.graphics.Paint$Style.STROKE);
        this.f1.setStrokeJoin(v1_4);
        this.f1.setStrokeCap(v2);
        this.f1.setColor(this.V);
        this.f1.setStrokeWidth(((float) this.a1));
        this.f1.setAntiAlias(1);
        this.f1.setDither(1);
        return;
    }

    private final void z(android.graphics.Canvas p5)
    {
        this.c1.reset();
        android.graphics.Path v0_3 = new android.graphics.RectF();
        android.graphics.Paint v1_8 = ((float) this.U);
        v0_3.left = v1_8;
        v0_3.right = (v1_8 + ((float) this.T));
        android.graphics.Path$Direction v2_0 = this.S;
        android.graphics.Paint v1_3 = (((float) (this.getHeight() - v2_0)) * 1056964608);
        v0_3.top = v1_3;
        v0_3.bottom = (v1_3 + ((float) v2_0));
        this.c1.addRect(v0_3, android.graphics.Path$Direction.CW);
        p5.save();
        p5.drawPath(this.c1, this.e1);
        p5.restore();
        return;
    }

    public final int getIosLeftLineColor()
    {
        return this.R;
    }

    public final int getIosLeftLineHeight()
    {
        return this.S;
    }

    public final int getIosLeftLineMarginLeft()
    {
        return this.U;
    }

    public final int getIosLeftLineWidth()
    {
        return this.T;
    }

    public final int getIosRightCircleColor()
    {
        return this.V;
    }

    public final int getIosRightCircleMarginRight()
    {
        return this.b1;
    }

    public final int getIosRightCircleRadius()
    {
        return this.W;
    }

    public final int getIosRightCircleWidth()
    {
        return this.a1;
    }

    public final void setIosLeftLineColor(int p1)
    {
        this.R = p1;
        return;
    }

    public final void setIosLeftLineHeight(int p1)
    {
        this.S = p1;
        return;
    }

    public final void setIosLeftLineMarginLeft(int p1)
    {
        this.U = p1;
        return;
    }

    public final void setIosLeftLineWidth(int p1)
    {
        this.T = p1;
        return;
    }

    public final void setIosRightCircleColor(int p1)
    {
        this.V = p1;
        return;
    }

    public final void setIosRightCircleMarginRight(int p1)
    {
        this.b1 = p1;
        return;
    }

    public final void setIosRightCircleRadius(int p1)
    {
        this.W = p1;
        return;
    }

    public final void setIosRightCircleWidth(int p1)
    {
        this.a1 = p1;
        return;
    }

    public final void setShowLeftLine(boolean p1)
    {
        this.Q = p1;
        this.postInvalidate();
        return;
    }

    public final void setShowRightCircle(boolean p1)
    {
        this.P = p1;
        this.postInvalidate();
        return;
    }

    protected void t(android.graphics.Canvas p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "canvas");
        super.t(p2);
        if (this.Q) {
            this.z(p2);
        }
        if (this.P) {
            this.A(p2);
        }
        return;
    }
}
