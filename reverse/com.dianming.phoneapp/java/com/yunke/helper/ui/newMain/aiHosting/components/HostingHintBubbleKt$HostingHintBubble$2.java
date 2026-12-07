package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingHintBubbleKt$HostingHintBubble$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic String c;

    HostingHintBubbleKt$HostingHintBubble$2(kotlin.jvm.functions.Function0 p1, int p2, String p3)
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

    public final void invoke(androidx.compose.runtime.Composer p48, int p49)
    {
        if (((p49 & 11) == 2) && (p48.getSkipping())) {
            p48.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1472569269, p49, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingHintBubble.<anonymous> (HostingHintBubble.kt:66)");
            }
            boolean v1_2 = com.yunke.helper.compose.theme.AppColors.a;
            String v2_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.material3.TextKt.Text--4IGK_g(this.c, com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.widthIn-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, v2_3.Y0(), 1, 0), v1_2.s(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v2_3.a1())), v2_3.Z0()), this.a, p48, ((this.b >> 3) & 112)), v1_2.t(), v2_3.c1(), 0, 0, 0, 0, 0, 0, v2_3.X0(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p48, (((this.b >> 3) & 14) | 3456), 6, 64496);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
