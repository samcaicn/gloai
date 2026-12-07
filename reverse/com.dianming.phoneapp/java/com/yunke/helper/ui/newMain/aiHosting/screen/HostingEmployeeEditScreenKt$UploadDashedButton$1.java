package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$UploadDashedButton$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$UploadDashedButton$1 a;

    static HostingEmployeeEditScreenKt$UploadDashedButton$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$UploadDashedButton$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$UploadDashedButton$1();
        return;
    }

    HostingEmployeeEditScreenKt$UploadDashedButton$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "$this$drawBehind");
        long v3_5 = p16.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 1)));
        long v5_3 = p16.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)));
        int v6_3 = p16.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)));
        int v8_0 = new float[2];
        v8_0[0] = v5_3;
        v8_0[1] = v6_3;
        androidx.compose.ui.graphics.drawscope.DrawScope.drawRoundRect-u-Aw5IA$default(p16, com.yunke.helper.compose.theme.AppColors.a.N(), 0, 0, androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(p16.toPx-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.r2()), p16.toPx-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.r2())), new androidx.compose.ui.graphics.drawscope.Stroke(v3_5, 0, 0, 0, androidx.compose.ui.graphics.PathEffect$Companion.dashPathEffect$default(androidx.compose.ui.graphics.PathEffect.Companion, v8_0, 0, 2, 0), 14, 0), 0, 0, 0, 230, 0);
        return;
    }
}
