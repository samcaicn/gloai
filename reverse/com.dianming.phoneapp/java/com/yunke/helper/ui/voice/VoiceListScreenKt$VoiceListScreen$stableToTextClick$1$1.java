package com.yunke.helper.ui.voice;
final class VoiceListScreenKt$VoiceListScreen$stableToTextClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic com.yunke.helper.ui.voice.VoiceTab b;

    VoiceListScreenKt$VoiceListScreen$stableToTextClick$1$1(kotlin.jvm.functions.Function2 p1, com.yunke.helper.ui.voice.VoiceTab p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.voice.VoiceUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "m");
        this.a.invoke(this.b, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.voice.VoiceUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
