package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$8$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MaterialLibraryScreenKt$MaterialLibraryContent$8$8(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, int p3)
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1517125454, p5, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryContent.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:747)");
            }
            int v1_2 = this.c;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheet(this.a, this.b, p4, (((v1_2 >> 6) & 112) | ((v1_2 >> 12) & 14)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
