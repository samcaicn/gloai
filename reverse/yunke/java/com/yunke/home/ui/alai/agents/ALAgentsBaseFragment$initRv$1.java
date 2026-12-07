package com.yunke.home.ui.alai.agents;
final class ALAgentsBaseFragment$initRv$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsBaseFragment this$0;

    public ALAgentsBaseFragment$initRv$1(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof com.android.lib.base.data.a)) {
            if (!(p3 instanceof p.a)) {
                if ((p3 instanceof p.b)) {
                    ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.this$0.getVb()).srlRefresh.setRefreshing(0);
                    androidx.swiperefreshlayout.widget.SwipeRefreshLayout v2_1 = this.this$0;
                    String v3_3 = ((p.b) p3).a().getMessage();
                    if (v3_3 == null) {
                        v3_3 = "获取智能体列表失败";
                    }
                    com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.L(v2_1, v3_3);
                }
                return;
            } else {
                String v3_6 = ((java.util.List) ((p.a) p3).c());
                if (v3_6 == null) {
                    v3_6 = kotlin.collections.o.j();
                }
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.I(this.this$0, v3_6);
                int v0_6 = com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.F(this.this$0);
                if (v0_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v0_6 = 0;
                }
                v0_6.submitList(v3_6);
                ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.this$0.getVb()).srlRefresh.setRefreshing(0);
                return;
            }
        } else {
            ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.this$0.getVb()).srlRefresh.setRefreshing(1);
            return;
        }
    }
}
