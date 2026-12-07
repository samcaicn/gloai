package com.yunke.helper.ui.voice;
final class VoiceViewModel$loadFirst$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel a;
    final synthetic java.util.List b;

    VoiceViewModel$loadFirst$2$1(com.yunke.helper.ui.voice.VoiceViewModel p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceListState a(com.yunke.helper.ui.voice.VoiceListState p5)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        java.util.List v0_2 = com.yunke.helper.ui.voice.VoiceViewModel.D(this.a, this.b, 0, 2, 0);
        if (this.b.size() >= com.yunke.helper.ui.voice.VoiceViewModel.e(this.a)) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        return new com.yunke.helper.ui.voice.VoiceListState$Content(v0_2, v1_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceListState) p1));
    }
}
