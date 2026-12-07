package com.yunke.helper.utils;
public class SpaceItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private int a;
    private int b;

    public SpaceItemDecoration(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, androidx.recyclerview.widget.RecyclerView$State p6)
    {
        androidx.recyclerview.widget.LinearLayoutManager v6_1 = ((androidx.recyclerview.widget.LinearLayoutManager) p5.getLayoutManager());
        if (v6_1.getOrientation() != 1) {
            if (p5.getChildAdapterPosition(p4) == (v6_1.getItemCount() - 1)) {
                p3.right = this.a;
            }
            int v4_2 = this.b;
            p3.top = v4_2;
            p3.left = this.a;
            p3.bottom = v4_2;
            return;
        } else {
            if (p5.getChildAdapterPosition(p4) == (v6_1.getItemCount() - 1)) {
                p3.bottom = this.b;
            }
            p3.top = this.b;
            int v4_6 = this.a;
            p3.left = v4_6;
            p3.right = v4_6;
            return;
        }
    }

    public void onDraw(android.graphics.Canvas p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3)
    {
        super.onDraw(p1, p2, p3);
        return;
    }
}
