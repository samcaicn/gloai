package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$l extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion a;
    final synthetic androidx.compose.runtime.MutableState b;

    AssistPanelScreenKt$l(com.yunke.helper.assistreply.timeline.Suggestion p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rowId");
        int v0_1 = new com.yunke.helper.assistreply.screen.AssistMatchExpandKey(this.a.t(), p3);
        androidx.compose.runtime.MutableState v3_1 = this.b;
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$4(v3_1), v0_1)) {
            v0_1 = 0;
        }
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$5(v3_1, v0_1);
        return;
    }
}
