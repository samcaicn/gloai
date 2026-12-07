package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic int f;

    MaterialEditScreenKt$MaterialEditContent$11$3(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        if (((p11 & 11) == 2) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1478392983, p11, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditContent.<anonymous>.<anonymous> (MaterialEditScreen.kt:392)");
            }
            int v11_3 = this.f;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt.MaterialGroupPickSheet(this.a.s(), this.a.t(), this.b, this.c, this.d, this.e, p10, (((((v11_3 & 896) | 8) | ((v11_3 << 6) & 7168)) | ((v11_3 << 3) & 57344)) | ((v11_3 << 15) & 458752)), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
