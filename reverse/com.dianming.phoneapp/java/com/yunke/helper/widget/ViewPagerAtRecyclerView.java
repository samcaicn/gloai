package com.yunke.helper.widget;
public class ViewPagerAtRecyclerView extends androidx.viewpager.widget.ViewPager {
    float a;
    float b;

    public ViewPagerAtRecyclerView(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public ViewPagerAtRecyclerView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    public boolean onInterceptHoverEvent(android.view.MotionEvent p4)
    {
        float v0_0 = p4.getAction();
        if (v0_0 == 0) {
            this.a = p4.getX();
            this.b = p4.getY();
            return super.onInterceptHoverEvent(p4);
        } else {
            if (v0_0 == 1) {
                return super.onInterceptHoverEvent(p4);
            } else {
                if (v0_0 == 2) {
                    if (Math.abs((this.a - p4.getX())) <= Math.abs((this.b - p4.getY()))) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return super.onInterceptHoverEvent(p4);
                }
            }
        }
    }
}
