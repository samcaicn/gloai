package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkAlphaBar$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic float a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    AITalkPanelScreenKt$AITalkAlphaBar$2(float p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.access$AITalkAlphaBar(this.a, this.b, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)));
        return;
    }
}
