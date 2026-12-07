package com.yunke.helper.citypicker.adapter.decoration;
public class GridItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private int a;
    private int b;

    public GridItemDecoration(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, androidx.recyclerview.widget.RecyclerView$State p6)
    {
        int v4_1 = p5.getChildAdapterPosition(p4);
        int v5_1 = this.a;
        int v6_2 = (v4_1 % v5_1);
        int v0 = this.b;
        p3.left = ((v6_2 * v0) / v5_1);
        p3.right = (v0 - (((v6_2 + 1) * v0) / v5_1));
        if (v4_1 >= v5_1) {
            p3.top = v0;
        }
        return;
    }
}
