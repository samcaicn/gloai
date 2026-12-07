package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingHomeScreenKt$HostingStatusCard$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$1$2 a;

    static HostingHomeScreenKt$HostingStatusCard$1$2()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$1$2.a = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$1$2();
        return;
    }

    HostingHomeScreenKt$HostingStatusCard$1$2()
    {
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p3, Object p4, Object p5)
    {
        return this.invoke-3p2s80s(((androidx.compose.ui.layout.MeasureScope) p3), ((androidx.compose.ui.layout.Measurable) p4), ((androidx.compose.ui.unit.Constraints) p5).unbox-impl());
    }

    public final androidx.compose.ui.layout.MeasureResult invoke-3p2s80s(androidx.compose.ui.layout.MeasureScope p8, androidx.compose.ui.layout.Measurable p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$layout");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "measurable");
        androidx.compose.ui.layout.Placeable v9_1 = p9.measure-BRTryo0(p10);
        return androidx.compose.ui.layout.MeasureScope.layout$default(p8, v9_1.getWidth(), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$1$2$1(v9_1), 4, 0);
    }
}
