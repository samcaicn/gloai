package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogRow$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;

    HostingLogSectionKt$HostingLogRow$1$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope p17)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$1$1$1 v4_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$this$drawWithCache");
        float v8 = p17.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912)));
        if (!this.a.f0()) {
            v4_3 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
        } else {
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$1$1$1 v4_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            v4_3 = androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v4_4.L1() + v4_4.J1())) + v4_4.M1()));
        }
        float v5_4 = p17.toPx-0680j_4(v4_3);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$1$1$1 v4_6 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.ui.graphics.Brush v6_2 = p17.toPx-0680j_4(v4_6.I1());
        androidx.compose.ui.graphics.PathEffect v9_0 = new float[2];
        v9_0[0] = v6_2;
        v9_0[1] = v6_2;
        androidx.compose.ui.graphics.Color[] v2_5 = com.yunke.helper.compose.theme.AppColors.a;
        return p17.onDrawBehind(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$1$1$1(v5_4, androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v2_5.D()), androidx.compose.ui.graphics.Color.box-impl(v2_5.C())})), v5_4, androidx.compose.ui.geometry.Size.getHeight-impl(androidx.compose.ui.draw.DrawResult v0_0.getSize-NH-jbRc()), 0, 8, 0), (p17.toPx-0680j_4(v4_6.N1()) + (v8 / 1073741824)), v8, androidx.compose.ui.graphics.PathEffect$Companion.dashPathEffect$default(androidx.compose.ui.graphics.PathEffect.Companion, v9_0, 0, 2, 0)));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.ui.draw.CacheDrawScope) p1));
    }
}
