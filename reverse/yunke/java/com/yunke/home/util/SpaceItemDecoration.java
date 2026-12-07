package com.yunke.home.util;
public class SpaceItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    public int a;
    public int b;
    public boolean c;

    public SpaceItemDecoration(int p2, int p3)
    {
        this(p2, p3, 1);
        return;
    }

    public SpaceItemDecoration(int p1, int p2, boolean p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        androidx.recyclerview.widget.LinearLayoutManager v5_1 = ((androidx.recyclerview.widget.LinearLayoutManager) p4.getLayoutManager());
        if (v5_1 != null) {
            int v3_4 = p4.getChildAdapterPosition(p3);
            if (v5_1.getOrientation() != 1) {
                if (v3_4 == (v5_1.getItemCount() - 1)) {
                    p2.right = this.a;
                }
                int v3_2 = this.b;
                p2.top = v3_2;
                p2.left = this.a;
                p2.bottom = v3_2;
                return;
            } else {
                if (v3_4 == (v5_1.getItemCount() - 1)) {
                    p2.bottom = this.b;
                }
                if ((this.c) || (v3_4 != 0)) {
                    p2.top = this.b;
                }
                int v1_2 = this.a;
                p2.left = v1_2;
                p2.right = v1_2;
                return;
            }
        } else {
            return;
        }
    }

    public void onDraw(android.graphics.Canvas p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3)
    {
        super.onDraw(p1, p2, p3);
        return;
    }
}
