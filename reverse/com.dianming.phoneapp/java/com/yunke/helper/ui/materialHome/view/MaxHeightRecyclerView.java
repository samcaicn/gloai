package com.yunke.helper.ui.materialHome.view;
public final class MaxHeightRecyclerView extends androidx.recyclerview.widget.RecyclerView {
    public static final int b = 8;
    private int a;

    static MaxHeightRecyclerView()
    {
        return;
    }

    public MaxHeightRecyclerView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public MaxHeightRecyclerView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public MaxHeightRecyclerView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        if (p3 != 0) {
            android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.helper.ui.R$styleable.MaxHeightRecyclerView);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "context.obtainStyledAttr…le.MaxHeightRecyclerView)");
            super.a = v2_1.getDimensionPixelSize(0, 0);
            v2_1.recycle();
        }
        return;
    }

    public synthetic MaxHeightRecyclerView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    protected void onMeasure(int p2, int p3)
    {
        int v0 = this.a;
        if (v0 <= 0) {
            super.onMeasure(p2, p3);
            return;
        } else {
            super.onMeasure(p2, android.view.View$MeasureSpec.makeMeasureSpec(v0, -2147483648));
            return;
        }
    }
}
