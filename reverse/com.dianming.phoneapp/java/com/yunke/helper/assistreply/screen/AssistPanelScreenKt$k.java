package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$k extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.assistreply.viewModel.AssistPanelViewModel a;

    AssistPanelScreenKt$k(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.assistreply.model.AssistPanelIntent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        this.a.c(p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.assistreply.model.AssistPanelIntent) p1));
        return kotlin.Unit.INSTANCE;
    }
}
