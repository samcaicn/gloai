package com.yunke.home.ui.newai.agents.create;
final class ALCreateAgentFragment$observeViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment this$0;

    public ALCreateAgentFragment$observeViewModel$1(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p1)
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
        if (!(p3 instanceof p.a)) {
            if ((p3 instanceof p.b)) {
                com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment v2_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
                String v3_3 = ((p.b) p3).a().getMessage();
                if (v3_3 == null) {
                    v3_3 = "获取大模型列表失败";
                }
                com.yunke.base.utils.s.a.a(v2_3, v3_3);
            }
        } else {
            com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.K(this.this$0, ((java.util.List) ((p.a) p3).c()));
            if (com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.I(this.this$0) == null) {
                String v3_8 = ((com.yunke.home.model.response.Model) kotlin.collections.CollectionsKt___CollectionsKt.d0(((java.util.List) ((p.a) p3).c())));
                if (v3_8 != null) {
                    com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment v2_1 = this.this$0;
                    com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.M(v2_1, v3_8);
                    com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.E(v2_1, v3_8);
                    return;
                }
            }
        }
        return;
    }
}
