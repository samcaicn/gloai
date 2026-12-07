package com.yunke.helper.ui.voice;
final class VoiceItemRowKt$VoiceItemRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel a;
    final synthetic boolean b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic androidx.compose.ui.Modifier i;
    final synthetic int j;
    final synthetic int k;

    VoiceItemRowKt$VoiceItemRow$2(com.yunke.helper.ui.voice.VoiceUiModel p1, boolean p2, boolean p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, androidx.compose.ui.Modifier p9, int p10, int p11)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, p13, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.j | 1)), this.k);
        return;
    }
}
