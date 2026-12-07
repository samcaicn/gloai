package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    MaterialEditScreenKt$MaterialEditContent$11$6(kotlin.jvm.functions.Function2 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, int p4)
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

    public final void invoke(androidx.compose.runtime.Composer p6, int p7)
    {
        if (((p7 & 11) == 2) && (p6.getSkipping())) {
            p6.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-400149972, p7, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialEditContent.<anonymous>.<anonymous> (MaterialEditScreen.kt:428)");
            }
            int v2_1 = this.d;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet(this.a, this.b, this.c, p6, (((v2_1 >> 3) & 896) | (((v2_1 >> 6) & 14) | (v2_1 & 112))));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
