package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$d$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic boolean c;
    final synthetic androidx.compose.runtime.MutableState d;

    AssistSuggestionCardKt$d$a(com.yunke.helper.assistreply.timeline.Suggestion p1, kotlin.jvm.functions.Function1 p2, boolean p3, androidx.compose.runtime.MutableState p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p3)
    {
        this.invoke-k-4lQ0M(((androidx.compose.ui.geometry.Offset) p3).unbox-impl());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke-k-4lQ0M(long p3)
    {
        if (this.a.x() == com.yunke.helper.assistreply.timeline.SuggestionStatus.c) {
            kotlin.jvm.functions.Function1 v3_5 = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$10(this.d);
            if (v3_5 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_5, 0, 1, 0);
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$11(this.d, 0);
            this.b.invoke(new com.yunke.helper.assistreply.model.AssistPanelIntent$CopyClicked(this.a.t(), this.c));
        }
        return;
    }
}
