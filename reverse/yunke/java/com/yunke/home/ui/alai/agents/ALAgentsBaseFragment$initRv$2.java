package com.yunke.home.ui.alai.agents;
final class ALAgentsBaseFragment$initRv$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsBaseFragment this$0;

    public ALAgentsBaseFragment$initRv$2(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof p.a)) {
            if ((p4 instanceof p.b)) {
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.K(this.this$0, 0);
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment v3_2 = this.this$0;
                String v4_2 = ((p.b) p4).a().getMessage();
                if (v4_2 == null) {
                    v4_2 = "删除智能体失败";
                }
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.L(v3_2, v4_2);
            }
            return;
        } else {
            com.yunke.home.ui.alai.agents.ALAgentsBaseFragment v0_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_2, "删除成功");
            if (com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.H(this.this$0)) {
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.J(this.this$0, "");
            }
            com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.K(this.this$0, 0);
            com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.G(this.this$0);
            return;
        }
    }
}
