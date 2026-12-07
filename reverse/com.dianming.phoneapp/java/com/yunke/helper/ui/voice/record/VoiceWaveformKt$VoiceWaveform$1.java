package com.yunke.helper.ui.voice.record;
final class VoiceWaveformKt$VoiceWaveform$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;
    final synthetic java.util.List b;
    final synthetic long c;
    final synthetic androidx.compose.runtime.State d;

    VoiceWaveformKt$VoiceWaveform$1(int p1, java.util.List p2, long p3, androidx.compose.runtime.State p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p5;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.drawscope.DrawScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.drawscope.DrawScope p23)
    {
        androidx.compose.ui.graphics.drawscope.DrawScope v2 = p23;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "$this$Canvas");
        if (this.a > 0) {
            int v4 = 1065353216;
            float v1_1 = (androidx.compose.ui.geometry.Size.getWidth-impl(p23.getSize-NH-jbRc()) / ((((float) this.a) * 1073741824) + 1065353216));
            int v3_4 = 0;
            while (v3_4 < this.a) {
                long v5_10 = (kotlin.ranges.RangesKt.coerceIn((((com.yunke.helper.ui.voice.record.VoiceWaveformKt.access$VoiceWaveform_yrwZFoE$lambda$2(this.d) * 1070386381) * (Math.abs(((Number) this.b.get(v3_4)).floatValue()) + 1056964608)) + 1048576000), 1031127695, v4) * androidx.compose.ui.geometry.Size.getHeight-impl(v2.getSize-NH-jbRc()));
                int v18 = v3_4;
                int v19 = v4;
                androidx.compose.ui.graphics.drawscope.DrawScope.drawRoundRect-u-Aw5IA$default(v2, this.c, androidx.compose.ui.geometry.OffsetKt.Offset(((((float) v3_4) * (v1_1 + v1_1)) + v1_1), ((androidx.compose.ui.geometry.Size.getHeight-impl(v2.getSize-NH-jbRc()) - v5_10) / 1073741824)), androidx.compose.ui.geometry.SizeKt.Size(v1_1, v5_10), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default((v1_1 / 1073741824), 0, 2, 0), 0, 0, 0, 0, 240, 0);
                v3_4 = (v18 + 1);
                v2 = p23;
                v4 = v19;
            }
        }
        return;
    }
}
