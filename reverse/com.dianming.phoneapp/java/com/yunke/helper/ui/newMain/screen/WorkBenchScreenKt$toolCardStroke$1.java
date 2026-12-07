package com.yunke.helper.ui.newMain.screen;
final class WorkBenchScreenKt$toolCardStroke$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic boolean b;

    WorkBenchScreenKt$toolCardStroke$1(boolean p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$this$drawWithCache");
        androidx.compose.ui.geometry.Rect v0_6 = p14.toPx-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Pe());
        int v1_1 = p14.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912)));
        float v2_3 = p14.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 1)));
        float v3_2 = (androidx.compose.ui.geometry.Size.getWidth-impl(p14.getSize-NH-jbRc()) - v1_1);
        float v4_2 = (androidx.compose.ui.geometry.Size.getHeight-impl(p14.getSize-NH-jbRc()) - v1_1);
        androidx.compose.ui.graphics.Path v5 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path();
        if (!this.a) {
            if (!this.b) {
                v5.moveTo(v1_1, v1_1);
                v5.lineTo(v1_1, v4_2);
                v5.moveTo(v3_2, v1_1);
                v5.lineTo(v3_2, v4_2);
            } else {
                v5.moveTo(v1_1, v1_1);
                v5.lineTo(v1_1, (v4_2 - v0_6));
                float v8_2 = (((float) 2) * v0_6);
                float v11_0 = (v4_2 - v8_2);
                v5.arcTo(new androidx.compose.ui.geometry.Rect(v1_1, v11_0, (v1_1 + v8_2), v4_2), 1127481344, -1028390912, 0);
                v5.lineTo((v3_2 - v0_6), v4_2);
                v5.arcTo(new androidx.compose.ui.geometry.Rect((v3_2 - v8_2), v11_0, v3_2, v4_2), 1119092736, -1028390912, 0);
                v5.lineTo(v3_2, v1_1);
            }
        } else {
            v5.moveTo(v1_1, v4_2);
            v5.lineTo(v1_1, (v1_1 + v0_6));
            float v8_4 = (((float) 2) * v0_6);
            float v11_1 = (v1_1 + v8_4);
            v5.arcTo(new androidx.compose.ui.geometry.Rect(v1_1, v1_1, v11_1, v11_1), 1127481344, 1119092736, 0);
            v5.lineTo((v3_2 - v0_6), v1_1);
            v5.arcTo(new androidx.compose.ui.geometry.Rect((v3_2 - v8_4), v1_1, v3_2, v11_1), 1132920832, 1119092736, 0);
            v5.lineTo(v3_2, v4_2);
        }
        return p14.onDrawBehind(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$toolCardStroke$1$1(v5, v2_3));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.ui.draw.CacheDrawScope) p1));
    }
}
