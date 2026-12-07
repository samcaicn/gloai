package com.yunke.helper.ui.poster;
public class PosterSquareActivity$GridSpaceItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    public static final int d;
    private final int a;
    private final int b;
    private final int c;

    static PosterSquareActivity$GridSpaceItemDecoration()
    {
        return;
    }

    public PosterSquareActivity$GridSpaceItemDecoration(int p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "outRect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "state");
        int v3_2 = ((p4.getChildAdapterPosition(p3) + 1) % this.a);
        int v4_2 = ((androidx.recyclerview.widget.GridLayoutManager) p4.getLayoutManager());
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
        v4_2.getSpanCount();
        p2.bottom = this.b;
        if (v3_2 != 0) {
            p2.right = this.c;
        }
        return;
    }
}
