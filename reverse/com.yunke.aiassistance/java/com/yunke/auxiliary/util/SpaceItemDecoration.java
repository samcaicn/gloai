package com.yunke.auxiliary.util;
public class SpaceItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private int bottom;
    private int left;
    private int right;
    private int space;
    private int top;

    public SpaceItemDecoration(int p1)
    {
        this.space = p1;
        return;
    }

    public SpaceItemDecoration(int p1, int p2, int p3, int p4)
    {
        this.top = p1;
        this.left = p2;
        this.bottom = p3;
        this.right = p4;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        int v2_0 = this.space;
        if (v2_0 == 0) {
            p1.top = this.top;
            p1.left = this.left;
            p1.bottom = this.bottom;
            p1.right = this.right;
            return;
        } else {
            p1.top = v2_0;
            p1.left = this.space;
            p1.bottom = this.space;
            p1.right = this.space;
            return;
        }
    }
}
