package com.yunke.aioutbound.view.main.customer.create;
public final class CascadePickPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int E;
    public final od0 A;
    public final nd0 B;
    public com.scwang.smart.refresh.layout.SmartRefreshLayout C;
    public final String s;
    public final String t;
    public final int u;
    public final kotlin.jvm.functions.Function2 v;
    public final kotlin.jvm.functions.Function1 w;
    public final kotlinx.coroutines.CoroutineScope x;
    public kotlinx.coroutines.Job y;
    public final java.util.ArrayList z;

    public CascadePickPopup(com.yunke.aioutbound.view.main.customer.create.CreateCustomerActivity p1, String p2, String p3, int p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6)
    {
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = p4;
        super.v = p5;
        super.w = p6;
        super.x = kotlinx.coroutines.CoroutineScopeKt.MainScope();
        super.z = new java.util.ArrayList();
        nd0 v1_3 = new od0();
        v1_3.a = kotlin.collections.CollectionsKt.emptyList();
        v1_3.b = 1;
        super.A = v1_3;
        super.B = new nd0(new j0(super, 17));
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_region;
    }

    public int getMaxHeight()
    {
        int v2_4 = this.getContext().getResources().getDisplayMetrics();
        return (v2_4.heightPixels - ((int) (1125515264 * v2_4.density)));
    }

    public final void k()
    {
        ((android.widget.TextView) this.findViewById(jo3.popup_title)).setText(this.s);
        this.C = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) this.findViewById(jo3.swipe_refresh_header));
        android.view.View v0_3 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.lv_xuanzediqu));
        v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_3.getContext()));
        v0_3.setAdapter(this.A);
        android.view.View v0_7 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.lv_dibukuang));
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_7.getContext()));
        v0_7.setAdapter(this.B);
        this.findViewById(jo3.popup_clear).setOnClickListener(new i(this, 11));
        this.r();
        this.p();
        return;
    }

    public final void l()
    {
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.x, 0, 1, 0);
        return;
    }

    public final void p()
    {
        kotlinx.coroutines.Job v0_0 = this.y;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.Job v0_5 = kotlin.collections.CollectionsKt.emptyList();
        int v2_3 = this.B;
        v2_3.getClass();
        v0_5.getClass();
        v2_3.b = v0_5;
        v2_3.notifyDataSetChanged();
        kotlinx.coroutines.Job v0_2 = kotlin.collections.CollectionsKt.toList(this.z);
        if (v0_2.size() < this.u) {
            this.y = kotlinx.coroutines.BuildersKt.launch$default(this.x, 0, 0, new pd0(this, v0_2, 0), 3, 0);
            return;
        } else {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v6_1 = this.C;
            if (v6_1 != null) {
                v6_1.finishRefresh();
            }
            return;
        }
    }

    public final void q()
    {
        this.getContext();
        pd3 v0_1 = new pd3();
        Boolean v2 = Boolean.FALSE;
        v0_1.b = 0;
        v0_1.h = 0;
        v0_1.e = 1;
        v0_1.g = 0;
        v0_1.a = Boolean.TRUE;
        v0_1.f = 0;
        v0_1.c = v2;
        v0_1.d = v2;
        this.a = v0_1;
        this.n();
        return;
    }

    public final void r()
    {
        java.util.ArrayList v1_2;
        boolean v0_0 = this.z;
        if (!v0_0.isEmpty()) {
            v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_0));
            int v2_1 = v0_0.size();
            int v3 = 0;
            while (v3 < v2_1) {
                String v4_0 = v0_0.get(v3);
                v3++;
                v1_2.add(((md0) v4_0).b);
            }
        } else {
            v1_2 = kotlin.collections.CollectionsKt.listOf(this.t);
        }
        boolean v0_1 = v0_0.isEmpty();
        od0 v5_1 = this.A;
        v5_1.getClass();
        v1_2.getClass();
        v5_1.a = v1_2;
        v5_1.b = v0_1;
        v5_1.notifyDataSetChanged();
        return;
    }
}
