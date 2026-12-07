package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$VoiceWaveform$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic androidx.compose.ui.graphics.Brush b;

    MaterialVoiceRecordSheetKt$VoiceWaveform$1(java.util.List p1, androidx.compose.ui.graphics.Brush p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p22)
    {
        androidx.compose.ui.graphics.drawscope.DrawScope v1 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "$this$Canvas");
        float v15 = (androidx.compose.ui.geometry.Size.getWidth-impl(p22.getSize-NH-jbRc()) / ((float) 38));
        float v2_2 = p22.toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4611010478483282330)));
        androidx.compose.ui.graphics.Brush v4_2 = this.b;
        java.util.Iterator v16 = kotlin.collections.CollectionsKt.take(this.a, 38).iterator();
        int v3_1 = 0;
        while (v16.hasNext()) {
            long v5_1 = v16.next();
            int v17 = (v3_1 + 1);
            if (v3_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            long v5_5 = (kotlin.ranges.RangesKt.coerceIn(((Number) v5_1).floatValue(), 1034147594, 1065353216) * androidx.compose.ui.geometry.Size.getHeight-impl(v1.getSize-NH-jbRc()));
            float v2_6 = v4_2;
            float v18 = v2_2;
            androidx.compose.ui.graphics.drawscope.DrawScope.drawRoundRect-ZuiqVtQ$default(v1, v2_6, androidx.compose.ui.geometry.OffsetKt.Offset(((((float) v3_1) * v15) + ((v15 - v2_2) / ((float) 2))), ((androidx.compose.ui.geometry.Size.getHeight-impl(v1.getSize-NH-jbRc()) - v5_5) / ((float) 2))), androidx.compose.ui.geometry.SizeKt.Size(v2_2, v5_5), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default((v2_2 / ((float) 2)), 0, 2, 0), 1061997773, 0, 0, 0, 224, 0);
            v1 = p22;
            v4_2 = v2_6;
            v3_1 = v17;
            v2_2 = v18;
        }
        return;
    }
}
