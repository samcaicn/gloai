package com.yunke.view;
public final class OnlyScrollableScrollView extends android.widget.ScrollView {
    private boolean a;

    public OnlyScrollableScrollView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public OnlyScrollableScrollView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public OnlyScrollableScrollView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        return;
    }

    public synthetic OnlyScrollableScrollView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final boolean getEnableOnlyScroll()
    {
        return this.a;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ev");
        if (!this.a) {
            return super.onInterceptTouchEvent(p2);
        } else {
            return 1;
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ev");
        return super.onTouchEvent(p2);
    }

    public final void setEnableOnlyScroll(boolean p1)
    {
        this.a = p1;
        return;
    }
}
