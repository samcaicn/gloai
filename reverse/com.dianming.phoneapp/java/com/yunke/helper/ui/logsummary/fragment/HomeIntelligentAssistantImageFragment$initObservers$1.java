package com.yunke.helper.ui.logsummary.fragment;
final class HomeIntelligentAssistantImageFragment$initObservers$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment a;

    HomeIntelligentAssistantImageFragment$initObservers$1(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            int v0_0 = com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.q(this.a);
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dataGroupAdapter");
                v0_0 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AiAutoLogHistoryModel>");
            v0_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p3));
        }
        return;
    }
}
