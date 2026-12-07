package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion b;

    AssistSuggestionCardKt$b(kotlin.jvm.functions.Function1 p1, com.yunke.helper.assistreply.timeline.Suggestion p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        this.a.invoke(new com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked(this.b.t()));
        return;
    }
}
