package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkPanelRoot$2$2$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;

    AITalkPanelScreenKt$AITalkPanelRoot$2$2$2$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float p3)
    {
        this.a.invoke(new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha(p3));
        return;
    }
}
