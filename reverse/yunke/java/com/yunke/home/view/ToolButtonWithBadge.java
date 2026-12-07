package com.yunke.home.view;
public final class ToolButtonWithBadge extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.home.databinding.ViewToolButtonWithBadgeBinding a;
    public final android.widget.TextView b;
    public final android.view.View c;

    public ToolButtonWithBadge(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public ToolButtonWithBadge(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public ToolButtonWithBadge(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        super(p5, p6, p7);
        int v0_5 = com.yunke.home.databinding.ViewToolButtonWithBadgeBinding.inflate(android.view.LayoutInflater.from(p5), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "inflate(...)");
        super.a = v0_5;
        android.widget.TextView v2_0 = v0_5.tvButton;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "tvButton");
        super.b = v2_0;
        int v0_1 = v0_5.tvBadge;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvBadge");
        super.c = v0_1;
        if (!p6) {
            return;
        } else {
            android.content.res.TypedArray v4_2 = new int[7];
            v4_2 = {16843087, 16843117, 16842901, 16842904, 16842927, 16842964, 16843121};
            android.content.res.TypedArray v4_3 = p5.obtainStyledAttributes(p6, v4_2, p7, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "obtainStyledAttributes(...)");
            if (v4_3.hasValue(0)) {
                boolean v6_3 = v4_3.getText(0);
                if (v6_3) {
                    v2_0.setText(v6_3);
                }
            }
            if (v4_3.hasValue(1)) {
                boolean v6_5 = v4_3.getDrawable(1);
                if (v6_5) {
                    v2_0.setCompoundDrawablesWithIntrinsicBounds(0, v6_5, 0, 0);
                }
            }
            if (v4_3.hasValue(2)) {
                boolean v6_7 = v4_3.getDimensionPixelSize(2, -1);
                if (v6_7) {
                    v2_0.setTextSize((((float) v6_7) / p5.getResources().getDisplayMetrics().scaledDensity));
                }
            }
            if (v4_3.hasValue(3)) {
                int v5_5 = v4_3.getColorStateList(3);
                if (v5_5 != 0) {
                    v2_0.setTextColor(v5_5);
                }
            }
            if (v4_3.hasValue(4)) {
                int v5_7 = v4_3.getInt(4, -1);
                if (v5_7 != -1) {
                    v2_0.setGravity(v5_7);
                }
            }
            if (v4_3.hasValue(5)) {
                int v5_9 = v4_3.getDrawable(5);
                if (v5_9 != 0) {
                    v2_0.setBackground(v5_9);
                }
            }
            if (v4_3.hasValue(6)) {
                int v5_11 = v4_3.getDimensionPixelSize(6, -1);
                if (v5_11 > 0) {
                    v2_0.setCompoundDrawablePadding(v5_11);
                }
            }
            v4_3.recycle();
            return;
        }
    }

    public synthetic ToolButtonWithBadge(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void a(boolean p1)
    {
        int v1_1;
        if (p1 == 0) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        this.c.setVisibility(v1_1);
        return;
    }

    public final CharSequence getText()
    {
        CharSequence v1_2 = this.b.getText();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getText(...)");
        return v1_2;
    }

    public final android.widget.TextView getTextView()
    {
        return this.b;
    }

    public void setOnClickListener(android.view.View$OnClickListener p2)
    {
        this.b.setOnClickListener(p2);
        super.setOnClickListener(p2);
        return;
    }

    public final void setText(CharSequence p1)
    {
        this.b.setText(p1);
        return;
    }
}
