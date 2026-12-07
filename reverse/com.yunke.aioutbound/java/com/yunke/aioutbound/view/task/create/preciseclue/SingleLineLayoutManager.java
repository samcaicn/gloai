package com.yunke.aioutbound.view.task.create.preciseclue;
public final class SingleLineLayoutManager extends androidx.recyclerview.widget.RecyclerView$LayoutManager {

    public SingleLineLayoutManager()
    {
        return;
    }

    public final boolean canScrollHorizontally()
    {
        return 0;
    }

    public final boolean canScrollVertically()
    {
        return 0;
    }

    public final androidx.recyclerview.widget.RecyclerView$LayoutParams generateDefaultLayoutParams()
    {
        this = new androidx.recyclerview.widget.RecyclerView$LayoutParams;
        this(-2, -2);
        return this;
    }

    public final boolean isAutoMeasureEnabled()
    {
        return 1;
    }

    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p11, androidx.recyclerview.widget.RecyclerView$State p12)
    {
        p11.getClass();
        p12.getClass();
        this.detachAndScrapAttachedViews(p11);
        if ((this.getItemCount() != 0) && (!p12.isPreLayout())) {
            int v12_3 = ((this.getWidth() - this.getPaddingLeft()) - this.getPaddingRight());
            if (v12_3 > 0) {
                int v0_2 = this.getPaddingLeft();
                int v1_1 = (this.getPaddingLeft() + v12_3);
                int v2 = this.getItemCount();
                int v6 = v0_2;
                int v0_3 = 0;
                while (v0_3 < v2) {
                    android.view.View v5 = p11.getViewForPosition(v0_3);
                    v5.getClass();
                    this.addView(v5);
                    this.measureChildWithMargins(v5, 0, 0);
                    com.yunke.aioutbound.view.task.create.preciseclue.SingleLineLayoutManager v4_0 = this.getDecoratedMeasuredWidth(v5);
                    int v7_0 = this.getDecoratedMeasuredHeight(v5);
                    int v8_0 = (v6 + v4_0);
                    if (v8_0 > v1_1) {
                        int v1_2 = (v1_1 - v6);
                        if (v1_2 <= 0) {
                            this.removeAndRecycleView(v5, p11);
                            break;
                        } else {
                            this.measureChildWithMargins(v5, (v12_3 - v1_2), 0);
                            this.layoutDecoratedWithMargins(v5, v6, this.getPaddingTop(), (v6 + this.getDecoratedMeasuredWidth(v5)), (this.getPaddingTop() + this.getDecoratedMeasuredHeight(v5)));
                            return;
                        }
                    } else {
                        this.layoutDecoratedWithMargins(v5, v6, this.getPaddingTop(), v8_0, (this.getPaddingTop() + v7_0));
                        v0_3++;
                        v6 = v8_0;
                    }
                }
            }
        }
        return;
    }
}
