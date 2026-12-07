package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerMorePopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final java.util.List u;
    public final java.util.List s;
    public final tt0 t;

    static CustomerMorePopup()
    {
        kotlin.Pair v2 = kotlin.TuplesKt.to("编辑客户资料", Integer.valueOf(jo3.rl_bianji));
        kotlin.TuplesKt.to("变更分组", Integer.valueOf(jo3.rl_biangengfenzu));
        kotlin.TuplesKt.to("分享客户信息", Integer.valueOf(jo3.rl_fenxaing));
        kotlin.TuplesKt.to("现场录音", Integer.valueOf(jo3.rl_xianchangluyin));
        kotlin.TuplesKt.to("变更跟进人", Integer.valueOf(jo3.rl_genjin));
        kotlin.TuplesKt.to("添加协作人", Integer.valueOf(jo3.rl_addxiezuoren));
        kotlin.TuplesKt.to("删除协作人", Integer.valueOf(jo3.rl_shanchuxiezuoren));
        kotlin.TuplesKt.to("打标签", Integer.valueOf(jo3.rl_dabiaoqian));
        kotlin.TuplesKt.to("订单", Integer.valueOf(jo3.rl_dingdan));
        com.yunke.aioutbound.view.main.customer.detail.CustomerMorePopup.u = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {v2, kotlin.TuplesKt.to("删除该客户", Integer.valueOf(jo3.rl_shanchu))}));
        return;
    }

    public CustomerMorePopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, java.util.List p2, tt0 p3)
    {
        p2.getClass();
        super(p1);
        super.s = p2;
        super.t = p3;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_more;
    }

    public final void k()
    {
        android.view.View v0_3 = ((Iterable) com.yunke.aioutbound.view.main.customer.detail.CustomerMorePopup.u).iterator();
        while(true) {
            int v2_0 = 8;
            boolean v4_5 = this.s;
            if (!v0_3.hasNext()) {
                break;
            }
            i v1_7 = ((kotlin.Pair) v0_3.next());
            String v5_4 = ((String) v1_7.component1());
            i v1_11 = this.findViewById(((Number) v1_7.component2()).intValue());
            if (v4_5.contains(v5_4)) {
                v2_0 = 0;
            }
            v1_11.setVisibility(v2_0);
            v1_11.setOnClickListener(new pw0(this, v5_4, 0));
        }
        android.view.View v0_2 = ((Iterable) v4_5).iterator();
        while (v0_2.hasNext()) {
            i v1_1 = v0_2.next();
            boolean v4_2 = ((String) v1_1);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_2, "加入黑名单")) || (kotlin.jvm.internal.Intrinsics.areEqual(v4_2, "移出黑名单"))) {
            }
            i v1_2 = ((String) v1_1);
            android.view.View v0_5 = this.findViewById(jo3.rl_heimingdan);
            if (v1_2 != null) {
                v2_0 = 0;
            }
            v0_5.setVisibility(v2_0);
            if (v1_2 != null) {
                ((android.widget.TextView) this.findViewById(jo3.tv_heimingdan)).setText(v1_2);
                v0_5.setOnClickListener(new pw0(this, v1_2, 1));
            }
            this.findViewById(jo3.tv_quxiao).setOnClickListener(new i(this, 28));
            return;
        }
        v1_1 = 0;
    }
}
