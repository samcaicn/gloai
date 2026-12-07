package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgHeader$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    MsgScreenKt$MsgHeader$1$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p1, kotlin.jvm.functions.Function1 p2, int p3)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(940689461, p5, -1, "com.yunke.helper.ui.materialHome.screen.MsgHeader.<anonymous>.<anonymous> (MsgScreen.kt:291)");
            }
            if (this.a.m()) {
                com.yunke.helper.ui.materialHome.screen.MsgScreenKt.access$ClearUnreadCapsule(this.b, p4, ((this.c >> 3) & 14));
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
