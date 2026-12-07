package com.yunke.helper.ui.aitalk;
final class AITalkPanelKt$aitalkPanel$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.aitalk.AITalkPanelKt$aitalkPanel$1 a;

    static AITalkPanelKt$aitalkPanel$1()
    {
        com.yunke.helper.ui.aitalk.AITalkPanelKt$aitalkPanel$1.a = new com.yunke.helper.ui.aitalk.AITalkPanelKt$aitalkPanel$1();
        return;
    }

    AITalkPanelKt$aitalkPanel$1()
    {
        super(1);
        return;
    }

    public final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel a(androidx.lifecycle.ViewModelStoreOwner p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$panelDescriptor");
        return new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel(new com.yunke.helper.ui.aitalk.repository.AITalkRepository());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((androidx.lifecycle.ViewModelStoreOwner) p1));
    }
}
