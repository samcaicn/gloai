package com.yunke.helper.ui.materialHome.view;
public final class TreeIndicator$bindRecyclerView$1 extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
    final synthetic com.yunke.helper.ui.materialHome.view.TreeIndicator a;

    TreeIndicator$bindRecyclerView$1(com.yunke.helper.ui.materialHome.view.TreeIndicator p1)
    {
        this.a = p1;
        return;
    }

    public void onScrolled(androidx.recyclerview.widget.RecyclerView p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        super.onScrolled(p2, p3, p4);
        this.a.setProgress(((((float) p2.computeHorizontalScrollOffset()) * 1065353216) / ((float) (p2.computeHorizontalScrollRange() - p2.computeHorizontalScrollExtent()))));
        return;
    }
}
