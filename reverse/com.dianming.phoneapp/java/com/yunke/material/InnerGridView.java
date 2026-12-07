package com.yunke.material;
public class InnerGridView extends android.widget.GridView {

    public InnerGridView(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public InnerGridView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    public InnerGridView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        return;
    }

    protected void onMeasure(int p2, int p3)
    {
        super.onMeasure(p2, android.view.View$MeasureSpec.makeMeasureSpec(536870911, -2147483648));
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p1)
    {
        return 0;
    }
}
