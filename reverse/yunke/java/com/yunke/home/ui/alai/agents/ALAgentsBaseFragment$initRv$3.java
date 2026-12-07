package com.yunke.home.ui.alai.agents;
final class ALAgentsBaseFragment$initRv$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.agents.ALAgentsBaseFragment this$0;

    public ALAgentsBaseFragment$initRv$3(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1)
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
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.a)) {
                if (!(p4 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    java.util.List v3_1 = this.this$0;
                    String v4_3 = ((p.b) p4).a().getMessage();
                    if (v4_3 == null) {
                        v4_3 = "启用失败";
                    }
                    com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.L(v3_1, v4_3);
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.J(this.this$0, ((com.yunke.home.model.vo.IsChooseEmployeesModel) ((p.a) p4).c()).getRoodId());
                String v4_8 = this.this$0;
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment v0_4 = com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.F(v4_8);
                com.yunke.home.ui.newai.agents.AgentAdapter v1 = 0;
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v0_4 = 0;
                }
                com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.I(v4_8, v0_4.getItems());
                String v4_10 = com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.F(this.this$0);
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v4_10 = 0;
                }
                java.util.List v3_3 = com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.F(this.this$0);
                if (v3_3 != null) {
                    v1 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                v4_10.submitList(v1.getItems());
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
