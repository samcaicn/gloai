package com.yunke.aioutbound.view.main.customer.detail;
public final class TimelineFilterPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int v;
    public final java.util.List s;
    public final rt0 t;
    public final java.util.Set u;

    public TimelineFilterPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, java.util.List p2, java.util.List p3, rt0 p4)
    {
        p2.getClass();
        p3.getClass();
        super(p1);
        super.s = p2;
        super.t = p4;
        Iterable v3_1 = ((java.util.Collection) p3);
        if (((java.util.Collection) p3).isEmpty()) {
            v3_1 = kotlin.collections.CollectionsKt.listOf(Integer.valueOf(-1));
        }
        super.u = kotlin.collections.CollectionsKt.toMutableSet(((Iterable) v3_1));
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_timeline_filter;
    }

    public final void k()
    {
        android.view.View v0_6 = ((android.view.ViewGroup) this.findViewById(jo3.rv_list));
        em4 v1_5 = android.view.LayoutInflater.from(this.getContext());
        int v2_0 = ((Iterable) this.s).iterator();
        while (v2_0.hasNext()) {
            int v3_2 = ((kotlin.Pair) v2_0.next());
            s04 v5_1 = ((String) v3_2.component1());
            int v3_5 = ((Number) v3_2.component2()).intValue();
            android.view.View v4_1 = v1_5.inflate(ap3.item_timeline_filter, v0_6, 0);
            android.widget.TextView v6_3 = ((android.widget.TextView) v4_1.findViewById(jo3.tv_neirong));
            v6_3.setText(v5_1);
            v6_3.setSelected(this.u.contains(Integer.valueOf(v3_5)));
            v6_3.setOnClickListener(new s04(this, v3_5, v6_3, 7));
            v0_6.addView(v4_1);
        }
        this.findViewById(jo3.ll_cancel).setOnClickListener(new em4(this, 0));
        this.findViewById(jo3.ll_confirm).setOnClickListener(new em4(this, 1));
        return;
    }
}
