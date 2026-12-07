package com.yunke.helper.ui.newMain.material.components;
final class MaterialCardKt$MaterialCard$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;
    final synthetic java.util.List d;

    MaterialCardKt$MaterialCard$2(java.util.List p1, kotlin.jvm.functions.Function1 p2, int p3, java.util.List p4)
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

    public final void invoke(androidx.compose.runtime.Composer p22, int p23)
    {
        if (((p23 & 11) == 2) && (p22.getSkipping())) {
            p22.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1093168385, p23, -1, "com.yunke.helper.ui.newMain.material.components.MaterialCard.<anonymous> (MaterialCard.kt:283)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(this.a, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), 0, this.b, 0, 0, 0, p22, (((this.c << 9) & 7168) | 56), 116);
            if (!this.d.isEmpty()) {
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardTagRow(this.d, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v1_1, 0, com.yunke.helper.compose.theme.AppDimensions.a.y9(), 0, 0, 13, 0), 0, p22, 56, 4);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
