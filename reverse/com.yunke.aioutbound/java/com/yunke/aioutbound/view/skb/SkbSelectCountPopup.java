package com.yunke.aioutbound.view.skb;
public final class SkbSelectCountPopup extends com.lxj.xpopup.core.BottomPopupView {
    public final String s;
    public final kotlin.jvm.functions.Function1 t;
    public final java.util.List u;
    public int v;

    public SkbSelectCountPopup(android.content.Context p7, kotlin.jvm.functions.Function1 p8)
    {
        p7.getClass();
        super(p7);
        super.s = "联系人";
        super.t = p8;
        Integer v0 = Integer.valueOf(30);
        Integer.valueOf(50);
        Integer.valueOf(100);
        Integer.valueOf(500);
        Integer.valueOf(1000);
        super.u = kotlin.collections.CollectionsKt.listOf(new Integer[] {v0, Integer.valueOf(2000)}));
        super.v = -1;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.dialog_skb_select_count;
    }

    public int getMaxHeight()
    {
        return ((int) (((double) this.getContext().getResources().getDisplayMetrics().heightPixels) * 4602678819172646912));
    }

    public final void k()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.rvOptions));
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        v0_2.setAdapter(new qb4(this));
        return;
    }
}
