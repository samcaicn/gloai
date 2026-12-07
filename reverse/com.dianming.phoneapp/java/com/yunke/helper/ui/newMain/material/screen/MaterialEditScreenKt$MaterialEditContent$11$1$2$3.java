package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$1$2$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MaterialEditScreenKt$MaterialEditContent$11$1$2$3(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.ColumnScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$FormCard");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-311583146, p5, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MaterialEditScreen.kt:359)");
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$GroupField(this.a.r(), this.b, p4, ((this.c >> 15) & 112));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
