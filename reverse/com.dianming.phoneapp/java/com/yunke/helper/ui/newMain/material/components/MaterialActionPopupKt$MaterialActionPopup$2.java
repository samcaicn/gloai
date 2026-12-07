package com.yunke.helper.ui.newMain.material.components;
final class MaterialActionPopupKt$MaterialActionPopup$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;

    MaterialActionPopupKt$MaterialActionPopup$2(kotlin.jvm.functions.Function1 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1413788946, p5, -1, "com.yunke.helper.ui.newMain.material.components.MaterialActionPopup.<anonymous> (MaterialActionPopup.kt:82)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.access$PopupCard(this.a, p4, ((this.b >> 6) & 14));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
