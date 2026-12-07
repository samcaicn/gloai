package com.yunke.view.ImageOverlapView;
public class CircleImageView extends com.yunke.view.ImageOverlapView.AbsRoundImageView {

    public CircleImageView(android.content.Context p3)
    {
        this(p3, 0, 0);
        return;
    }

    public CircleImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CircleImageView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.c(p2);
        return;
    }

    protected void d()
    {
        this.c.reset();
        android.graphics.Path$Direction v0_3 = (this.d * 1056964608);
        float v2_4 = this.getWidth();
        int v3 = this.getHeight();
        this.c.addCircle((((float) v2_4) * 1056964608), (((float) v3) * 1056964608), ((((float) Math.min(v2_4, v3)) * 1056964608) - v0_3), android.graphics.Path$Direction.CW);
        return;
    }

    protected void e()
    {
        this.b.reset();
        float v0_4 = this.getWidth();
        android.graphics.Path v1_1 = this.getHeight();
        this.b.addCircle((((float) v0_4) * 1056964608), (((float) v1_1) * 1056964608), (((float) Math.min(v0_4, v1_1)) * 1056964608), android.graphics.Path$Direction.CW);
        return;
    }

    protected void onMeasure(int p1, int p2)
    {
        super.onMeasure(p1, p2);
        this.setMeasuredDimension(Math.max(this.getMeasuredWidth(), this.getMeasuredHeight()), Math.max(this.getMeasuredWidth(), this.getMeasuredHeight()));
        return;
    }
}
