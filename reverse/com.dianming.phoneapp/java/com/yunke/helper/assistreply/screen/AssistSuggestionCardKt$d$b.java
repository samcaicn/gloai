package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$d$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlinx.coroutines.CoroutineScope c;
    final synthetic androidx.compose.runtime.MutableState d;

    AssistSuggestionCardKt$d$b(com.yunke.helper.assistreply.timeline.Suggestion p1, kotlin.jvm.functions.Function1 p2, kotlinx.coroutines.CoroutineScope p3, androidx.compose.runtime.MutableState p4)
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

    public final void invoke-k-4lQ0M(long p7)
    {
        com.yunke.helper.assistreply.timeline.Suggestion v7_1 = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$10(this.d);
        if (v7_1 == null) {
            com.yunke.helper.assistreply.timeline.Suggestion v7_7 = this.d;
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$11(v7_7, kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$b$a(v7_7, this.a, this.b, 0), 3, 0));
            return;
        } else {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v7_1, 0, 1, 0);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$11(this.d, 0);
            if (this.a.x() != com.yunke.helper.assistreply.timeline.SuggestionStatus.c) {
                com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$fireSingleTap(this.a, this.b);
                return;
            } else {
                this.b.invoke(new com.yunke.helper.assistreply.model.AssistPanelIntent$SendClicked(this.a.t()));
                return;
            }
        }
    }
}
