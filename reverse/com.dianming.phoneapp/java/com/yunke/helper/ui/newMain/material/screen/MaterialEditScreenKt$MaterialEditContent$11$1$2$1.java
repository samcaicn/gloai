package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    MaterialEditScreenKt$MaterialEditContent$11$1$2$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p1, kotlin.jvm.functions.Function1 p2, int p3)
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

    public final void invoke(androidx.compose.foundation.layout.ColumnScope p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$FormCard");
        if (((p10 & 81) == 16) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1806058974, p10, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MaterialEditScreen.kt:335)");
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$EditTextField(this.a.F(), this.b, "请输入标题名称", 0, p9, (((this.c >> 21) & 112) | 384), 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
