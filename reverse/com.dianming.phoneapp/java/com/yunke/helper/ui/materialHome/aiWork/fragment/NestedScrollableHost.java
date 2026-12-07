package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class NestedScrollableHost extends android.widget.FrameLayout {
    public static final int c = 8;
    private float a;
    private float b;

    static NestedScrollableHost()
    {
        return;
    }

    public NestedScrollableHost(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        this(p3, 0, 2, 0);
        return;
    }

    public NestedScrollableHost(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        return;
    }

    public synthetic NestedScrollableHost(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "ev");
        if (this.getChildCount() > 0) {
            android.view.ViewParent v1_4 = this.getChildAt(0);
            float v2_3 = p7.getAction();
            if (v2_3 == 0) {
                this.a = p7.getX();
                this.b = p7.getY();
                this.getParent().requestDisallowInterceptTouchEvent(1);
            } else {
                if (v2_3 == 2) {
                    float v2_1 = (p7.getX() - this.a);
                    float v4_3 = (p7.getY() - this.b);
                    if ((androidx.core.view.ViewCompat.canScrollHorizontally(v1_4, (- ((int) v2_1)))) || (Math.abs(v2_1) <= Math.abs(v4_3))) {
                        this.getParent().requestDisallowInterceptTouchEvent(1);
                    } else {
                        this.getParent().requestDisallowInterceptTouchEvent(0);
                    }
                }
            }
        }
        return super.onInterceptTouchEvent(p7);
    }
}
