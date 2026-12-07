package com.yunke.helper.ui.voice.record;
final class VoiceWaveformKt$VoiceWaveform$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic float a;
    final synthetic boolean b;
    final synthetic androidx.compose.ui.Modifier c;
    final synthetic int d;
    final synthetic long e;
    final synthetic int f;
    final synthetic int g;

    VoiceWaveformKt$VoiceWaveform$2(float p1, boolean p2, androidx.compose.ui.Modifier p3, int p4, long p5, int p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p7;
        this.g = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform-yrwZFoE(this.a, this.b, this.c, this.d, this.e, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)), this.g);
        return;
    }
}
