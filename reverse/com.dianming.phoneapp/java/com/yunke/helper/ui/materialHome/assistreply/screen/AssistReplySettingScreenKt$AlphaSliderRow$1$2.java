package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AlphaSliderRow$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.runtime.MutableState a;

    AssistReplySettingScreenKt$AlphaSliderRow$1$2(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.BoxWithConstraintsScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope p22, androidx.compose.runtime.Composer p23, int p24)
    {
        androidx.compose.ui.Modifier v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "$this$BoxWithConstraints");
        if ((p24 & 14) != 0) {
            v2_3 = p24;
        } else {
            androidx.compose.ui.Modifier v2_1;
            if (!p23.changed(p22)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_3 = (v2_1 | p24);
        }
        if (((v2_3 & 91) == 18) && (p23.getSkipping())) {
            p23.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(270925226, p24, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AlphaSliderRow.<anonymous>.<anonymous> (AssistReplySettingScreen.kt:429)");
            }
            int v1_10 = p22.getMaxWidth-D9Ej5fM();
            androidx.compose.ui.Modifier v2_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v4_7 = v2_9.k7();
            int v5_6 = kotlin.ranges.RangesKt.coerceIn(((com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.access$AlphaSliderRow$lambda$13(this.a) - 1050253722) / 1060320051), 0, 1065353216);
            int v6_5 = androidx.compose.ui.Modifier.Companion;
            int v9_3 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p22.align(v6_5, v9_3.getCenterStart()), 0, 1, 0), v2_9.n7()), com.yunke.helper.compose.theme.AppColors.a.D0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), p23, 0);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(p22.align(v6_5, v9_3.getCenterStart()), androidx.compose.ui.unit.Dp.constructor-impl((v1_10 * v5_6))), v2_9.n7()), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.access$getAssistSliderGradientBrush$p(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape(), 0, 4, 0), p23, 0);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231357, p23, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(p22.align(v6_5, v9_3.getCenterStart()), androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v4_7 + androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v1_10 - androidx.compose.ui.unit.Dp.constructor-impl((v4_7 * ((float) 2))))) * v5_6)))) - androidx.compose.ui.unit.Dp.constructor-impl((v2_9.j7() / ((float) 2))))), 0, 2, 0), v2_9.j7()), 0, 0, 0, 0, p23, 56, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
