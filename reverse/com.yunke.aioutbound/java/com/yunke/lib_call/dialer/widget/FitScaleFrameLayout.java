package com.yunke.lib_call.dialer.widget;
public final class FitScaleFrameLayout extends android.widget.FrameLayout {

    public FitScaleFrameLayout(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public FitScaleFrameLayout(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public FitScaleFrameLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.setClipChildren(0);
        super.setClipToPadding(0);
        return;
    }

    public synthetic FitScaleFrameLayout(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void onLayout(boolean p3, int p4, int p5, int p6, int p7)
    {
        if (this.getChildCount() == 1) {
            android.view.View v2_1 = this.getChildAt(0);
            int v6_3 = (p6 - p4);
            int v7_3 = (p7 - p5);
            int v3_1 = v2_1.getMeasuredWidth();
            int v4_1 = v2_1.getMeasuredHeight();
            int v6_2 = ((v6_3 - v3_1) / 2);
            int v7_2 = ((v7_3 - v4_1) / 2);
            v2_1.layout(v6_2, v7_2, (v3_1 + v6_2), (v4_1 + v7_2));
            return;
        } else {
            super.onLayout(p3, p4, p5, p6, p7);
            return;
        }
    }

    public final void onMeasure(int p8, int p9)
    {
        int v0 = android.view.View$MeasureSpec.getSize(p8);
        int v1 = android.view.View$MeasureSpec.getSize(p9);
        if (this.getChildCount() != 0) {
            android.view.View v3 = this.getChildAt(0);
            v3.measure(android.view.View$MeasureSpec.makeMeasureSpec(v0, 1073741824), android.view.View$MeasureSpec.makeMeasureSpec(0, 0));
            float v2_3 = ((float) Math.max(v3.getMeasuredWidth(), 1));
            float v4_4 = ((float) Math.max(v3.getMeasuredHeight(), 1));
            int v5_4 = Math.min(1065353216, Math.min((((float) v0) / v2_3), (((float) v1) / v4_4)));
            v3.setScaleX(v5_4);
            v3.setScaleY(v5_4);
            v3.setPivotX((v2_3 / 1073741824));
            v3.setPivotY((v4_4 / 1073741824));
            this.setMeasuredDimension(android.view.View.resolveSize(v0, p8), android.view.View.resolveSize(v1, p9));
            return;
        } else {
            this.setMeasuredDimension(android.view.View.resolveSize(v0, p8), android.view.View.resolveSize(v1, p9));
            return;
        }
    }
}
