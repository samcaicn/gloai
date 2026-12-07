package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelSearchHint$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic int b;

    MaterialPanelContentKt$PanelSearchHint$1(String p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.ColumnScope p27, androidx.compose.runtime.Composer p28, int p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "$this$PanelBodyCard");
        if (((p29 & 81) == 16) && (p28.getSkipping())) {
            p28.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1063903359, p29, -1, "com.yunke.helper.ui.newMain.material.panel.PanelSearchHint.<anonymous> (MaterialPanelContent.kt:1078)");
            }
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            int v2_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231641, p28, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v11, v2_4.md(), v2_4.ld()), 0, 0, 0, 0, p28, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 17))), p28, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g(this.a, 0, com.yunke.helper.compose.theme.AppColors.a.S0(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p28, ((this.b & 14) | 3456), 0, 131058);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
