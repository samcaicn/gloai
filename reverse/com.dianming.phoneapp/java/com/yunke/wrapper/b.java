package com.yunke.wrapper;
public class b {

    public b()
    {
        return;
    }

    public static void a(androidx.recyclerview.widget.RecyclerView$Adapter p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.wrapper.b$b p3)
    {
        p1.onAttachedToRecyclerView(p2);
        androidx.recyclerview.widget.GridLayoutManager v1_1 = p2.getLayoutManager();
        if ((v1_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            androidx.recyclerview.widget.GridLayoutManager v1_2 = ((androidx.recyclerview.widget.GridLayoutManager) v1_1);
            v1_2.setSpanSizeLookup(new com.yunke.wrapper.b$a(p3, v1_2, v1_2.getSpanSizeLookup()));
            v1_2.setSpanCount(v1_2.getSpanCount());
        }
        return;
    }

    public static void b(androidx.recyclerview.widget.RecyclerView$ViewHolder p1)
    {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams v1_2 = p1.itemView.getLayoutParams();
        if ((v1_2 != null) && ((v1_2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams))) {
            ((androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v1_2).setFullSpan(1);
        }
        return;
    }
}
