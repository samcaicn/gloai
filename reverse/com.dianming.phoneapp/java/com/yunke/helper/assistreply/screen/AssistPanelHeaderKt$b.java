package com.yunke.helper.assistreply.screen;
final class AssistPanelHeaderKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic int d;

    AssistPanelHeaderKt$b(boolean p1, kotlin.jvm.functions.Function0 p2, int p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(this.a, this.b, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)), this.d);
        return;
    }
}
