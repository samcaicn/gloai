package com.yunke.home.ui.newai.model;
final class NewAiModelChooseFragment$observeList$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.model.NewAiModelChooseFragment this$0;

    public NewAiModelChooseFragment$observeList$1(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p6)
    {
        if (!(p6 instanceof com.android.lib.base.data.a)) {
            String v2 = 0;
            if (!(p6 instanceof p.a)) {
                if ((p6 instanceof p.b)) {
                    android.content.Context v3_0 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext(...)");
                    String v6_3 = ((p.b) p6).a().getMessage();
                    if (v6_3 == null) {
                        v6_3 = "获取大模型列表失败";
                    }
                    com.yunke.base.utils.s.a.a(v3_0, v6_3);
                    String v5_2 = com.yunke.home.ui.newai.model.NewAiModelChooseFragment.access$getAdapter$p(this.this$0);
                    if (v5_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        v5_2 = 0;
                    }
                    v5_2.submitList(0);
                }
            } else {
                String v6_6 = ((java.util.List) ((p.a) p6).c());
                if (v6_6 == null) {
                    v6_6 = kotlin.collections.o.j();
                }
                int v0_3 = com.yunke.home.ui.newai.model.NewAiModelChooseFragment.access$getAdapter$p(this.this$0);
                if (v0_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v0_3 = 0;
                }
                v0_3.submitList(v6_6);
                String v6_8 = com.yunke.home.ui.newai.model.NewAiModelChooseFragment.access$getAdapter$p(this.this$0);
                if (v6_8 != null) {
                    v2 = v6_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                v2.setSelectedId(com.yunke.home.ui.newai.model.NewAiModelChooseFragment.access$getSelectedId$p(this.this$0));
                return;
            }
        }
        return;
    }
}
