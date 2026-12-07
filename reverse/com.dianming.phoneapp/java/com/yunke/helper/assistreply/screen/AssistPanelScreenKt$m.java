package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$m extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.assistreply.model.AssistUiState b;
    final synthetic com.yunke.helper.assistreply.viewModel.AssistPanelViewModel c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic int e;

    AssistPanelScreenKt$m(java.util.List p1, com.yunke.helper.assistreply.model.AssistUiState p2, com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p3, kotlin.jvm.functions.Function1 p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
