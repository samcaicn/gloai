package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$i extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion a;
    final synthetic int b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic String e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic int h;
    final synthetic int i;

    AssistSuggestionCardKt$i(com.yunke.helper.assistreply.timeline.Suggestion p1, int p2, boolean p3, kotlin.jvm.functions.Function1 p4, String p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, int p8, int p9)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p11, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.h | 1)), this.i);
        return;
    }
}
