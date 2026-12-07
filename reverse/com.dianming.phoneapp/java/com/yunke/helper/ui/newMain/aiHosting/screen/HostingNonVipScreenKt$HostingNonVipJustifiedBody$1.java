package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingNonVipScreenKt$HostingNonVipJustifiedBody$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$1 a;

    static HostingNonVipScreenKt$HostingNonVipJustifiedBody$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$1();
        return;
    }

    HostingNonVipScreenKt$HostingNonVipJustifiedBody$1()
    {
        super(1);
        return;
    }

    public final android.widget.TextView a(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        android.widget.TextView v0_2 = new android.widget.TextView(p5);
        int v5_4 = com.yunke.helper.compose.theme.AppDimensions.a;
        v0_2.setTextSize(androidx.compose.ui.unit.TextUnit.getValue-impl(v5_4.v4()));
        v0_2.setTextColor(androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(com.yunke.helper.compose.theme.AppColors.a.V3()));
        v0_2.setLineSpacing(0, (androidx.compose.ui.unit.TextUnit.getValue-impl(v5_4.u4()) / androidx.compose.ui.unit.TextUnit.getValue-impl(v5_4.v4())));
        v0_2.setJustificationMode(1);
        return v0_2;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.content.Context) p1));
    }
}
