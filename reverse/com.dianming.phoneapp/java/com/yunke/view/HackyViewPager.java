package com.yunke.view;
public class HackyViewPager extends androidx.viewpager.widget.ViewPager {

    public HackyViewPager(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public HackyViewPager(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p2)
    {
        try {
            return super.onInterceptTouchEvent(p2);
        } catch (ArrayIndexOutOfBoundsException) {
            return 0;
        }
    }
}
