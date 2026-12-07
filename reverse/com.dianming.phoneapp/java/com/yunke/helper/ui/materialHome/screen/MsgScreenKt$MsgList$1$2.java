package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgList$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState a;
    final synthetic kotlin.jvm.functions.Function0 b;

    MsgScreenKt$MsgList$1$2(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$item");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(822811025, p5, -1, "com.yunke.helper.ui.materialHome.screen.MsgList.<anonymous>.<anonymous> (MsgScreen.kt:435)");
            }
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.access$BrowseCard(this.a.j(), this.b, p4, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
