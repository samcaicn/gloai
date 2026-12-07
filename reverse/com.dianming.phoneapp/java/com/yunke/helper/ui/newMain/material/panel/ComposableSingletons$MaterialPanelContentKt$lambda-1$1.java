package com.yunke.helper.ui.newMain.material.panel;
final class ComposableSingletons$MaterialPanelContentKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-1$1 a;

    static ComposableSingletons$MaterialPanelContentKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-1$1();
        return;
    }

    ComposableSingletons$MaterialPanelContentKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.ColumnScope p26, androidx.compose.runtime.Composer p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "$this$PanelBodyCard");
        if (((p28 & 81) == 16) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1050392440, p28, -1, "com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.lambda-1.<anonymous> (MaterialPanelContent.kt:1103)");
            }
            androidx.compose.ui.Modifier$Companion v10 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231634, p27, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v10, androidx.compose.ui.unit.Dp.constructor-impl(((float) 65)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 50))), 0, 0, 0, 0, p27, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v10, androidx.compose.ui.unit.Dp.constructor-impl(((float) 17))), p27, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("您当前暂无任何营销素材～", 0, com.yunke.helper.compose.theme.AppColors.a.S0(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 3462, 0, 131058);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
