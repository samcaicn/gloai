package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupSheetPartsKt$MaterialDashAddButton$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$MaterialDashAddButton$1 a;

    static MaterialGroupSheetPartsKt$MaterialDashAddButton$1()
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$MaterialDashAddButton$1.a = new com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$MaterialDashAddButton$1();
        return;
    }

    MaterialGroupSheetPartsKt$MaterialDashAddButton$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$drawBehind");
        androidx.compose.ui.graphics.PathEffect$Companion v0_9 = p13.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
        androidx.compose.ui.graphics.Path v2 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path();
        v2.addRoundRect(androidx.compose.ui.geometry.RoundRectKt.RoundRect-gG7oq9Y(0, 0, androidx.compose.ui.geometry.Size.getWidth-impl(p13.getSize-NH-jbRc()), androidx.compose.ui.geometry.Size.getHeight-impl(p13.getSize-NH-jbRc()), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(v0_9, v0_9)));
        androidx.compose.ui.graphics.Brush v3_2 = com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.access$getDashAddBrush$p();
        androidx.compose.ui.graphics.drawscope.Stroke v5_1 = p13.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912)));
        androidx.compose.ui.graphics.drawscope.DrawScope v1_3 = p13.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)));
        int v6_4 = p13.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)));
        int v8_1 = new float[2];
        v8_1[0] = v1_3;
        v8_1[1] = v6_4;
        androidx.compose.ui.graphics.drawscope.DrawScope.drawPath-GBMwjPU$default(p13, v2, v3_2, 0, new androidx.compose.ui.graphics.drawscope.Stroke(v5_1, 0, 0, 0, androidx.compose.ui.graphics.PathEffect$Companion.dashPathEffect$default(androidx.compose.ui.graphics.PathEffect.Companion, v8_1, 0, 2, 0), 14, 0), 0, 0, 52, 0);
        return;
    }
}
