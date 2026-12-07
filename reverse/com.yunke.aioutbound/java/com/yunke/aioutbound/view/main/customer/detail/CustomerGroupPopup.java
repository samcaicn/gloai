package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerGroupPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int v;
    public final java.util.ArrayList s;
    public final String t;
    public final tt0 u;

    public CustomerGroupPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, java.util.ArrayList p2, String p3, tt0 p4)
    {
        p1.getClass();
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = p4;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_group;
    }

    public final void k()
    {
        android.view.View v0_2 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.rv_list));
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        kotlin.jvm.internal.Ref$ObjectRef v1_0 = new kotlin.jvm.internal.Ref$ObjectRef();
        java.util.ArrayList v8 = this.s;
        int v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v8));
        m9 v2_1 = v8.size();
        int v9 = 0;
        int v4_0 = 0;
        while (v4_0 < v2_1) {
            boolean v5_5 = v8.get(v4_0);
            v4_0++;
            v3_1.add(((String) ((kotlin.Pair) v5_5).getSecond()));
        }
        m9 v2_4 = new pf0(v3_1, ap3.item_customer_group, jo3.tv_groptitle, jo3.rl_zhengxu, new bv0(v1_0, 2));
        v1_0.element = v2_4;
        int v3_2 = v8.size();
        int v4_2 = 0;
        while (v4_2 < v3_2) {
            boolean v5_1 = v8.get(v4_2);
            v4_2++;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Pair) v5_1).getFirst(), this.t)) {
                v9++;
            }
            m9 v2_6;
            v2_4.d(v9);
            m9 v2_5 = v1_0.element;
            if (v2_5 != null) {
                v2_6 = ((pf0) v2_5);
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v2_6 = 0;
            }
            v0_2.setAdapter(v2_6);
            this.findViewById(jo3.tv_quxiao).setOnClickListener(new i(this, 27));
            this.findViewById(jo3.tv_queding).setOnClickListener(new m9(22, this, v1_0));
            return;
        }
        v9 = -1;
    }
}
