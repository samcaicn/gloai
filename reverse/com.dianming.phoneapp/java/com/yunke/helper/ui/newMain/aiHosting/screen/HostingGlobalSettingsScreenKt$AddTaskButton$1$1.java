package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$AddTaskButton$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic float a;

    HostingGlobalSettingsScreenKt$AddTaskButton$1$1(float p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "$this$drawBehind");
        androidx.compose.ui.graphics.Brush v1_1 = com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush();
        float v3_5 = p15.toPx-0680j_4(this.a);
        int v5_3 = p15.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)));
        long v6_3 = p15.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)));
        androidx.compose.ui.graphics.PathEffect v7_0 = new float[2];
        v7_0[0] = v5_3;
        v7_0[1] = v6_3;
        androidx.compose.ui.graphics.drawscope.DrawScope.drawRoundRect-ZuiqVtQ$default(p15, v1_1, 0, 0, androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(p15.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), 0, 2, 0), 0, new androidx.compose.ui.graphics.drawscope.Stroke(v3_5, 0, 0, 0, androidx.compose.ui.graphics.PathEffect$Companion.dashPathEffect$default(androidx.compose.ui.graphics.PathEffect.Companion, v7_0, 0, 2, 0), 14, 0), 0, 0, 214, 0);
        return;
    }
}
