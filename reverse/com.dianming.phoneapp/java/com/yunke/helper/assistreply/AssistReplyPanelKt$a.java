package com.yunke.helper.assistreply;
final class AssistReplyPanelKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.AssistReplyPanelKt$a a;

    static AssistReplyPanelKt$a()
    {
        com.yunke.helper.assistreply.AssistReplyPanelKt$a.a = new com.yunke.helper.assistreply.AssistReplyPanelKt$a();
        return;
    }

    AssistReplyPanelKt$a()
    {
        super(1);
        return;
    }

    public final com.yunke.helper.assistreply.viewModel.AssistPanelViewModel a(androidx.lifecycle.ViewModelStoreOwner p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$panelDescriptor");
        return new com.yunke.helper.assistreply.viewModel.AssistPanelViewModel(com.yunke.helper.assistreply.AssistReplyManager.a);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((androidx.lifecycle.ViewModelStoreOwner) p1));
    }
}
