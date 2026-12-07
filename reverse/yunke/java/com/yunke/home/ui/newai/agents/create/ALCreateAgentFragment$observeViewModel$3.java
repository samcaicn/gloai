package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentFragment$observeViewModel$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment this$0;

    public ALCreateAgentFragment$observeViewModel$3(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p1)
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
                if (!(p3 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment v2_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                    String v3_3 = ((p.b) p3).a().getMessage();
                    if (v3_3 == null) {
                        v3_3 = "保存失败";
                    }
                    com.yunke.base.utils.s.a.a(v2_2, v3_3);
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                String v3_6 = com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.F(this.this$0);
                if (v3_6 != null) {
                    com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.J(this.this$0, v3_6);
                }
                com.yunke.base.utils.s v0_6 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "requireContext(...)");
                com.yunke.base.utils.s.a.a(v0_6, "保存成功");
                this.this$0.requireActivity().finish();
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
