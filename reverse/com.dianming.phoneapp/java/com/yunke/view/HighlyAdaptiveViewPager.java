package com.yunke.view;
public class HighlyAdaptiveViewPager extends androidx.viewpager.widget.ViewPager {
    private int a;
    private int b;
    private java.util.HashMap c;
    private boolean d;

    public HighlyAdaptiveViewPager(android.content.Context p1)
    {
        super(p1);
        super.b = 0;
        super.c = new java.util.LinkedHashMap();
        super.d = 1;
        return;
    }

    public HighlyAdaptiveViewPager(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.b = 0;
        super.c = new java.util.LinkedHashMap();
        super.d = 1;
        return;
    }

    public boolean a()
    {
        return this.d;
    }

    public void b(int p3)
    {
        this.a = p3;
        if (this.c.size() > p3) {
            android.widget.LinearLayout$LayoutParams v3_2 = ((android.widget.LinearLayout$LayoutParams) this.getLayoutParams());
            if (v3_2 != null) {
                v3_2.height = this.b;
            } else {
                v3_2 = new android.widget.LinearLayout$LayoutParams(-2, this.b);
            }
            this.setLayoutParams(v3_2);
        }
        return;
    }

    public void c(android.view.View p2, int p3)
    {
        this.c.put(Integer.valueOf(p3), p2);
        return;
    }

    protected void onMeasure(int p5, int p6)
    {
        int v0 = 0;
        int v1 = 0;
        while (v0 < this.getChildCount()) {
            int v2_0 = this.getChildAt(v0);
            v2_0.measure(p5, android.view.View$MeasureSpec.makeMeasureSpec(0, 0));
            int v2_1 = v2_0.getMeasuredHeight();
            if (v2_1 > v1) {
                v1 = v2_1;
            }
            v0++;
        }
        super.onMeasure(p5, android.view.View$MeasureSpec.makeMeasureSpec(v1, 1073741824));
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p2)
    {
        if (this.d) {
            return super.onTouchEvent(p2);
        } else {
            return 1;
        }
    }

    public void setScrollble(boolean p1)
    {
        this.d = p1;
        return;
    }
}
