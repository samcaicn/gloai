package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerProgressPopup extends com.lxj.xpopup.core.BottomPopupView {
    public final java.util.List s;
    public final Integer t;
    public final rt0 u;

    public CustomerProgressPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, java.util.List p2, Integer p3, rt0 p4)
    {
        p2.getClass();
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = p4;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_progress;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) this.getContext().getResources().getDisplayMetrics().heightPixels) * 1059481190));
    }

    public final void k()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.lv_list));
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        java.util.Iterator v1_3 = this.s;
        int v2_1 = ((Iterable) v1_3);
        int v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_1));
        int v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            v4_1.add(((String) ((kotlin.Pair) v2_2.next()).getSecond()));
        }
        pf0 v3_3 = new pf0(v4_1, ap3.item_customer_progress, jo3.tv_jindu, jo3.iv_xuanze, new bv0(this, 4));
        java.util.Iterator v1_0 = v1_3.iterator();
        int v2_4 = 0;
        while (v1_0.hasNext()) {
            int v4_7 = ((Number) ((kotlin.Pair) v1_0.next()).getFirst()).intValue();
            int v5_1 = this.t;
            if ((v5_1 == 0) || (v4_7 != v5_1.intValue())) {
                v2_4++;
            }
            v3_3.d(v2_4);
            v0_2.setAdapter(v3_3);
            return;
        }
        v2_4 = -1;
        v3_3.d(v2_4);
        v0_2.setAdapter(v3_3);
        return;
    }
}
