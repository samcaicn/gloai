package com.yunke.view;
public class GridItemDividerDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private android.graphics.drawable.Drawable a;

    public GridItemDividerDecoration(android.content.Context p2)
    {
        this.a = androidx.core.content.ContextCompat.getDrawable(p2, com.yunke.enterprise.R$drawable.line_grey_1dp_di);
        return;
    }

    private void a(android.graphics.Canvas p5, androidx.recyclerview.widget.RecyclerView p6, int p7)
    {
        android.graphics.drawable.Drawable v6_1 = p6.getChildAt(p7);
        android.graphics.drawable.Drawable v7_6 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v6_1.getLayoutParams());
        int v0_1 = (v6_1.getBottom() + v7_6.bottomMargin);
        this.a.setBounds((v6_1.getLeft() - v7_6.leftMargin), v0_1, ((v6_1.getRight() + v7_6.rightMargin) + this.a.getIntrinsicWidth()), (this.a.getIntrinsicHeight() + v0_1));
        this.a.draw(p5);
        return;
    }

    private void b(android.graphics.Canvas p4, androidx.recyclerview.widget.RecyclerView p5, int p6)
    {
        android.graphics.drawable.Drawable v5_1 = p5.getChildAt(p6);
        int v6_6 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v5_1.getLayoutParams());
        int v0_1 = (v5_1.getTop() - v6_6.topMargin);
        int v1_2 = ((v5_1.getBottom() + v6_6.bottomMargin) + this.a.getIntrinsicHeight());
        android.graphics.drawable.Drawable v5_3 = (v5_1.getRight() + v6_6.rightMargin);
        this.a.setBounds(v5_3, v0_1, (this.a.getIntrinsicWidth() + v5_3), v1_2);
        this.a.draw(p4);
        return;
    }

    public void getItemOffsets(android.graphics.Rect p7, android.view.View p8, androidx.recyclerview.widget.RecyclerView p9, androidx.recyclerview.widget.RecyclerView$State p10)
    {
        int v10_3 = ((androidx.recyclerview.widget.GridLayoutManager) p9.getLayoutManager()).getSpanCount();
        int v0_2 = ((androidx.recyclerview.widget.GridLayoutManager) p9.getLayoutManager()).getOrientation();
        int v8_1 = p9.getChildLayoutPosition(p8);
        int v1_1 = p9.getAdapter().getItemViewType(v8_1);
        if (v1_1 != 2) {
            if (v1_1 == 3) {
                if ((v0_2 != 1) || (((v8_1 + 1) % v10_3) != 0)) {
                    p7.set(0, com.yunke.common.utils.e0.a(p9.getContext(), 18), 0, 0);
                } else {
                    p7.set(0, com.yunke.common.utils.e0.a(p9.getContext(), 18), 0, com.yunke.common.utils.e0.a(p9.getContext(), 10));
                    return;
                }
            }
            return;
        } else {
            if ((v0_2 != 1) || (((v8_1 + 1) % v10_3) != 0)) {
                p7.set(0, com.yunke.common.utils.e0.a(p9.getContext(), 18), com.yunke.common.utils.e0.a(p9.getContext(), 11), 0);
                return;
            } else {
                p7.set(0, com.yunke.common.utils.e0.a(p9.getContext(), 18), com.yunke.common.utils.e0.a(p9.getContext(), 11), 0);
                return;
            }
        }
    }

    public void onDraw(android.graphics.Canvas p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        p3 = p4.getChildCount();
        ((androidx.recyclerview.widget.GridLayoutManager) p4.getLayoutManager()).getSpanCount();
        int v4_1 = ((androidx.recyclerview.widget.GridLayoutManager) p4.getLayoutManager()).getOrientation();
        int v0 = 0;
        while (v0 < p3) {
            // Both branches of the condition point to the same code.
            // if (v4_1 != 1) {
                // Both branches of the condition point to the same code.
                // if (v4_1 != 0) {
                    v0++;
                // }
            // }
        }
        return;
    }
}
