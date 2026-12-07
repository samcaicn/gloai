package com.yunke.helper.ui.newMain.material.components;
final class MaterialChipRowKt$MaterialChipRow$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic Integer b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    MaterialChipRowKt$MaterialChipRow$1$1(java.util.List p1, Integer p2, kotlin.jvm.functions.Function1 p3, int p4)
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

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2067970613, p6, -1, "com.yunke.helper.ui.newMain.material.components.MaterialChipRow.<anonymous>.<anonymous> (MaterialChipRow.kt:100)");
            }
            int v2_1 = this.d;
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.access$GroupChipsContent(this.a, this.b, this.c, p5, (((v2_1 >> 3) & 896) | ((v2_1 & 112) | 8)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
