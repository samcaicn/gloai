package com.yunke.home.view;
public class NonScrollableEditText extends androidx.appcompat.widget.AppCompatEditText {

    public NonScrollableEditText(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public NonScrollableEditText(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    public NonScrollableEditText(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p3)
    {
        if ((this.canScrollVertically(1)) || (this.canScrollVertically(-1))) {
            this.getParent().requestDisallowInterceptTouchEvent(1);
        }
        return super.onTouchEvent(p3);
    }
}
