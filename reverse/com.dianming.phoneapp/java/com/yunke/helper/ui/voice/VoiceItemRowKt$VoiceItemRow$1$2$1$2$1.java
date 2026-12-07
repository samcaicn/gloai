package com.yunke.helper.ui.voice;
final class VoiceItemRowKt$VoiceItemRow$1$2$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic androidx.compose.runtime.MutableState c;

    VoiceItemRowKt$VoiceItemRow$1$2$1$2$1(com.yunke.helper.ui.voice.VoiceUiModel p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        kotlin.jvm.functions.Function1 v0_0 = this.c;
        com.yunke.helper.ui.voice.VoiceItemRowKt.access$VoiceItemRow$lambda$1(v0_0, (com.yunke.helper.ui.voice.VoiceItemRowKt.access$VoiceItemRow$lambda$0(v0_0) ^ 1));
        if (this.a.r().length() == 0) {
            this.b.invoke(this.a);
        }
        return;
    }
}
