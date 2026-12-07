package com.yunke.view.stickyhead.utils;
public class b {

    public b()
    {
        return;
    }

    public static void a(androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$Adapter p3, int p4)
    {
        androidx.recyclerview.widget.GridLayoutManager v2_1 = p2.getLayoutManager();
        if ((v2_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            androidx.recyclerview.widget.GridLayoutManager v2_2 = ((androidx.recyclerview.widget.GridLayoutManager) v2_1);
            v2_2.setSpanSizeLookup(new com.yunke.view.stickyhead.utils.b$a(p3, p4, v2_2, v2_2.getSpanSizeLookup()));
        }
        return;
    }

    public static void b(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, androidx.recyclerview.widget.RecyclerView$Adapter p3, int p4)
    {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams v0_1 = p2.itemView.getLayoutParams();
        if ((v0_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams)) {
            int v2_1;
            if (p3.getItemViewType(p2.getLayoutPosition()) != p4) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            ((androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0_1).setFullSpan(v2_1);
        }
        return;
    }
}
